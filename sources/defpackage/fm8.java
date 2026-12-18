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
public final class fm8 extends jz0 {
    public final TextView k1;
    public final ei9 l1;
    public final bi9 m1;
    public final gh6 n1;
    public final long o1;
    public boolean p1;
    public TLRPC.TL_chatInviteExported q1;
    public int r1;
    public int s1;
    public int t1;

    public fm8(Context context, xn5 xn5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        G(j6c.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i2, this.K0), 1, -1);
        i7c M = m7c.M(i2);
        f6c f6cVar = this.K0;
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        m7c.s(imageView, j6c.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231317);
        imageView.setOnClickListener(new k67(this, (byte) 14));
        int M2 = cm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, zdf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        gh6 gh6Var = new gh6(context, xn5Var, this, true, z);
        this.n1 = gh6Var;
        gh6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        bi9 bi9Var = new bi9(2131624203, cm.M(90.0f), cm.M(90.0f), false, null);
        this.m1 = bi9Var;
        bi9Var.L(42);
        imageView2.setAnimation(bi9Var);
        gh6Var.e(0, null, false);
        gh6Var.b(true);
        gh6Var.setDelegate(new td8(this, (byte) 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131748834, null));
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        m7c.X(textView, j6c.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748592;
        } else {
            i = 2131748593;
        }
        textView2.setText(on6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        m7c.X(textView2, j6c.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(on6.M0(2131748377, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(cm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = j6c.xi;
        m7c.X(textView3, i3, null);
        int M3 = cm.M(8.0f);
        int o = lq2.o(j6c.v0(null, i3, false), 120);
        w2a g0 = j6c.g0(M3, M3, M3, M3, 0, o, o);
        i7c g = m7c.g(i3, 120);
        textView3.setBackground(g0);
        m7c.j(textView3, g0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new i65(this, chatFull, xn5Var, (byte) 15));
        linearLayout.addView((View) imageView2, zdf.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, zdf.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(gh6Var, zdf.o(-1, -2));
        linearLayout.addView(textView3, zdf.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(j));
        if (M0 != null && dg2.t0(M0)) {
            gh6Var.setLink("https://t.me/" + dg2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            gh6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            x0(false);
            imageView2.setBackground(j6c.H(cm.M(90.0f), j6c.v0(null, i3, z2)));
            int M4 = cm.M(8.0f);
            int o2 = lq2.o(j6c.v0(null, i3, z2), 120);
            textView3.setBackground(j6c.g0(M4, M4, M4, M4, 0, o2, o2));
            int v0 = j6c.v0(null, j6c.Bi, z2);
            bi9Var.M(v0, "Top");
            bi9Var.M(v0, "Bottom");
            bi9Var.M(v0, "Center");
            gh6Var.h();
            int v02 = j6c.v0(null, j6c.b5, z2);
            this.s1 = v02;
            n0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(j6c.H(cm.M(90.0f), j6c.v0(null, i3, z2)));
        int M42 = cm.M(8.0f);
        int o22 = lq2.o(j6c.v0(null, i3, z2), 120);
        textView3.setBackground(j6c.g0(M42, M42, M42, M42, 0, o22, o22));
        int v03 = j6c.v0(null, j6c.Bi, z2);
        bi9Var.M(v03, "Top");
        bi9Var.M(v03, "Bottom");
        bi9Var.M(v03, "Center");
        gh6Var.h();
        int v022 = j6c.v0(null, j6c.b5, z2);
        this.s1 = v022;
        n0(v022);
        this.r1 = v03;
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            ei9 ei9Var = this.l1;
            if (ei9Var != null) {
                j6c.A1(j6c.v0(null, j6c.xi, false), ei9Var.getBackground());
            }
            int o = lq2.o(j6c.v0(null, j6c.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && o != this.t1) {
                this.t1 = o;
                j6c.F1(textView.getBackground(), o, true);
            }
            int v0 = j6c.v0(null, j6c.Bi, false);
            bi9 bi9Var = this.m1;
            if (bi9Var != null && v0 != this.r1) {
                this.r1 = v0;
                bi9Var.M(v0, "Top");
                bi9Var.M(v0, "Bottom");
                bi9Var.M(v0, "Center");
            }
            int v02 = j6c.v0(null, j6c.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                n0(v02);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new p88(this, (byte) 19), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.Bi));
    }

    public final void x0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = ep7.s1(this.a).j1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new wa1((byte) 9, this, z));
    }

    public final void y0(TLRPC.ChatFull chatFull, xn5 xn5Var) {
        fw6 fw6Var = new fw6(chatFull.id, 0, 0L);
        fw6Var.t0(chatFull, chatFull.exported_invite);
        xn5Var.presentFragment(fw6Var);
        super.dismiss();
    }
}
