package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class iua extends sz0 {
    public final int R1;
    public final LinearLayout S1;
    public final b10[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final zf0 Y1;
    public final zf0 Z1;
    public final zf0 a2;
    public final h94 b2;
    public final cua c2;
    public final hua d2;
    public zb e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final dua i2;
    public final TextView j2;
    public final View k2;
    public final ts3 l2;
    public final en0 m2;
    public eua n2;
    public final boolean o2;
    public boolean p2;
    public final iqf q2;
    public int r2;
    public int s2;
    public int t2;

    public iua(Context context, wue wueVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, wueVar);
        en0 en0Var;
        int i2;
        int M;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = d0f.c(twc.class, arrayList);
        this.U1 = c;
        zf0 zf0Var = new zf0(c);
        this.Y1 = zf0Var;
        zf0Var.b = false;
        ArrayList c2 = d0f.c(zwc.class, arrayList);
        this.V1 = c2;
        zf0 zf0Var2 = new zf0(c2);
        this.Z1 = zf0Var2;
        zf0Var2.b = false;
        this.W1 = d0f.c(vwc.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.W1.size()) {
                vwc vwcVar = (vwc) this.W1.get(i3);
                if (vwcVar.rarity instanceof owc) {
                    this.X1.add(vwcVar);
                    this.W1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new zu7((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new zu7((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new zu7((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new zu7((byte) 5)));
        zf0 zf0Var3 = new zf0(this.W1);
        this.a2 = zf0Var3;
        zf0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = pm.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        o0(U0);
        D();
        g45 d = this.Y0.d(new bua(this));
        if (Build.VERSION.SDK_INT >= 31 && oia.f()) {
            ts3 ts3Var = new ts3(false);
            this.l2 = ts3Var;
            this.Y0.a(ts3Var);
            k45 k45Var = new k45(d);
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            en0Var = new en0(k45Var, k45Var, k45Var);
            this.m2 = en0Var;
            en0Var.k = true;
            if (a3i.e(262144)) {
                M = pm.M(8.0f);
            } else {
                M = pm.M(48.0f);
            }
            en0Var.d = M;
            en0Var.e = M;
        } else {
            this.l2 = null;
            en0 en0Var2 = new en0(d, d, d);
            this.m2 = en0Var2;
            en0Var = en0Var2;
        }
        en0Var.j = this.Y0;
        h94 h94Var = new h94(3, false);
        this.b2 = h94Var;
        h94Var.O = new rv(this, (byte) 21);
        this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(h94Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new pma(this, (byte) 3));
        this.Y0.b(this.m1);
        ?? ad3Var = new ad3();
        this.c2 = ad3Var;
        ad3Var.C = false;
        ad3Var.m = false;
        ad3Var.n(280L);
        ad3Var.o(t43.h);
        ad3Var.D = (byte) 30;
        this.m1.setItemAnimator(ad3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        dua duaVar = new dua(this, context, wueVar, new d5a(this, (byte) 29), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1));
        this.i2 = duaVar;
        duaVar.d(new cxa(1, 1));
        duaVar.setPreviewingAttributes(arrayList);
        duaVar.removeView(duaVar.U);
        int i4 = -1;
        frameLayout.addView(duaVar, g2i.c(-1.0f, -1));
        int i5 = this.v0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(ave.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new nea(this, (byte) 7));
        u8i.a(imageView);
        frameLayout.addView(imageView, g2i.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(ave.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        int i6 = 17;
        imageView2.setOnClickListener(new su8(this, arrayList, (byte) 17));
        u8i.a(imageView2);
        frameLayout.addView(imageView2, g2i.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        os2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new b10[3];
        this.d2 = new hua(context, wueVar, new pk9(this, (byte) 11));
        int i8 = 0;
        while (true) {
            b10[] b10VarArr = this.T1;
            float f2 = f;
            if (i8 < b10VarArr.length) {
                b10 b10Var = new b10(context);
                b10Var.setClipChildren(false);
                xo xoVar = new xo(context, true, false, false);
                b10Var.c = xoVar;
                xoVar.setTypeface(pm.o());
                xoVar.setTextSize(pm.M(f2));
                xoVar.setTextColor(i4);
                xoVar.setGravity(i6);
                b10Var.addView(xoVar, g2i.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                b10Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                b10Var.addView(textView2, g2i.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                xo xoVar2 = new xo(context, false, false, false);
                b10Var.d = xoVar2;
                xoVar2.setTypeface(pm.o());
                xoVar2.setTextColor(i4);
                xoVar2.setGravity(5);
                xoVar2.getDrawable().U = true;
                xoVar2.setTextSize(pm.M(11.0f));
                xoVar2.setPadding(pm.M(4.0f), pm.M(1.0f), pm.M(4.0f), pm.M(1.0f));
                xoVar2.setSizeableBackground(new mxa(pm.M(10.0f), 285212671));
                b10Var.addView(xoVar2, g2i.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                b10VarArr[i8] = b10Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.T1[i8].b).setText(rf6.M0(2131749313, null));
                        }
                    } else {
                        ((TextView) this.T1[i8].b).setText(rf6.M0(2131749332, null));
                    }
                } else {
                    ((TextView) this.T1[i8].b).setText(rf6.M0(2131749315, null));
                }
                u8i.a(this.T1[i8]);
                this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
                this.T1[i8].setBackground(ave.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                b10[] b10VarArr2 = this.T1;
                b10 b10Var2 = b10VarArr2[i8];
                if (i8 != b10VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(b10Var2, g2i.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i7 = -1879048193;
                i6 = 17;
            } else {
                this.f2.addView(this.S1, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, g2i.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{en2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = g2i.e(-1, 0, 48);
                e.height = pm.m;
                this.b.addView(view, e);
                this.d2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                cn0 c3 = this.m2.c(this.d2, null, false);
                c3.r(pm.M(4.0f));
                c3.s(pm.M(28.0f));
                c3.q(new vm0(ave.X5, wueVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, g2i.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new eua((twc) d0f.d(arrayList, twc.class), (zwc) d0f.d(arrayList, zwc.class), (vwc) d0f.d(arrayList, vwc.class));
                this.e2.O(false);
                Y0(false);
                rb9 rb9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(rb9Var);
                this.q2 = new iqf(rb9Var, viewGroup, new dg5(rb9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new bua(this);
                return;
            }
        }
    }

    public static double V0(hwc hwcVar) {
        nwc nwcVar = hwcVar.rarity;
        if (nwcVar instanceof owc) {
            return ((owc) nwcVar).permille;
        }
        if (nwcVar instanceof qwc) {
            return 0.01d;
        }
        if (nwcVar instanceof pwc) {
            return 0.02d;
        }
        if (nwcVar instanceof rwc) {
            return 0.03d;
        }
        if (nwcVar instanceof swc) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        zb zbVar = new zb(this, this.m1, getContext(), this.R1, new un8(this, (byte) 25), this.K0);
        this.e2 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final rb9 C0(Context context) {
        return new u98(this, context, this.K0, (byte) 8);
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final boolean P(float f, float f2) {
        FrameLayout frameLayout = this.f2;
        if (frameLayout.getVisibility() == 0 && frameLayout.getY() > f2) {
            return true;
        }
        return false;
    }

    public final int U0() {
        return en2.f(0.1f, ave.u0(ave.c5, this.K0), ave.u0(ave.b5, this.K0));
    }

    public final boolean W0(eua euaVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            eua euaVar2 = this.n2;
            if (euaVar2 != null) {
                if (i == 1) {
                    if (euaVar.a != euaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (euaVar.b != euaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || euaVar.c != euaVar2.c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(int i) {
        int i2;
        int i3;
        if (this.t2 == i) {
            return;
        }
        this.t2 = i;
        if (i == 2) {
            i2 = 2131231121;
        } else {
            i2 = 2131231120;
        }
        this.h2.setImageResource(i2);
        if (i == 2) {
            i3 = 2131749937;
        } else {
            i3 = 2131749938;
        }
        this.j2.setText(rf6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        dua duaVar = this.i2;
        if (duaVar.getUpgradeImageViewAttribute() != null && duaVar.getUpgradeBackdropAttribute() != null && duaVar.getUpgradePatternAttribute() != null) {
            b10[] b10VarArr = this.T1;
            ((xo) b10VarArr[0].c).c(duaVar.getUpgradeImageViewAttribute().name, z, true);
            ((xo) b10VarArr[0].d).setText(zxa.z1(duaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((xo) b10VarArr[1].c).c(duaVar.getUpgradeBackdropAttribute().name, z, true);
            ((xo) b10VarArr[1].d).c(fc.R0(xbi.a(duaVar.getUpgradeBackdropAttribute())), z, true);
            ((xo) b10VarArr[2].c).c(duaVar.getUpgradePatternAttribute().name, z, true);
            ((xo) b10VarArr[2].d).c(fc.R0(xbi.a(duaVar.getUpgradePatternAttribute())), z, true);
        }
    }

    public final void Z0() {
        gua guaVar;
        eua euaVar;
        rb9 rb9Var = this.m1;
        int childCount = rb9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rb9Var.getChildAt(i);
            if ((childAt instanceof gua) && (euaVar = (guaVar = (gua) childAt).w) != null) {
                boolean W0 = W0(euaVar);
                guaVar.c.f(W0, true);
                guaVar.r.a(W0, true);
            }
        }
    }

    @Override
    public final void h0() {
        int i;
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            i = windowInsets.getSystemWindowInsetBottom();
        } else {
            i = 0;
        }
        if (this.r2 != i) {
            this.r2 = i;
            this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(74.0f) + i);
            hua huaVar = this.d2;
            ((ViewGroup.MarginLayoutParams) huaVar.getLayoutParams()).bottomMargin = pm.M(5.0f) + this.r2;
            huaVar.requestLayout();
        }
    }

    @Override
    public final void i0() {
        this.Y0.g();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int U0 = U0();
            if (U0 != this.s2) {
                this.s2 = U0;
                o0(U0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{en2.p(U0, 160), U0 & 16777215});
                }
            }
            hua huaVar = this.d2;
            if (huaVar != null) {
                int i = ave.Fl;
                wue wueVar = huaVar.r;
                int q1 = ave.q1(0.09411765f, ave.u0(i, wueVar));
                ave.q1(0.1254902f, ave.u0(i, wueVar));
                huaVar.e.setColor(q1);
                huaVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
