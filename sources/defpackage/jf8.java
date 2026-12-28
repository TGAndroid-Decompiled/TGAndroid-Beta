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
public final class jf8 extends dz0 {
    public final TextView k1;
    public final sa9 l1;
    public final pa9 m1;
    public final fc6 n1;
    public final long o1;
    public boolean p1;
    public xzb q1;
    public int r1;
    public int s1;
    public int t1;

    public jf8(Context context, jj5 jj5Var, vub vubVar, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        xzb xzbVar;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        F(aje.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i2, this.K0), 1, -1);
        yje M = cke.M(i2);
        wie wieVar = this.K0;
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar);
        cke.s(imageView, aje.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new hq6(this, (byte) 16));
        int M2 = nm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, nqh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        fc6 fc6Var = new fc6(context, jj5Var, this, true, z);
        this.n1 = fc6Var;
        fc6Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        pa9 pa9Var = new pa9(2131624204, nm.M(90.0f), nm.M(90.0f), false, null);
        this.m1 = pa9Var;
        pa9Var.L(42);
        imageView2.setAnimation(pa9Var);
        fc6Var.e(0, null, false);
        fc6Var.b(true);
        fc6Var.setDelegate(new e58(this, (byte) 6));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131748791, null));
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        cke.X(textView, aje.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748549;
        } else {
            i = 2131748550;
        }
        textView2.setText(ki6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        cke.X(textView2, aje.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(ki6.M0(2131748334, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = aje.xi;
        cke.X(textView3, i3, null);
        int M3 = nm.M(8.0f);
        int p = ro2.p(aje.v0(null, i3, false), 120);
        wu9 h0 = aje.h0(M3, M3, M3, M3, 0, p, p);
        yje g = cke.g(i3, 120);
        textView3.setBackground(h0);
        cke.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new k35(this, vubVar, jj5Var, (byte) 15));
        linearLayout.addView((View) imageView2, nqh.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, nqh.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(fc6Var, nqh.o(-1, -2));
        linearLayout.addView(textView3, nqh.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(j));
        if (O0 != null && pe2.t0(O0)) {
            fc6Var.setLink("https://t.me/" + pe2.K(O0, false));
            textView3.setVisibility(8);
        } else if (vubVar != null && (xzbVar = vubVar.exported_invite) != null) {
            fc6Var.setLink(xzbVar.link);
        } else {
            z2 = false;
            z0(false);
            imageView2.setBackground(aje.I(nm.M(90.0f), aje.v0(null, i3, z2)));
            int M4 = nm.M(8.0f);
            int p2 = ro2.p(aje.v0(null, i3, z2), 120);
            textView3.setBackground(aje.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = aje.v0(null, aje.Bi, z2);
            pa9Var.M(v0, "Top");
            pa9Var.M(v0, "Bottom");
            pa9Var.M(v0, "Center");
            fc6Var.h();
            int v02 = aje.v0(null, aje.b5, z2);
            this.s1 = v02;
            p0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(aje.I(nm.M(90.0f), aje.v0(null, i3, z2)));
        int M42 = nm.M(8.0f);
        int p22 = ro2.p(aje.v0(null, i3, z2), 120);
        textView3.setBackground(aje.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = aje.v0(null, aje.Bi, z2);
        pa9Var.M(v03, "Top");
        pa9Var.M(v03, "Bottom");
        pa9Var.M(v03, "Center");
        fc6Var.h();
        int v022 = aje.v0(null, aje.b5, z2);
        this.s1 = v022;
        p0(v022);
        this.r1 = v03;
    }

    public final void A0(vub vubVar, jj5 jj5Var) {
        xq6 xq6Var = new xq6(vubVar.id, 0, 0L);
        xq6Var.u0(vubVar, vubVar.exported_invite);
        jj5Var.presentFragment(xq6Var);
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
            sa9 sa9Var = this.l1;
            if (sa9Var != null) {
                aje.B1(aje.v0(null, aje.xi, false), sa9Var.getBackground());
            }
            int p = ro2.p(aje.v0(null, aje.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                aje.G1(textView.getBackground(), p, true);
            }
            int v0 = aje.v0(null, aje.Bi, false);
            pa9 pa9Var = this.m1;
            if (pa9Var != null && v0 != this.r1) {
                this.r1 = v0;
                pa9Var.M(v0, "Top");
                pa9Var.M(v0, "Bottom");
                pa9Var.M(v0, "Center");
            }
            int v02 = aje.v0(null, aje.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new su7(this, (byte) 27), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = gj7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ka1(this, z, (byte) 9));
    }
}
