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
public final class lx1 extends oaa {
    public final ChatActivityEnterView H;

    public lx1(ChatActivityEnterView chatActivityEnterView, final Context context, final cv1 cv1Var, ce7 ce7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, kqb kqbVar) {
        super(context);
        int width;
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new on(null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        f36 f36Var = new f36((byte) 22, context, this);
        this.t = f36Var;
        f36Var.setLayoutParams(que.c(-2.0f, -2));
        setContentView(f36Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232586).mutate();
        nrb.x(f36Var, mutate, pqb.G8, kqbVar, PorterDuff.Mode.MULTIPLY);
        f36Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        f36Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = gl.M(450.0f);
        if (cv1Var == null) {
            width = gl.q.x;
        } else {
            width = cv1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        iaa iaaVar = new iaa(context, i, M);
        this.o = iaaVar;
        iaaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        nrb.X(textView, pqb.m5, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131745320, null));
        textView.setTypeface(gl.o(), 1);
        int M2 = gl.M(18.0f);
        textView.setPadding(M2, gl.M(12.0f), M2, gl.M(12.0f));
        iaaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        l99 l99Var = new l99(context, null);
        this.v = l99Var;
        a66 a66Var = new a66();
        this.w = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setAdapter(new jaa(kqbVar, arrayList, ce7Var, i, peer));
        l99Var.j(new kaa(this));
        l99Var.setOnItemClickListener(new z89(arrayList, context, cv1Var, z, heVar) {
            public final List b;
            public final Context c;
            public final cv1 d;
            public final he e;

            {
                this.e = heVar;
            }

            @Override
            public final void e(int i2, View view) {
                lx1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        l99Var.setOverScrollMode(2);
        frameLayout.addView(l99Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, que.c(4.0f, -1));
        iaaVar.addView(frameLayout, que.c(-2.0f, -1));
        f36Var.addView(iaaVar);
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
            l(new hsa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hsa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
