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
public final class bh8 extends dz0 {
    public final TextView k1;
    public final lc9 l1;
    public final ic9 m1;
    public final jc6 n1;
    public final long o1;
    public boolean p1;
    public o2c q1;
    public int r1;
    public int s1;
    public int t1;

    public bh8(Context context, lj5 lj5Var, dxb dxbVar, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        o2c o2cVar;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        F(yle.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i2, this.K0), 1, -1);
        wme M = ane.M(i2);
        ule uleVar = this.K0;
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar);
        ane.s(imageView, yle.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new cr6(this, (byte) 16));
        int M2 = nm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, euh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        jc6 jc6Var = new jc6(context, lj5Var, this, true, z);
        this.n1 = jc6Var;
        jc6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        ic9 ic9Var = new ic9(2131624204, nm.M(90.0f), nm.M(90.0f), false, null);
        this.m1 = ic9Var;
        ic9Var.L(42);
        imageView2.setAnimation(ic9Var);
        jc6Var.e(0, null, false);
        jc6Var.b(true);
        jc6Var.setDelegate(new c18(this, (byte) 10));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131748791, null));
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        ane.X(textView, yle.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748546;
        } else {
            i = 2131748547;
        }
        textView2.setText(fj6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        ane.X(textView2, yle.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(fj6.M0(2131748301, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = yle.xi;
        ane.X(textView3, i3, null);
        int M3 = nm.M(8.0f);
        int p = so2.p(yle.v0(null, i3, false), 120);
        qw9 h0 = yle.h0(M3, M3, M3, M3, 0, p, p);
        wme g = ane.g(i3, 120);
        textView3.setBackground(h0);
        ane.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new l35(this, dxbVar, lj5Var, (byte) 15));
        linearLayout.addView((View) imageView2, euh.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, euh.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, euh.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(jc6Var, euh.o(-1, -2));
        linearLayout.addView(textView3, euh.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(j));
        if (O0 != null && qe2.t0(O0)) {
            jc6Var.setLink("https://t.me/" + qe2.K(O0, false));
            textView3.setVisibility(8);
        } else if (dxbVar != null && (o2cVar = dxbVar.exported_invite) != null) {
            jc6Var.setLink(o2cVar.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(yle.I(nm.M(90.0f), yle.v0(null, i3, z2)));
            int M4 = nm.M(8.0f);
            int p2 = so2.p(yle.v0(null, i3, z2), 120);
            textView3.setBackground(yle.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = yle.v0(null, yle.Bi, z2);
            ic9Var.M(v0, "Top");
            ic9Var.M(v0, "Bottom");
            ic9Var.M(v0, "Center");
            jc6Var.h();
            int v02 = yle.v0(null, yle.b5, z2);
            this.s1 = v02;
            p0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(yle.I(nm.M(90.0f), yle.v0(null, i3, z2)));
        int M42 = nm.M(8.0f);
        int p22 = so2.p(yle.v0(null, i3, z2), 120);
        textView3.setBackground(yle.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = yle.v0(null, yle.Bi, z2);
        ic9Var.M(v03, "Top");
        ic9Var.M(v03, "Bottom");
        ic9Var.M(v03, "Center");
        jc6Var.h();
        int v022 = yle.v0(null, yle.b5, z2);
        this.s1 = v022;
        p0(v022);
        this.r1 = v03;
    }

    public final void A0(dxb dxbVar, lj5 lj5Var) {
        sr6 sr6Var = new sr6(dxbVar.id, 0, 0L);
        sr6Var.u0(dxbVar, dxbVar.exported_invite);
        lj5Var.presentFragment(sr6Var);
        super.dismiss();
    }

    @Override
    public final ArrayList O() {
        return new ArrayList();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            lc9 lc9Var = this.l1;
            if (lc9Var != null) {
                yle.B1(yle.v0(null, yle.xi, false), lc9Var.getBackground());
            }
            int p = so2.p(yle.v0(null, yle.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                yle.G1(textView.getBackground(), p, true);
            }
            int v0 = yle.v0(null, yle.Bi, false);
            ic9 ic9Var = this.m1;
            if (ic9Var != null && v0 != this.r1) {
                this.r1 = v0;
                ic9Var.M(v0, "Top");
                ic9Var.M(v0, "Bottom");
                ic9Var.M(v0, "Center");
            }
            int v02 = yle.v0(null, yle.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new kv7(this, (byte) 29), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = mk7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new la1(this, z, (byte) 9));
    }
}
