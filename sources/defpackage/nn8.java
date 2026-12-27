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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class nn8 extends d01 {
    public final TextView k1;
    public final tj9 l1;
    public final qj9 m1;
    public final ji6 n1;
    public final long o1;
    public boolean p1;
    public TLRPC.TL_chatInviteExported q1;
    public int r1;
    public int s1;
    public int t1;

    public nn8(Context context, vo5 vo5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        G(ord.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i2, this.K0), 1, -1);
        msd M = qsd.M(i2);
        krd krdVar = this.K0;
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar);
        qsd.s(imageView, ord.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new pw6(this, (byte) 16));
        int M2 = an.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, tzg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        ji6 ji6Var = new ji6(context, vo5Var, this, true, z);
        this.n1 = ji6Var;
        ji6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        qj9 qj9Var = new qj9(2131624204, an.M(90.0f), an.M(90.0f), false, null);
        this.m1 = qj9Var;
        qj9Var.L(42);
        imageView2.setAnimation(qj9Var);
        ji6Var.e(0, null, false);
        ji6Var.b(true);
        ji6Var.setDelegate(new ha8(this, (byte) 8));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131748791, null));
        textView.setTypeface(an.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        qsd.X(textView, ord.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748549;
        } else {
            i = 2131748550;
        }
        textView2.setText(qo6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        qsd.X(textView2, ord.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(qo6.M0(2131748334, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = ord.xi;
        qsd.X(textView3, i3, null);
        int M3 = an.M(8.0f);
        int p = gr2.p(ord.v0(null, i3, false), 120);
        e4a h0 = ord.h0(M3, M3, M3, M3, 0, p, p);
        msd g = qsd.g(i3, 120);
        textView3.setBackground(h0);
        qsd.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new l75(this, chatFull, vo5Var, (byte) 15));
        linearLayout.addView((View) imageView2, tzg.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, tzg.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(ji6Var, tzg.o(-1, -2));
        linearLayout.addView(textView3, tzg.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(j));
        if (O0 != null && yg2.t0(O0)) {
            ji6Var.setLink("https://t.me/" + yg2.K(O0, false));
            textView3.setVisibility(8);
        } else if (chatFull != null && (tL_chatInviteExported = chatFull.exported_invite) != null) {
            ji6Var.setLink(tL_chatInviteExported.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(ord.I(an.M(90.0f), ord.v0(null, i3, z2)));
            int M4 = an.M(8.0f);
            int p2 = gr2.p(ord.v0(null, i3, z2), 120);
            textView3.setBackground(ord.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = ord.v0(null, ord.Bi, z2);
            qj9Var.M(v0, "Top");
            qj9Var.M(v0, "Bottom");
            qj9Var.M(v0, "Center");
            ji6Var.h();
            int v02 = ord.v0(null, ord.b5, z2);
            this.s1 = v02;
            p0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(ord.I(an.M(90.0f), ord.v0(null, i3, z2)));
        int M42 = an.M(8.0f);
        int p22 = gr2.p(ord.v0(null, i3, z2), 120);
        textView3.setBackground(ord.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = ord.v0(null, ord.Bi, z2);
        qj9Var.M(v03, "Top");
        qj9Var.M(v03, "Bottom");
        qj9Var.M(v03, "Center");
        ji6Var.h();
        int v022 = ord.v0(null, ord.b5, z2);
        this.s1 = v022;
        p0(v022);
        this.r1 = v03;
    }

    public final void A0(TLRPC.ChatFull chatFull, vo5 vo5Var) {
        jx6 jx6Var = new jx6(chatFull.id, 0, 0L);
        jx6Var.u0(chatFull, chatFull.exported_invite);
        vo5Var.presentFragment(jx6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            tj9 tj9Var = this.l1;
            if (tj9Var != null) {
                ord.B1(ord.v0(null, ord.xi, false), tj9Var.getBackground());
            }
            int p = gr2.p(ord.v0(null, ord.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                ord.G1(textView.getBackground(), p, true);
            }
            int v0 = ord.v0(null, ord.Bi, false);
            qj9 qj9Var = this.m1;
            if (qj9Var != null && v0 != this.r1) {
                this.r1 = v0;
                qj9Var.M(v0, "Top");
                qj9Var.M(v0, "Bottom");
                qj9Var.M(v0, "Center");
            }
            int v02 = ord.v0(null, ord.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new s28(this, (byte) 25), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.h6));
        hashSet.add(Integer.valueOf(ord.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = kq7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new pb1((byte) 9, this, z));
    }
}
