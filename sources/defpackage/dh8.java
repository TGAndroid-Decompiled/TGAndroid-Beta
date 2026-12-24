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
public final class dh8 extends ry0 {
    public final TextView h1;
    public final fd9 i1;
    public final cd9 j1;
    public final oc6 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public dh8(Context context, pj5 pj5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        H(p0c.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i2, this.H0), 1, -1);
        n1c M = r1c.M(i2);
        k0c k0cVar = this.H0;
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar);
        r1c.s(imageView, p0c.sj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231317);
        imageView.setOnClickListener(new v17(this, (byte) 14));
        int M2 = bm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, n6f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        oc6 oc6Var = new oc6(context, pj5Var, this, true, z);
        this.k1 = oc6Var;
        oc6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.i1 = imageView2;
        cd9 cd9Var = new cd9(2131624191, bm.M(90.0f), bm.M(90.0f), false, null);
        this.j1 = cd9Var;
        cd9Var.L(42);
        imageView2.setAnimation(cd9Var);
        oc6Var.e(0, null, false);
        oc6Var.b(true);
        oc6Var.setDelegate(new e78(this, (byte) 5));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131748821, null));
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        r1c.X(textView, p0c.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748579;
        } else {
            i = 2131748580;
        }
        textView2.setText(wi6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        r1c.X(textView2, p0c.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(wi6.M0(2131748364, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = p0c.xi;
        r1c.X(textView3, i3, null);
        int M3 = bm.M(8.0f);
        int p = fp2.p(p0c.v0(null, i3, false), 120);
        tx9 h0 = p0c.h0(M3, M3, M3, M3, 0, p, p);
        n1c g = r1c.g(i3, 120);
        textView3.setBackground(h0);
        r1c.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new p25(this, chatFull, pj5Var, (byte) 15));
        linearLayout.addView((View) imageView2, n6f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, n6f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, n6f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(oc6Var, n6f.o(-1, -2));
        linearLayout.addView(textView3, n6f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(j));
        if (M0 != null && bf2.t0(M0)) {
            oc6Var.setLink("https://t.me/" + bf2.K(M0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            oc6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(p0c.I(bm.M(90.0f), p0c.v0(null, i3, z2)));
            int M4 = bm.M(8.0f);
            int p2 = fp2.p(p0c.v0(null, i3, z2), 120);
            textView3.setBackground(p0c.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = p0c.v0(null, p0c.Bi, z2);
            cd9Var.M(v0, "Top");
            cd9Var.M(v0, "Bottom");
            cd9Var.M(v0, "Center");
            oc6Var.h();
            int v02 = p0c.v0(null, p0c.b5, z2);
            this.p1 = v02;
            p0(v02);
            this.o1 = v0;
        }
        z2 = false;
        imageView2.setBackground(p0c.I(bm.M(90.0f), p0c.v0(null, i3, z2)));
        int M42 = bm.M(8.0f);
        int p22 = fp2.p(p0c.v0(null, i3, z2), 120);
        textView3.setBackground(p0c.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = p0c.v0(null, p0c.Bi, z2);
        cd9Var.M(v03, "Top");
        cd9Var.M(v03, "Bottom");
        cd9Var.M(v03, "Center");
        oc6Var.h();
        int v022 = p0c.v0(null, p0c.b5, z2);
        this.p1 = v022;
        p0(v022);
        this.o1 = v03;
    }

    public final void A0(TLRPC.ChatFull chatFull, pj5 pj5Var) {
        or6 or6Var = new or6(chatFull.id, 0, 0L);
        or6Var.m0(chatFull, chatFull.exported_invite);
        pj5Var.presentFragment(or6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            fd9 fd9Var = this.i1;
            if (fd9Var != null) {
                p0c.A1(p0c.v0(null, p0c.xi, false), fd9Var.getBackground());
            }
            int p = fp2.p(p0c.v0(null, p0c.xi, false), 120);
            TextView textView = this.h1;
            if (textView != null && p != this.q1) {
                this.q1 = p;
                p0c.F1(textView.getBackground(), p, true);
            }
            int v0 = p0c.v0(null, p0c.Bi, false);
            cd9 cd9Var = this.j1;
            if (cd9Var != null && v0 != this.o1) {
                this.o1 = v0;
                cd9Var.M(v0, "Top");
                cd9Var.M(v0, "Bottom");
                cd9Var.M(v0, "Center");
            }
            int v02 = p0c.v0(null, p0c.b5, false);
            if (v02 != this.p1) {
                this.p1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        bm.h3(new a58(this, (byte) 17), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.Bi));
    }

    public final void z0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = pk7.u1(this.a).l1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_exportChatInvite, new ca1((byte) 9, this, z));
    }
}
