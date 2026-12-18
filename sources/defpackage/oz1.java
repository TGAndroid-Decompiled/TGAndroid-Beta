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
public final class oz1 extends xoa {
    public final ChatActivityEnterView I;

    public oz1(ChatActivityEnterView chatActivityEnterView, final Context context, final zw1 zw1Var, ep7 ep7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final df dfVar, f6c f6cVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new ro((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        la6 la6Var = new la6((byte) 23, context, this);
        this.u = la6Var;
        la6Var.setLayoutParams(zdf.c(-2.0f, -2));
        setContentView(la6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232597).mutate();
        m7c.x(la6Var, mutate, j6c.A8, f6cVar, PorterDuff.Mode.MULTIPLY);
        la6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        la6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = cm.M(450.0f);
        if (zw1Var == null) {
            width = cm.q.x;
        } else {
            width = zw1Var.p1.getWidth();
        }
        int i = (int) (width * 0.75f);
        roa roaVar = new roa(context, i, M);
        this.p = roaVar;
        roaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        m7c.X(textView, j6c.g5, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131745198, null));
        textView.setTypeface(cm.o(), 1);
        int M2 = cm.M(18.0f);
        textView.setPadding(M2, cm.M(12.0f), M2, cm.M(12.0f));
        roaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        bn9 bn9Var = new bn9(context, null);
        this.w = bn9Var;
        ug6 ug6Var = new ug6();
        this.x = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setAdapter(new soa(f6cVar, arrayList, ep7Var, i, peer));
        bn9Var.l(new toa(this));
        bn9Var.setOnItemClickListener(new pm9(arrayList, context, zw1Var, z, dfVar) {
            public final List b;
            public final Context c;
            public final zw1 d;
            public final df e;

            {
                this.e = dfVar;
            }

            @Override
            public final void d(int i2, View view) {
                oz1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        bn9Var.setOverScrollMode(2);
        frameLayout.addView(bn9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231245);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, zdf.c(4.0f, -1));
        roaVar.addView(frameLayout, zdf.c(-2.0f, -1));
        la6Var.addView(roaVar);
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
            l(new j7b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j7b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
