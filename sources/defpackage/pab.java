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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class pab extends k11 {
    public final int R1;
    public final LinearLayout S1;
    public final fb1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bh0 Y1;
    public final bh0 Z1;
    public final bh0 a2;
    public final df4 b2;
    public final iab c2;
    public final oab d2;
    public kab e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final jab i2;
    public final TextView j2;
    public final View k2;
    public final qx3 l2;
    public final ko0 m2;
    public lab n2;
    public final boolean o2;
    public boolean p2;
    public final p4d q2;
    public int r2;
    public int s2;
    public int t2;

    public pab(Context context, h8c h8cVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, h8cVar);
        ko0 ko0Var;
        int i2;
        int M;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = aec.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        bh0 bh0Var = new bh0(c);
        this.Y1 = bh0Var;
        bh0Var.b = false;
        ArrayList c2 = aec.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        bh0 bh0Var2 = new bh0(c2);
        this.Z1 = bh0Var2;
        bh0Var2.b = false;
        this.W1 = aec.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.W1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.W1.get(i3);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.X1.add(stargiftattributemodel);
                    this.W1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new l58((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new l58((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new l58((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new l58((byte) 5)));
        bh0 bh0Var3 = new bh0(this.W1);
        this.a2 = bh0Var3;
        bh0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = cn.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        o0(U0);
        E();
        hb5 d = this.Y0.d(new hab(this));
        if (Build.VERSION.SDK_INT >= 31 && yxa.f()) {
            qx3 qx3Var = new qx3(false);
            this.l2 = qx3Var;
            this.Y0.a(qx3Var);
            lb5 lb5Var = new lb5(d);
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
            this.m2 = ko0Var;
            ko0Var.k = true;
            if (ol6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            ko0Var.d = M;
            ko0Var.e = M;
        } else {
            this.l2 = null;
            ko0 ko0Var2 = new ko0(d, d, d);
            this.m2 = ko0Var2;
            ko0Var = ko0Var2;
        }
        ko0Var.j = this.Y0;
        df4 df4Var = new df4(3, false);
        this.b2 = df4Var;
        df4Var.O = new wt0(this, (byte) 18);
        this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(df4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new lk7(this, (byte) 29));
        this.Y0.b(this.m1);
        ?? th3Var = new th3();
        this.c2 = th3Var;
        th3Var.C = false;
        th3Var.m = false;
        th3Var.n(280L);
        th3Var.o(m93.h);
        th3Var.D = (byte) 30;
        this.m1.setItemAnimator(th3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        jab jabVar = new jab(this, context, h8cVar, new fka(this, (byte) 27), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1));
        this.i2 = jabVar;
        jabVar.d(new odb(1, 1));
        jabVar.setPreviewingAttributes(arrayList);
        jabVar.removeView(jabVar.U);
        int i4 = -1;
        frameLayout.addView(jabVar, mgf.c(-1.0f, -1));
        int i5 = this.v0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(l8c.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new rxa(this, (byte) 6));
        anf.a(imageView);
        frameLayout.addView(imageView, mgf.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(l8c.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new s69(this, arrayList, (byte) 18));
        anf.a(imageView2);
        frameLayout.addView(imageView2, mgf.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        ax2.q(13.0f, 1, 2131749939, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new fb1[3];
        this.d2 = new oab(context, h8cVar, new fz9(this, (byte) 11));
        int i8 = 0;
        while (true) {
            fb1[] fb1VarArr = this.T1;
            float f2 = f;
            if (i8 < fb1VarArr.length) {
                fb1 fb1Var = new fb1(context);
                fb1Var.setClipChildren(false);
                kp kpVar = new kp(context, true, false, false);
                fb1Var.c = kpVar;
                kpVar.setTypeface(cn.o());
                kpVar.setTextSize(cn.M(f2));
                kpVar.setTextColor(i4);
                kpVar.setGravity(i6);
                fb1Var.addView(kpVar, mgf.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                fb1Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                fb1Var.addView(textView2, mgf.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                kp kpVar2 = new kp(context, false, false, false);
                fb1Var.d = kpVar2;
                kpVar2.setTypeface(cn.o());
                kpVar2.setTextColor(i4);
                kpVar2.setGravity(5);
                kpVar2.getDrawable().U = true;
                kpVar2.setTextSize(cn.M(11.0f));
                kpVar2.setPadding(cn.M(4.0f), cn.M(1.0f), cn.M(4.0f), cn.M(1.0f));
                kpVar2.setSizeableBackground(new zdb(cn.M(10.0f), 285212671));
                fb1Var.addView(kpVar2, mgf.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                fb1VarArr[i8] = fb1Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.T1[i8].b).setText(xo6.M0(2131749310, null));
                        }
                    } else {
                        ((TextView) this.T1[i8].b).setText(xo6.M0(2131749329, null));
                    }
                } else {
                    ((TextView) this.T1[i8].b).setText(xo6.M0(2131749312, null));
                }
                anf.a(this.T1[i8]);
                this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
                this.T1[i8].setBackground(l8c.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                fb1[] fb1VarArr2 = this.T1;
                fb1 fb1Var2 = fb1VarArr2[i8];
                if (i8 != fb1VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(fb1Var2, mgf.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.f2.addView(this.S1, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, mgf.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{or2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = mgf.e(-1, 0, 48);
                e.height = cn.m;
                this.b.addView(view, e);
                this.d2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                io0 c3 = this.m2.c(this.d2, null, false);
                c3.r(cn.M(4.0f));
                c3.s(cn.M(28.0f));
                c3.q(new bo0(l8c.X5, h8cVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, mgf.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new lab((TL_stars.starGiftAttributeBackdrop) aec.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) aec.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) aec.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                Y0(false);
                uo9 uo9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(uo9Var);
                this.q2 = new p4d(uo9Var, viewGroup, new uo5(uo9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new hab(this);
                return;
            }
        }
    }

    public static double V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        TL_stars.StarGiftAttributeRarity starGiftAttributeRarity = starGiftAttribute.rarity;
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            return ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            return 0.01d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            return 0.02d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            return 0.03d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        kab kabVar = new kab(this, this.m1, getContext(), this.R1, new mz8(this, (byte) 25), this.K0);
        this.e2 = kabVar;
        kabVar.r = false;
        return kabVar;
    }

    @Override
    public final uo9 D0(Context context) {
        return new bea(this, context, this.K0, (byte) 5);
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
        return or2.f(0.1f, l8c.u0(l8c.c5, this.K0), l8c.u0(l8c.b5, this.K0));
    }

    public final boolean W0(lab labVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            lab labVar2 = this.n2;
            if (labVar2 != null) {
                if (i == 1) {
                    if (labVar.a != labVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (labVar.b != labVar2.b) {
                        return false;
                    }
                } else if (i != 0 || labVar.c != labVar2.c) {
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
            i3 = 2131749938;
        } else {
            i3 = 2131749939;
        }
        this.j2.setText(xo6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        jab jabVar = this.i2;
        if (jabVar.getUpgradeImageViewAttribute() != null && jabVar.getUpgradeBackdropAttribute() != null && jabVar.getUpgradePatternAttribute() != null) {
            fb1[] fb1VarArr = this.T1;
            ((kp) fb1VarArr[0].c).c(jabVar.getUpgradeImageViewAttribute().name, z, true);
            ((kp) fb1VarArr[0].d).setText(meb.y1(jabVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((kp) fb1VarArr[1].c).c(jabVar.getUpgradeBackdropAttribute().name, z, true);
            ((kp) fb1VarArr[1].d).c(fc.R0(jabVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((kp) fb1VarArr[2].c).c(jabVar.getUpgradePatternAttribute().name, z, true);
            ((kp) fb1VarArr[2].d).c(fc.R0(jabVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Z0() {
        nab nabVar;
        lab labVar;
        uo9 uo9Var = this.m1;
        int childCount = uo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uo9Var.getChildAt(i);
            if ((childAt instanceof nab) && (labVar = (nabVar = (nab) childAt).w) != null) {
                boolean W0 = W0(labVar);
                nabVar.c.f(W0, true);
                nabVar.r.a(W0, true);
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
            this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(74.0f) + i);
            oab oabVar = this.d2;
            ((ViewGroup.MarginLayoutParams) oabVar.getLayoutParams()).bottomMargin = cn.M(5.0f) + this.r2;
            oabVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{or2.p(U0, 160), U0 & 16777215});
                }
            }
            oab oabVar = this.d2;
            if (oabVar != null) {
                int i = l8c.Fl;
                h8c h8cVar = oabVar.r;
                int q1 = l8c.q1(0.09411765f, l8c.u0(i, h8cVar));
                l8c.q1(0.1254902f, l8c.u0(i, h8cVar));
                oabVar.e.setColor(q1);
                oabVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
