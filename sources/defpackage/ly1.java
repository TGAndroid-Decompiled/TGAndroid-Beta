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
public final class ly1 extends nda {
    public final ChatActivityEnterView H;

    public ly1(ChatActivityEnterView chatActivityEnterView, final Context context, final cw1 cw1Var, ah7 ah7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final qe qeVar, stb stbVar) {
        super(context);
        int width;
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new co((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        b66 b66Var = new b66((byte) 22, context, this);
        this.t = b66Var;
        b66Var.setLayoutParams(sye.c(-2.0f, -2));
        setContentView(b66Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232587).mutate();
        uub.x(b66Var, mutate, wtb.G8, stbVar, PorterDuff.Mode.MULTIPLY);
        b66Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        b66Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = pl.M(450.0f);
        if (cw1Var == null) {
            width = pl.q.x;
        } else {
            width = cw1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        hda hdaVar = new hda(context, i, M);
        this.o = hdaVar;
        hdaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        uub.X(textView, wtb.m5, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131745312, null));
        textView.setTypeface(pl.o(), 1);
        int M2 = pl.M(18.0f);
        textView.setPadding(M2, pl.M(12.0f), M2, pl.M(12.0f));
        hdaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        mc9 mc9Var = new mc9(context, null);
        this.v = mc9Var;
        w86 w86Var = new w86();
        this.w = w86Var;
        mc9Var.setLayoutManager(w86Var);
        mc9Var.setAdapter(new ida(stbVar, arrayList, ah7Var, i, peer));
        mc9Var.j(new jda(this));
        mc9Var.setOnItemClickListener(new ac9(arrayList, context, cw1Var, z, qeVar) {
            public final List b;
            public final Context c;
            public final cw1 d;
            public final qe e;

            {
                this.e = qeVar;
            }

            @Override
            public final void c(int i2, View view) {
                ly1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        mc9Var.setOverScrollMode(2);
        frameLayout.addView(mc9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, sye.c(4.0f, -1));
        hdaVar.addView(frameLayout, sye.c(-2.0f, -1));
        b66Var.addView(hdaVar);
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.z;
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.q) {
            l(new nva[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nva) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
