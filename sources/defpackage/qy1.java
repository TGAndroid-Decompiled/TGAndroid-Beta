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
public final class qy1 extends aha {
    public final ChatActivityEnterView I;

    public qy1(ChatActivityEnterView chatActivityEnterView, final Context context, final gw1 gw1Var, lj7 lj7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, yxb yxbVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new qo((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        s86 s86Var = new s86((byte) 22, context, this);
        this.u = s86Var;
        s86Var.setLayoutParams(h3f.c(-2.0f, -2));
        setContentView(s86Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232593).mutate();
        ezb.x(s86Var, mutate, cyb.A8, yxbVar, PorterDuff.Mode.MULTIPLY);
        s86Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        s86Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = bm.M(450.0f);
        if (gw1Var == null) {
            width = bm.q.x;
        } else {
            width = gw1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        uga ugaVar = new uga(context, i, M);
        this.p = ugaVar;
        ugaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        ezb.X(textView, cyb.g5, yxbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(hi6.M0(2131745234, null));
        textView.setTypeface(bm.o(), 1);
        int M2 = bm.M(18.0f);
        textView.setPadding(M2, bm.M(12.0f), M2, bm.M(12.0f));
        ugaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        dg9 dg9Var = new dg9(context, null);
        this.w = dg9Var;
        nb6 nb6Var = new nb6();
        this.x = nb6Var;
        dg9Var.setLayoutManager(nb6Var);
        dg9Var.setAdapter(new vga(yxbVar, arrayList, lj7Var, i, peer));
        dg9Var.k(new wga(this));
        dg9Var.setOnItemClickListener(new rf9(arrayList, context, gw1Var, z, cfVar) {
            public final List b;
            public final Context c;
            public final gw1 d;
            public final cf e;

            {
                this.e = cfVar;
            }

            @Override
            public final void c(int i2, View view) {
                qy1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        dg9Var.setOverScrollMode(2);
        frameLayout.addView(dg9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, h3f.c(4.0f, -1));
        ugaVar.addView(frameLayout, h3f.c(-2.0f, -1));
        s86Var.addView(ugaVar);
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
            l(new mza[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mza) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
