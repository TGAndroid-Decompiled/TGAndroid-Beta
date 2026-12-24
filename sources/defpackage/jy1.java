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
public final class jy1 extends zia {
    public final ChatActivityEnterView I;

    public jy1(ChatActivityEnterView chatActivityEnterView, final Context context, final zv1 zv1Var, pk7 pk7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, k0c k0cVar) {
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
        bm6 bm6Var = new bm6((byte) 21, context, this);
        this.u = bm6Var;
        bm6Var.setLayoutParams(n6f.c(-2.0f, -2));
        setContentView(bm6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232597).mutate();
        r1c.x(bm6Var, mutate, p0c.A8, k0cVar, PorterDuff.Mode.MULTIPLY);
        bm6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        bm6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = bm.M(450.0f);
        if (zv1Var == null) {
            width = bm.q.x;
        } else {
            width = zv1Var.n1.getWidth();
        }
        int i = (int) (width * 0.75f);
        tia tiaVar = new tia(context, i, M);
        this.p = tiaVar;
        tiaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        r1c.X(textView, p0c.g5, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131745184, null));
        textView.setTypeface(bm.o(), 1);
        int M2 = bm.M(18.0f);
        textView.setPadding(M2, bm.M(12.0f), M2, bm.M(12.0f));
        tiaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        bi9 bi9Var = new bi9(context, null);
        this.w = bi9Var;
        cc6 cc6Var = new cc6();
        this.x = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setAdapter(new uia(k0cVar, arrayList, pk7Var, i, peer));
        bi9Var.l(new via(this));
        bi9Var.setOnItemClickListener(new ph9(arrayList, context, zv1Var, z, cfVar) {
            public final List b;
            public final Context c;
            public final zv1 d;
            public final cf e;

            {
                this.e = cfVar;
            }

            @Override
            public final void e(int i2, View view) {
                jy1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        bi9Var.setOverScrollMode(2);
        frameLayout.addView(bi9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231245);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, n6f.c(4.0f, -1));
        tiaVar.addView(frameLayout, n6f.c(-2.0f, -1));
        bm6Var.addView(tiaVar);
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
            l(new l1b[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l1b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
