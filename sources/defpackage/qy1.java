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
public final class qy1 extends sfa {
    public final ChatActivityEnterView I;

    public qy1(ChatActivityEnterView chatActivityEnterView, final Context context, final hw1 hw1Var, li7 li7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final bf bfVar, ewb ewbVar) {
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
        u76 u76Var = new u76((byte) 22, context, this);
        this.u = u76Var;
        u76Var.setLayoutParams(b1f.c(-2.0f, -2));
        setContentView(u76Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232593).mutate();
        hxb.x(u76Var, mutate, jwb.G8, ewbVar, PorterDuff.Mode.MULTIPLY);
        u76Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        u76Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = am.M(450.0f);
        if (hw1Var == null) {
            width = am.q.x;
        } else {
            width = hw1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        mfa mfaVar = new mfa(context, i, M);
        this.p = mfaVar;
        mfaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        hxb.X(textView, jwb.m5, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131745250, null));
        textView.setTypeface(am.o(), 1);
        int M2 = am.M(18.0f);
        textView.setPadding(M2, am.M(12.0f), M2, am.M(12.0f));
        mfaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ye9 ye9Var = new ye9(context, null);
        this.w = ye9Var;
        pa6 pa6Var = new pa6();
        this.x = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setAdapter(new nfa(ewbVar, arrayList, li7Var, i, peer));
        ye9Var.j(new ofa(this));
        ye9Var.setOnItemClickListener(new me9(arrayList, context, hw1Var, z, bfVar) {
            public final List b;
            public final Context c;
            public final hw1 d;
            public final bf e;

            {
                this.e = bfVar;
            }

            @Override
            public final void d(int i2, View view) {
                qy1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        ye9Var.setOverScrollMode(2);
        frameLayout.addView(ye9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, b1f.c(4.0f, -1));
        mfaVar.addView(frameLayout, b1f.c(-2.0f, -1));
        u76Var.addView(mfaVar);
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
            l(new zxa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zxa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
