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
public final class pf8 extends vy0 {
    public final TextView h1;
    public final jb9 i1;
    public final gb9 j1;
    public final cc6 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public pf8(Context context, ej5 ej5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(gyb.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i2, this.H0), 1, -1);
        ezb M = izb.M(i2);
        cyb cybVar = this.H0;
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        izb.s(imageView, gyb.sj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new gc7(this, (byte) 13));
        int M2 = bm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, l3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        cc6 cc6Var = new cc6(context, ej5Var, this, true, z);
        this.k1 = cc6Var;
        cc6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        gb9 gb9Var = new gb9(2131624190, bm.M(90.0f), bm.M(90.0f), false, null);
        this.j1 = gb9Var;
        gb9Var.L(42);
        imageView2.setAnimation(gb9Var);
        cc6Var.e(0, null, false);
        cc6Var.b(true);
        cc6Var.setDelegate(new a88(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131748870, null));
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        izb.X(textView, gyb.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748628;
        } else {
            i = 2131748629;
        }
        textView2.setText(ki6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        izb.X(textView2, gyb.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ki6.M0(2131748413, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = gyb.xi;
        izb.X(textView3, i3, null);
        int M3 = bm.M(8.0f);
        int o = hp2.o(gyb.v0(null, i3, false), 120);
        zv9 g0 = gyb.g0(M3, M3, M3, M3, 0, o, o);
        ezb g = izb.g(i3, 120);
        textView3.setBackground(g0);
        izb.j(textView3, g0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new wx4(this, chatFull, ej5Var, (byte) 16));
        linearLayout.addView((View) imageView2, l3f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, l3f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, l3f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(cc6Var, l3f.o(-1, -2));
        linearLayout.addView(textView3, l3f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(j));
        if (M0 != null && bf2.t0(M0)) {
            cc6Var.setLink("https://t.me/" + bf2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            cc6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(gyb.H(bm.M(90.0f), gyb.v0(null, i3, z2)));
            int M4 = bm.M(8.0f);
            int o2 = hp2.o(gyb.v0(null, i3, z2), 120);
            textView3.setBackground(gyb.g0(M4, M4, M4, M4, 0, o2, o2));
            int v0 = gyb.v0(null, gyb.Bi, z2);
            gb9Var.M(v0, "Top");
            gb9Var.M(v0, "Bottom");
            gb9Var.M(v0, "Center");
            cc6Var.h();
            int v02 = gyb.v0(null, gyb.b5, z2);
            this.p1 = v02;
            o0(v02);
            this.o1 = v0;
        }
        z2 = false;
        imageView2.setBackground(gyb.H(bm.M(90.0f), gyb.v0(null, i3, z2)));
        int M42 = bm.M(8.0f);
        int o22 = hp2.o(gyb.v0(null, i3, z2), 120);
        textView3.setBackground(gyb.g0(M42, M42, M42, M42, 0, o22, o22));
        int v03 = gyb.v0(null, gyb.Bi, z2);
        gb9Var.M(v03, "Top");
        gb9Var.M(v03, "Bottom");
        gb9Var.M(v03, "Center");
        cc6Var.h();
        int v022 = gyb.v0(null, gyb.b5, z2);
        this.p1 = v022;
        o0(v022);
        this.o1 = v03;
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            jb9 jb9Var = this.i1;
            if (jb9Var != null) {
                gyb.A1(gyb.v0(null, gyb.xi, false), jb9Var.getBackground());
            }
            int o = hp2.o(gyb.v0(null, gyb.xi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                gyb.F1(textView.getBackground(), o, true);
            }
            int v0 = gyb.v0(null, gyb.Bi, false);
            gb9 gb9Var = this.j1;
            if (gb9Var != null && v0 != this.o1) {
                this.o1 = v0;
                gb9Var.M(v0, "Top");
                gb9Var.M(v0, "Bottom");
                gb9Var.M(v0, "Center");
            }
            int v02 = gyb.v0(null, gyb.b5, false);
            if (v02 != this.p1) {
                this.p1 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new j28(this, (byte) 18), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.h6));
        hashSet.add(Integer.valueOf(gyb.Bi));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = oj7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new fa1((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ej5 ej5Var) {
        yq6 yq6Var = new yq6(chatFull.id, 0, 0L);
        yq6Var.n0(chatFull, chatFull.exported_invite);
        ej5Var.presentFragment(yq6Var);
        super.dismiss();
    }
}
