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
public final class ky1 extends uea {
    public final ChatActivityEnterView I;

    public ky1(ChatActivityEnterView chatActivityEnterView, final Context context, final bw1 bw1Var, kh7 kh7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final qe qeVar, hvb hvbVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new co((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        k66 k66Var = new k66((byte) 22, context, this);
        this.u = k66Var;
        k66Var.setLayoutParams(j0f.c(-2.0f, -2));
        setContentView(k66Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232591).mutate();
        jwb.x(k66Var, mutate, lvb.G8, hvbVar, PorterDuff.Mode.MULTIPLY);
        k66Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        k66Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = pl.M(450.0f);
        if (bw1Var == null) {
            width = pl.q.x;
        } else {
            width = bw1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        oea oeaVar = new oea(context, i, M);
        this.p = oeaVar;
        oeaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        jwb.X(textView, lvb.m5, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131745272, null));
        textView.setTypeface(pl.o(), 1);
        int M2 = pl.M(18.0f);
        textView.setPadding(M2, pl.M(12.0f), M2, pl.M(12.0f));
        oeaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        td9 td9Var = new td9(context, null);
        this.w = td9Var;
        g96 g96Var = new g96();
        this.x = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setAdapter(new pea(hvbVar, arrayList, kh7Var, i, peer));
        td9Var.j(new qea(this));
        td9Var.setOnItemClickListener(new hd9(arrayList, context, bw1Var, z, qeVar) {
            public final List b;
            public final Context c;
            public final bw1 d;
            public final qe e;

            {
                this.e = qeVar;
            }

            @Override
            public final void c(int i2, View view) {
                ky1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        td9Var.setOverScrollMode(2);
        frameLayout.addView(td9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, j0f.c(4.0f, -1));
        oeaVar.addView(frameLayout, j0f.c(-2.0f, -1));
        k66Var.addView(oeaVar);
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.r) {
            l(new axa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((axa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
