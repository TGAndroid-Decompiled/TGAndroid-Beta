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
public final class a1b extends d01 {
    public final int R1;
    public final LinearLayout S1;
    public final v91[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final fg0 Y1;
    public final fg0 Z1;
    public final fg0 a2;
    public final ib4 b2;
    public final u0b c2;
    public final z0b d2;
    public xb e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final v0b i2;
    public final TextView j2;
    public final View k2;
    public final ju3 l2;
    public final kn0 m2;
    public w0b n2;
    public final boolean o2;
    public boolean p2;
    public final fif q2;
    public int r2;
    public int s2;
    public int t2;

    public a1b(Context context, ule uleVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, uleVar);
        kn0 kn0Var;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = hre.c(jsc.class, arrayList);
        this.U1 = c;
        fg0 fg0Var = new fg0(c);
        this.Y1 = fg0Var;
        fg0Var.b = false;
        ArrayList c2 = hre.c(psc.class, arrayList);
        this.V1 = c2;
        fg0 fg0Var2 = new fg0(c2);
        this.Z1 = fg0Var2;
        fg0Var2.b = false;
        this.W1 = hre.c(lsc.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.W1.size()) {
                lsc lscVar = (lsc) this.W1.get(i2);
                if (lscVar.rarity instanceof esc) {
                    this.X1.add(lscVar);
                    this.W1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new hz7((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new hz7((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new hz7((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new hz7((byte) 5)));
        fg0 fg0Var3 = new fg0(this.W1);
        this.a2 = fg0Var3;
        fg0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = nm.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        p0(U0);
        D();
        a75 d = this.Y0.d(new t0b(this));
        if (Build.VERSION.SDK_INT >= 31 && apa.f()) {
            ju3 ju3Var = new ju3(false);
            this.l2 = ju3Var;
            this.Y0.a(ju3Var);
            e75 e75Var = new e75(d);
            e75Var.f = d;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            kn0Var = new kn0(e75Var, e75Var, e75Var);
            this.m2 = kn0Var;
            kn0Var.k = true;
            int M = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var.d = M;
            kn0Var.e = M;
        } else {
            this.l2 = null;
            kn0 kn0Var2 = new kn0(d, d, d);
            this.m2 = kn0Var2;
            kn0Var = kn0Var2;
        }
        kn0Var.j = this.Y0;
        ib4 ib4Var = new ib4(3, false);
        this.b2 = ib4Var;
        ib4Var.O = new ts0(this, (byte) 19);
        this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(ib4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new aua(this, (byte) 2));
        this.Y0.b(this.m1);
        ?? re3Var = new re3();
        this.c2 = re3Var;
        re3Var.C = false;
        re3Var.m = false;
        re3Var.n(280L);
        re3Var.o(i63.h);
        re3Var.D = (byte) 30;
        this.m1.setItemAnimator(re3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        v0b v0bVar = new v0b(this, context, uleVar, new qwa(this, (byte) 2), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1));
        this.i2 = v0bVar;
        v0bVar.d(new x3b(1, 1));
        v0bVar.setPreviewingAttributes(arrayList);
        v0bVar.removeView(v0bVar.U);
        int i3 = -1;
        frameLayout.addView(v0bVar, euh.c(-1.0f, -1));
        int i4 = this.v0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(yle.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new yka(this, (byte) 7));
        u0i.a(imageView);
        frameLayout.addView(imageView, euh.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(yle.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new rz8(this, arrayList, (byte) 18));
        u0i.a(imageView2);
        frameLayout.addView(imageView2, euh.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        eu2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i6 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new v91[3];
        this.d2 = new z0b(context, uleVar, new fq9(this, (byte) 11));
        int i7 = 0;
        while (true) {
            v91[] v91VarArr = this.T1;
            float f2 = f;
            if (i7 < v91VarArr.length) {
                v91 v91Var = new v91(context);
                v91Var.setClipChildren(false);
                vo voVar = new vo(context, true, false, false);
                v91Var.c = voVar;
                voVar.setTypeface(nm.o());
                voVar.setTextSize(nm.M(f2));
                voVar.setTextColor(i3);
                voVar.setGravity(i5);
                v91Var.addView(voVar, euh.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                v91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i6);
                textView2.setGravity(i5);
                v91Var.addView(textView2, euh.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                vo voVar2 = new vo(context, false, false, false);
                v91Var.d = voVar2;
                voVar2.setTypeface(nm.o());
                voVar2.setTextColor(i3);
                voVar2.setGravity(5);
                voVar2.getDrawable().U = true;
                voVar2.setTextSize(nm.M(11.0f));
                voVar2.setPadding(nm.M(4.0f), nm.M(1.0f), nm.M(4.0f), nm.M(1.0f));
                voVar2.setSizeableBackground(new i4b(nm.M(10.0f), 285212671));
                v91Var.addView(voVar2, euh.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                v91VarArr[i7] = v91Var;
                if (i7 == 0) {
                    ((TextView) this.T1[i7].b).setText(fj6.M0(2131749315, null));
                } else if (i7 == 1) {
                    ((TextView) this.T1[i7].b).setText(fj6.M0(2131749332, null));
                } else if (i7 == 2) {
                    ((TextView) this.T1[i7].b).setText(fj6.M0(2131749313, null));
                }
                u0i.a(this.T1[i7]);
                this.T1[i7].setOnClickListener(new v0(this, i7, (byte) 26));
                this.T1[i7].setBackground(yle.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                v91[] v91VarArr2 = this.T1;
                linearLayout2.addView(v91VarArr2[i7], euh.q(0, 42, 1.0f, 7, 0, 0, i7 != v91VarArr2.length - 1 ? 11 : 0, 0));
                i7++;
                f = f2;
                i3 = -1;
                i5 = 17;
                i6 = -1879048193;
            } else {
                this.f2.addView(this.S1, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, euh.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{so2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = euh.e(-1, 0, 48);
                e.height = nm.m;
                this.b.addView(view, e);
                this.d2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                in0 c3 = this.m2.c(this.d2, null, false);
                c3.r(nm.M(4.0f));
                c3.s(nm.M(28.0f));
                c3.q(new bn0(yle.X5, uleVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, euh.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new w0b((jsc) hre.d(arrayList, jsc.class), (psc) hre.d(arrayList, psc.class), (lsc) hre.d(arrayList, lsc.class));
                this.e2.O(false);
                Y0(false);
                ch9 ch9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ch9Var);
                this.q2 = new fif(ch9Var, viewGroup, new cj5(ch9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new t0b(this);
                return;
            }
        }
    }

    public static double V0(xrc xrcVar) {
        dsc dscVar = xrcVar.rarity;
        if (dscVar instanceof esc) {
            return ((esc) dscVar).permille;
        }
        if (dscVar instanceof gsc) {
            return 0.01d;
        }
        if (dscVar instanceof fsc) {
            return 0.02d;
        }
        if (dscVar instanceof hsc) {
            return 0.03d;
        }
        if (dscVar instanceof isc) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        xb xbVar = new xb(this, this.m1, getContext(), this.R1, new ps8(this, (byte) 25), this.K0);
        this.e2 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override
    public final ch9 D0(Context context) {
        return new le8(this, context, this.K0, (byte) 7);
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final boolean Q(float f, float f2) {
        FrameLayout frameLayout = this.f2;
        if (frameLayout.getVisibility() == 0 && frameLayout.getY() > f2) {
            return true;
        }
        return false;
    }

    public final int U0() {
        return so2.f(0.1f, yle.u0(yle.c5, this.K0), yle.u0(yle.b5, this.K0));
    }

    public final boolean W0(w0b w0bVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            w0b w0bVar2 = this.n2;
            if (w0bVar2 != null) {
                if (i == 1) {
                    if (w0bVar.a != w0bVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (w0bVar.b != w0bVar2.b) {
                        return false;
                    }
                } else if (i != 0 || w0bVar.c != w0bVar2.c) {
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
        this.j2.setText(fj6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        v0b v0bVar = this.i2;
        if (v0bVar.getUpgradeImageViewAttribute() != null && v0bVar.getUpgradeBackdropAttribute() != null && v0bVar.getUpgradePatternAttribute() != null) {
            v91[] v91VarArr = this.T1;
            ((vo) v91VarArr[0].c).c(v0bVar.getUpgradeImageViewAttribute().name, z, true);
            ((vo) v91VarArr[0].d).setText(v4b.y1(v0bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((vo) v91VarArr[1].c).c(v0bVar.getUpgradeBackdropAttribute().name, z, true);
            ((vo) v91VarArr[1].d).c(dc.R0(h3i.a(v0bVar.getUpgradeBackdropAttribute())), z, true);
            ((vo) v91VarArr[2].c).c(v0bVar.getUpgradePatternAttribute().name, z, true);
            ((vo) v91VarArr[2].d).c(dc.R0(h3i.a(v0bVar.getUpgradePatternAttribute())), z, true);
        }
    }

    public final void Z0() {
        y0b y0bVar;
        w0b w0bVar;
        ch9 ch9Var = this.m1;
        int childCount = ch9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ch9Var.getChildAt(i);
            if ((childAt instanceof y0b) && (w0bVar = (y0bVar = (y0b) childAt).w) != null) {
                boolean W0 = W0(w0bVar);
                y0bVar.c.f(W0, true);
                y0bVar.r.a(W0, true);
            }
        }
    }

    @Override
    public final void i0() {
        int i;
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            i = windowInsets.getSystemWindowInsetBottom();
        } else {
            i = 0;
        }
        if (this.r2 != i) {
            this.r2 = i;
            this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(74.0f) + i);
            z0b z0bVar = this.d2;
            ((ViewGroup.MarginLayoutParams) z0bVar.getLayoutParams()).bottomMargin = nm.M(5.0f) + this.r2;
            z0bVar.requestLayout();
        }
    }

    @Override
    public final void j0() {
        this.Y0.g();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int U0 = U0();
            if (U0 != this.s2) {
                this.s2 = U0;
                p0(U0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{so2.p(U0, 160), U0 & 16777215});
                }
            }
            z0b z0bVar = this.d2;
            if (z0bVar != null) {
                int i = yle.Fl;
                ule uleVar = z0bVar.r;
                int q1 = yle.q1(0.09411765f, yle.u0(i, uleVar));
                yle.q1(0.1254902f, yle.u0(i, uleVar));
                z0bVar.e.setColor(q1);
                z0bVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
