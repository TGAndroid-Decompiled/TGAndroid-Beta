package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
public final class rn8 extends i01 {
    public final TextView k1;
    public final yj9 l1;
    public final vj9 m1;
    public final pi6 n1;
    public final long o1;
    public boolean p1;
    public TLRPC.TL_chatInviteExported q1;
    public int r1;
    public int s1;
    public int t1;

    public rn8(Context context, ep5 ep5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        H(l8c.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i2, this.K0), 1, -1);
        j9c M = n9c.M(i2);
        h8c h8cVar = this.K0;
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar);
        n9c.s(imageView, l8c.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new jx6(this, (byte) 15));
        int M2 = cn.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, mgf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        pi6 pi6Var = new pi6(context, ep5Var, this, true, z);
        this.n1 = pi6Var;
        pi6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        vj9 vj9Var = new vj9(2131624204, cn.M(90.0f), cn.M(90.0f), false, null);
        this.m1 = vj9Var;
        vj9Var.L(42);
        imageView2.setAnimation(vj9Var);
        pi6Var.e(0, null, false);
        pi6Var.b(true);
        pi6Var.setDelegate(new xc8(this, (byte) 7));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131748788, null));
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        n9c.X(textView, l8c.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748546;
        } else {
            i = 2131748547;
        }
        textView2.setText(xo6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        n9c.X(textView2, l8c.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(xo6.M0(2131748331, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = l8c.xi;
        n9c.X(textView3, i3, null);
        int M3 = cn.M(8.0f);
        int p = or2.p(l8c.v0(null, i3, false), 120);
        l4a h0 = l8c.h0(M3, M3, M3, M3, 0, p, p);
        j9c g = n9c.g(i3, 120);
        textView3.setBackground(h0);
        n9c.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new r75(this, chatFull, ep5Var, (byte) 15));
        linearLayout.addView((View) imageView2, mgf.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, mgf.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, mgf.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(pi6Var, mgf.o(-1, -2));
        linearLayout.addView(textView3, mgf.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(j));
        if (N0 != null && hh2.t0(N0)) {
            pi6Var.setLink("https://t.me/" + hh2.K(N0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            pi6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(l8c.I(cn.M(90.0f), l8c.v0(null, i3, z2)));
            int M4 = cn.M(8.0f);
            int p2 = or2.p(l8c.v0(null, i3, z2), 120);
            textView3.setBackground(l8c.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = l8c.v0(null, l8c.Bi, z2);
            vj9Var.M(v0, "Top");
            vj9Var.M(v0, "Bottom");
            vj9Var.M(v0, "Center");
            pi6Var.h();
            int v02 = l8c.v0(null, l8c.b5, z2);
            this.s1 = v02;
            o0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(l8c.I(cn.M(90.0f), l8c.v0(null, i3, z2)));
        int M42 = cn.M(8.0f);
        int p22 = or2.p(l8c.v0(null, i3, z2), 120);
        textView3.setBackground(l8c.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = l8c.v0(null, l8c.Bi, z2);
        vj9Var.M(v03, "Top");
        vj9Var.M(v03, "Bottom");
        vj9Var.M(v03, "Center");
        pi6Var.h();
        int v022 = l8c.v0(null, l8c.b5, z2);
        this.s1 = v022;
        o0(v022);
        this.r1 = v03;
    }

    public final void A0(TLRPC.ChatFull chatFull, ep5 ep5Var) {
        qx6 qx6Var = new qx6(chatFull.id, 0, 0L);
        qx6Var.t0(chatFull, chatFull.exported_invite);
        ep5Var.presentFragment(qx6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList O() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            yj9 yj9Var = this.l1;
            if (yj9Var != null) {
                l8c.B1(l8c.v0(null, l8c.xi, false), yj9Var.getBackground());
            }
            int p = or2.p(l8c.v0(null, l8c.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                l8c.G1(textView.getBackground(), p, true);
            }
            int v0 = l8c.v0(null, l8c.Bi, false);
            vj9 vj9Var = this.m1;
            if (vj9Var != null && v0 != this.r1) {
                this.r1 = v0;
                vj9Var.M(v0, "Top");
                vj9Var.M(v0, "Bottom");
                vj9Var.M(v0, "Center");
            }
            int v02 = l8c.v0(null, l8c.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new x28(this, (byte) 25), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = pq7.v1(this.a).m1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_exportChatInvite, new vb1((byte) 9, this, z));
    }
}
