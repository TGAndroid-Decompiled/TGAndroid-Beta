package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m02 extends oqa {
    public final ChatActivityEnterView I;

    public m02(ChatActivityEnterView chatActivityEnterView, final Context context, final yx1 yx1Var, pq7 pq7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final eg egVar, h8c h8cVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new rp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        if6 if6Var = new if6((byte) 22, context, this);
        this.u = if6Var;
        if6Var.setLayoutParams(mgf.c(-2.0f, -2));
        setContentView(if6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232598).mutate();
        n9c.x(if6Var, mutate, l8c.A8, h8cVar, PorterDuff.Mode.MULTIPLY);
        if6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        if6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = cn.M(450.0f);
        if (yx1Var == null) {
            width = cn.q.x;
        } else {
            width = yx1Var.q1.getWidth();
        }
        int i = (int) (width * 0.75f);
        iqa iqaVar = new iqa(context, i, M);
        this.p = iqaVar;
        iqaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        n9c.X(textView, l8c.g5, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131745153, null));
        textView.setTypeface(cn.o(), 1);
        int M2 = cn.M(18.0f);
        textView.setPadding(M2, cn.M(12.0f), M2, cn.M(12.0f));
        iqaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        uo9 uo9Var = new uo9(context, null);
        this.w = uo9Var;
        di6 di6Var = new di6();
        this.x = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setAdapter(new jqa(h8cVar, arrayList, pq7Var, i, peer));
        uo9Var.l(new kqa(this));
        uo9Var.setOnItemClickListener(new io9(arrayList, context, yx1Var, z, egVar) {
            public final List b;
            public final Context c;
            public final yx1 d;
            public final eg e;

            {
                this.e = egVar;
            }

            @Override
            public final void d(int i2, View view) {
                m02.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        uo9Var.setOverScrollMode(2);
        frameLayout.addView(uo9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231246);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, mgf.c(4.0f, -1));
        iqaVar.addView(frameLayout, mgf.c(-2.0f, -1));
        if6Var.addView(iqaVar);
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.u0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.u0 = null;
        int i = 0;
        if (!this.r) {
            l(new g9b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g9b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
