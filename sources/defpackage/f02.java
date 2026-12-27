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
public final class f02 extends gqa {
    public final ChatActivityEnterView I;

    public f02(ChatActivityEnterView chatActivityEnterView, final Context context, final rx1 rx1Var, kq7 kq7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final dg dgVar, krd krdVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new pp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        af6 af6Var = new af6((byte) 22, context, this);
        this.u = af6Var;
        af6Var.setLayoutParams(tzg.c(-2.0f, -2));
        setContentView(af6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232598).mutate();
        qsd.x(af6Var, mutate, ord.A8, krdVar, PorterDuff.Mode.MULTIPLY);
        af6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        af6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = an.M(450.0f);
        if (rx1Var == null) {
            width = an.q.x;
        } else {
            width = rx1Var.q1.getWidth();
        }
        int i = (int) (width * 0.75f);
        aqa aqaVar = new aqa(context, i, M);
        this.p = aqaVar;
        aqaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        qsd.X(textView, ord.g5, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131745156, null));
        textView.setTypeface(an.o(), 1);
        int M2 = an.M(18.0f);
        textView.setPadding(M2, an.M(12.0f), M2, an.M(12.0f));
        aqaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<s8c> arrayList = tL_channels_sendAsPeers.peers;
        oo9 oo9Var = new oo9(context, null);
        this.w = oo9Var;
        xh6 xh6Var = new xh6();
        this.x = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setAdapter(new bqa(krdVar, arrayList, kq7Var, i, peer));
        oo9Var.l(new cqa(this));
        oo9Var.setOnItemClickListener(new co9(arrayList, context, rx1Var, z, dgVar) {
            public final List b;
            public final Context c;
            public final rx1 d;
            public final dg e;

            {
                this.e = dgVar;
            }

            @Override
            public final void e(int i2, View view) {
                f02.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        oo9Var.setOverScrollMode(2);
        frameLayout.addView(oo9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231246);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, tzg.c(4.0f, -1));
        aqaVar.addView(frameLayout, tzg.c(-2.0f, -1));
        af6Var.addView(aqaVar);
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
            l(new z8b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z8b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
