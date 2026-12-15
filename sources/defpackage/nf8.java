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
public final class nf8 extends vy0 {
    public final TextView h1;
    public final hb9 i1;
    public final eb9 j1;
    public final ac6 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public nf8(Context context, cj5 cj5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        I(eyb.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i2, this.H0), 1, -1);
        czb M = gzb.M(i2);
        ayb aybVar = this.H0;
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, M, aybVar);
        gzb.s(imageView, eyb.sj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231315);
        imageView.setOnClickListener(new ec7(this, (byte) 13));
        int M2 = bm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, j3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        ac6 ac6Var = new ac6(context, cj5Var, this, true, z);
        this.k1 = ac6Var;
        ac6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        eb9 eb9Var = new eb9(2131624190, bm.M(90.0f), bm.M(90.0f), false, null);
        this.j1 = eb9Var;
        eb9Var.L(42);
        imageView2.setAnimation(eb9Var);
        ac6Var.e(0, null, false);
        ac6Var.b(true);
        ac6Var.setDelegate(new y78(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131748870, null));
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        gzb.X(textView, eyb.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748628;
        } else {
            i = 2131748629;
        }
        textView2.setText(ii6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        gzb.X(textView2, eyb.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(ii6.M0(2131748413, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = eyb.xi;
        gzb.X(textView3, i3, null);
        int M3 = bm.M(8.0f);
        int o = hp2.o(eyb.v0(null, i3, false), 120);
        xv9 g0 = eyb.g0(M3, M3, M3, M3, 0, o, o);
        czb g = gzb.g(i3, 120);
        textView3.setBackground(g0);
        gzb.j(textView3, g0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new ux4(this, chatFull, cj5Var, (byte) 16));
        linearLayout.addView((View) imageView2, j3f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, j3f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, j3f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(ac6Var, j3f.o(-1, -2));
        linearLayout.addView(textView3, j3f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = mj7.s1(glc.t0).M0(Long.valueOf(j));
        if (M0 != null && bf2.t0(M0)) {
            ac6Var.setLink("https://t.me/" + bf2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            ac6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(eyb.H(bm.M(90.0f), eyb.v0(null, i3, z2)));
            int M4 = bm.M(8.0f);
            int o2 = hp2.o(eyb.v0(null, i3, z2), 120);
            textView3.setBackground(eyb.g0(M4, M4, M4, M4, 0, o2, o2));
            int v0 = eyb.v0(null, eyb.Bi, z2);
            eb9Var.M(v0, "Top");
            eb9Var.M(v0, "Bottom");
            eb9Var.M(v0, "Center");
            ac6Var.h();
            int v02 = eyb.v0(null, eyb.b5, z2);
            this.p1 = v02;
            o0(v02);
            this.o1 = v0;
        }
        z2 = false;
        imageView2.setBackground(eyb.H(bm.M(90.0f), eyb.v0(null, i3, z2)));
        int M42 = bm.M(8.0f);
        int o22 = hp2.o(eyb.v0(null, i3, z2), 120);
        textView3.setBackground(eyb.g0(M42, M42, M42, M42, 0, o22, o22));
        int v03 = eyb.v0(null, eyb.Bi, z2);
        eb9Var.M(v03, "Top");
        eb9Var.M(v03, "Bottom");
        eb9Var.M(v03, "Center");
        ac6Var.h();
        int v022 = eyb.v0(null, eyb.b5, z2);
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
            hb9 hb9Var = this.i1;
            if (hb9Var != null) {
                eyb.A1(eyb.v0(null, eyb.xi, false), hb9Var.getBackground());
            }
            int o = hp2.o(eyb.v0(null, eyb.xi, false), 120);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                eyb.F1(textView.getBackground(), o, true);
            }
            int v0 = eyb.v0(null, eyb.Bi, false);
            eb9 eb9Var = this.j1;
            if (eb9Var != null && v0 != this.o1) {
                this.o1 = v0;
                eb9Var.M(v0, "Top");
                eb9Var.M(v0, "Bottom");
                eb9Var.M(v0, "Center");
            }
            int v02 = eyb.v0(null, eyb.b5, false);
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
        bm.g3(new j38(this, (byte) 17), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.h6));
        hashSet.add(Integer.valueOf(eyb.Bi));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = mj7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new fa1((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, cj5 cj5Var) {
        wq6 wq6Var = new wq6(chatFull.id, 0, 0L);
        wq6Var.n0(chatFull, chatFull.exported_invite);
        cj5Var.presentFragment(wq6Var);
        super.dismiss();
    }
}
