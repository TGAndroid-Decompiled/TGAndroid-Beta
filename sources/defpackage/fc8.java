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
public final class fc8 extends sy0 {
    public final TextView k1;
    public final d79 l1;
    public final a79 m1;
    public final w86 n1;
    public final long o1;
    public boolean p1;
    public kxb q1;
    public int r1;
    public int s1;
    public int t1;

    public fc8(Context context, mg5 mg5Var, lqb lqbVar, long j, boolean z) {
        super(context, false);
        int i;
        boolean z2;
        kxb kxbVar;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        F(ave.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i2 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i2, this.K0), 1, -1);
        xve M = bwe.M(i2);
        wue wueVar = this.K0;
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        bwe.s(imageView, ave.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(2131231318);
        imageView.setOnClickListener(new ln6(this, (byte) 16));
        int M2 = pm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, g2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        w86 w86Var = new w86(context, mg5Var, this, true, z);
        this.n1 = w86Var;
        w86Var.setPermanent(true);
        ?? imageView2 = new ImageView(context);
        this.l1 = imageView2;
        a79 a79Var = new a79(2131624204, pm.M(90.0f), pm.M(90.0f), false, null);
        this.m1 = a79Var;
        a79Var.L(42);
        imageView2.setAnimation(a79Var);
        w86Var.e(0, null, false);
        w86Var.b(true);
        w86Var.setDelegate(new kv7(this, (byte) 12));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131748791, null));
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        bwe.X(textView, ave.A6, null);
        TextView textView2 = new TextView(context);
        if (z) {
            i = 2131748546;
        } else {
            i = 2131748547;
        }
        textView2.setText(rf6.M0(i, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        bwe.X(textView2, ave.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(rf6.M0(2131748301, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 14.0f);
        int i3 = ave.xi;
        bwe.X(textView3, i3, null);
        int M3 = pm.M(8.0f);
        int p = en2.p(ave.v0(null, i3, false), 120);
        rq9 h0 = ave.h0(M3, M3, M3, M3, 0, p, p);
        xve g = bwe.g(i3, 120);
        textView3.setBackground(h0);
        bwe.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new v05(this, lqbVar, mg5Var, (byte) 15));
        linearLayout.addView((View) imageView2, g2i.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, g2i.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(w86Var, g2i.o(-1, -2));
        linearLayout.addView(textView3, g2i.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(j));
        if (O0 != null && gd2.t0(O0)) {
            w86Var.setLink("https://t.me/" + gd2.K(false, O0));
            textView3.setVisibility(8);
        } else if (lqbVar != null && (kxbVar = lqbVar.exported_invite) != null) {
            w86Var.setLink(kxbVar.link);
        } else {
            z2 = false;
            y0(false);
            imageView2.setBackground(ave.I(pm.M(90.0f), ave.v0(null, i3, z2)));
            int M4 = pm.M(8.0f);
            int p2 = en2.p(ave.v0(null, i3, z2), 120);
            textView3.setBackground(ave.h0(M4, M4, M4, M4, 0, p2, p2));
            int v0 = ave.v0(null, ave.Bi, z2);
            a79Var.M(v0, "Top");
            a79Var.M(v0, "Bottom");
            a79Var.M(v0, "Center");
            w86Var.h();
            int v02 = ave.v0(null, ave.b5, z2);
            this.s1 = v02;
            o0(v02);
            this.r1 = v0;
        }
        z2 = false;
        imageView2.setBackground(ave.I(pm.M(90.0f), ave.v0(null, i3, z2)));
        int M42 = pm.M(8.0f);
        int p22 = en2.p(ave.v0(null, i3, z2), 120);
        textView3.setBackground(ave.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = ave.v0(null, ave.Bi, z2);
        a79Var.M(v03, "Top");
        a79Var.M(v03, "Bottom");
        a79Var.M(v03, "Center");
        w86Var.h();
        int v022 = ave.v0(null, ave.b5, z2);
        this.s1 = v022;
        o0(v022);
        this.r1 = v03;
    }

    @Override
    public final ArrayList N() {
        return new ArrayList();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            d79 d79Var = this.l1;
            if (d79Var != null) {
                ave.B1(ave.v0(null, ave.xi, false), d79Var.getBackground());
            }
            int p = en2.p(ave.v0(null, ave.xi, false), 120);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                ave.G1(textView.getBackground(), p, true);
            }
            int v0 = ave.v0(null, ave.Bi, false);
            a79 a79Var = this.m1;
            if (a79Var != null && v0 != this.r1) {
                this.r1 = v0;
                a79Var.M(v0, "Top");
                a79Var.M(v0, "Bottom");
                a79Var.M(v0, "Center");
            }
            int v02 = ave.v0(null, ave.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new sr7(this, (byte) 26), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.Bi));
    }

    public final void y0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        ?? tLMethod = new TLMethod();
        tLMethod.legacy_revoke_permanent = true;
        tLMethod.peer = gg7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x91(this, z, (byte) 9));
    }

    public final void z0(lqb lqbVar, mg5 mg5Var) {
        zn6 zn6Var = new zn6(lqbVar.id, 0, 0L);
        zn6Var.t0(lqbVar, lqbVar.exported_invite);
        mg5Var.presentFragment(zn6Var);
        super.dismiss();
    }
}
