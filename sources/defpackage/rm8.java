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
public final class rm8 extends h01 {
    public final TextView k1;
    public final yi9 l1;
    public final vi9 m1;
    public final ni6 n1;
    public final long o1;
    public boolean p1;
    public TLRPC.TL_chatInviteExported q1;
    public int r1;
    public int s1;
    public int t1;

    public rm8(Context context, ap5 ap5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        H(d7c.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i2, this.K0), 1, -1);
        b8c M = f8c.M(i2);
        z6c z6cVar = this.K0;
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar);
        f8c.s(imageView, d7c.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new tw6(this, (byte) 16));
        int M2 = cn.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, eff.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        ni6 ni6Var = new ni6(context, ap5Var, this, true, z);
        this.n1 = ni6Var;
        ni6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        vi9 vi9Var = new vi9(2131624204, cn.M(90.0f), cn.M(90.0f), false, null);
        this.m1 = vi9Var;
        vi9Var.L(42);
        imageView2.setAnimation(vi9Var);
        ni6Var.e(0, null, false);
        ni6Var.b(true);
        ni6Var.setDelegate(new dc8(this, (byte) 6));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131748791, null));
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        f8c.X(textView, d7c.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748549;
        } else {
            i = 2131748550;
        }
        textView2.setText(uo6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        f8c.X(textView2, d7c.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(uo6.M0(2131748334, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = d7c.xi;
        f8c.X(textView3, i3, null);
        int M3 = cn.M(8.0f);
        int p = mr2.p(d7c.v0(null, i3, false), 120);
        k3a h0 = d7c.h0(M3, M3, M3, M3, 0, p, p);
        b8c g = f8c.g(i3, 120);
        textView3.setBackground(h0);
        f8c.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new o75(this, chatFull, ap5Var, (byte) 15));
        linearLayout.addView((View) imageView2, eff.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, eff.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, eff.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(ni6Var, eff.o(-1, -2));
        linearLayout.addView(textView3, eff.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(j));
        if (O0 != null && fh2.t0(O0)) {
            ni6Var.setLink("https://t.me/" + fh2.K(O0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            ni6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(d7c.I(cn.M(90.0f), d7c.v0(null, i3, z2)));
            int M4 = cn.M(8.0f);
            int p2 = mr2.p(d7c.v0(null, i3, z2), 120);
            textView3.setBackground(d7c.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = d7c.v0(null, d7c.Bi, z2);
            vi9Var.M(v0, "Top");
            vi9Var.M(v0, "Bottom");
            vi9Var.M(v0, "Center");
            ni6Var.h();
            int v02 = d7c.v0(null, d7c.b5, z2);
            this.s1 = v02;
            o0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(d7c.I(cn.M(90.0f), d7c.v0(null, i3, z2)));
        int M42 = cn.M(8.0f);
        int p22 = mr2.p(d7c.v0(null, i3, z2), 120);
        textView3.setBackground(d7c.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = d7c.v0(null, d7c.Bi, z2);
        vi9Var.M(v03, "Top");
        vi9Var.M(v03, "Bottom");
        vi9Var.M(v03, "Center");
        ni6Var.h();
        int v022 = d7c.v0(null, d7c.b5, z2);
        this.s1 = v022;
        o0(v022);
        this.r1 = v03;
    }

    public final void A0(TLRPC.ChatFull chatFull, ap5 ap5Var) {
        nx6 nx6Var = new nx6(chatFull.id, 0, 0L);
        nx6Var.t0(chatFull, chatFull.exported_invite);
        ap5Var.presentFragment(nx6Var);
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
            yi9 yi9Var = this.l1;
            if (yi9Var != null) {
                d7c.B1(d7c.v0(null, d7c.xi, false), yi9Var.getBackground());
            }
            int p = mr2.p(d7c.v0(null, d7c.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                d7c.G1(textView.getBackground(), p, true);
            }
            int v0 = d7c.v0(null, d7c.Bi, false);
            vi9 vi9Var = this.m1;
            if (vi9Var != null && v0 != this.r1) {
                this.r1 = v0;
                vi9Var.M(v0, "Top");
                vi9Var.M(v0, "Bottom");
                vi9Var.M(v0, "Center");
            }
            int v02 = d7c.v0(null, d7c.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new p18(this, (byte) 27), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = cq7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_exportChatInvite, new tb1((byte) 9, this, z));
    }
}
