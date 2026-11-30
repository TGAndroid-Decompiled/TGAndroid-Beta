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
public final class lx1 extends uba {
    public final ChatActivityEnterView H;

    public lx1(ChatActivityEnterView chatActivityEnterView, final Context context, final cv1 cv1Var, ef7 ef7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final ie ieVar, trb trbVar) {
        super(context);
        int width;
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new pn((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        i46 i46Var = new i46((byte) 22, context, this);
        this.t = i46Var;
        i46Var.setLayoutParams(rwe.c(-2.0f, -2));
        setContentView(i46Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232586).mutate();
        vsb.x(i46Var, mutate, xrb.G8, trbVar, PorterDuff.Mode.MULTIPLY);
        i46Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        i46Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = hl.M(450.0f);
        if (cv1Var == null) {
            width = hl.q.x;
        } else {
            width = cv1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        oba obaVar = new oba(context, i, M);
        this.o = obaVar;
        obaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        vsb.X(textView, xrb.m5, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131745320, null));
        textView.setTypeface(hl.o(), 1);
        int M2 = hl.M(18.0f);
        textView.setPadding(M2, hl.M(12.0f), M2, hl.M(12.0f));
        obaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ra9 ra9Var = new ra9(context, null);
        this.v = ra9Var;
        e76 e76Var = new e76();
        this.w = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setAdapter(new pba(trbVar, arrayList, ef7Var, i, peer));
        ra9Var.j(new qba(this));
        ra9Var.setOnItemClickListener(new fa9(arrayList, context, cv1Var, z, ieVar) {
            public final List b;
            public final Context c;
            public final cv1 d;
            public final ie e;

            {
                this.e = ieVar;
            }

            @Override
            public final void d(int i2, View view) {
                lx1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        ra9Var.setOverScrollMode(2);
        frameLayout.addView(ra9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, rwe.c(4.0f, -1));
        obaVar.addView(frameLayout, rwe.c(-2.0f, -1));
        i46Var.addView(obaVar);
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
            l(new pta[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pta) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
