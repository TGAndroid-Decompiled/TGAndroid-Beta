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
public final class uy1 extends aga {
    public final ChatActivityEnterView I;

    public uy1(ChatActivityEnterView chatActivityEnterView, final Context context, final kw1 kw1Var, xi7 xi7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, iwb iwbVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new po((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        i46 i46Var = new i46((byte) 23, context, this);
        this.u = i46Var;
        i46Var.setLayoutParams(k1f.c(-2.0f, -2));
        setContentView(i46Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232593).mutate();
        lxb.x(i46Var, mutate, nwb.G8, iwbVar, PorterDuff.Mode.MULTIPLY);
        i46Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        i46Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = bm.M(450.0f);
        if (kw1Var == null) {
            width = bm.q.x;
        } else {
            width = kw1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        ufa ufaVar = new ufa(context, i, M);
        this.p = ufaVar;
        ufaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        lxb.X(textView, nwb.m5, iwbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131745264, null));
        textView.setTypeface(bm.o(), 1);
        int M2 = bm.M(18.0f);
        textView.setPadding(M2, bm.M(12.0f), M2, bm.M(12.0f));
        ufaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        hf9 hf9Var = new hf9(context, null);
        this.w = hf9Var;
        ra6 ra6Var = new ra6();
        this.x = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setAdapter(new vfa(iwbVar, arrayList, xi7Var, i, peer));
        hf9Var.j(new wfa(this));
        hf9Var.setOnItemClickListener(new ve9(arrayList, context, kw1Var, z, cfVar) {
            public final List b;
            public final Context c;
            public final kw1 d;
            public final cf e;

            {
                this.e = cfVar;
            }

            @Override
            public final void d(int i2, View view) {
                uy1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        hf9Var.setOverScrollMode(2);
        frameLayout.addView(hf9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, k1f.c(4.0f, -1));
        ufaVar.addView(frameLayout, k1f.c(-2.0f, -1));
        i46Var.addView(ufaVar);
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
            l(new fya[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fya) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
