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
public final class ava extends oy0 {
    public final int S1;
    public final LinearLayout T1;
    public final c81[] U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ge0 Z1;
    public final ge0 a2;
    public final ge0 b2;
    public final b84 c2;
    public final tua d2;
    public final zua e2;
    public vua f2;
    public final FrameLayout g2;
    public final ImageView h2;
    public final ImageView i2;
    public final uua j2;
    public final TextView k2;
    public final View l2;
    public final gr3 m2;
    public final ll0 n2;
    public wua o2;
    public final boolean p2;
    public boolean q2;
    public final klc r2;
    public int s2;
    public int t2;
    public int u2;

    public ava(Context context, trb trbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, trbVar);
        ll0 ll0Var;
        int i2;
        int M;
        this.u2 = 1;
        this.S1 = i;
        this.p2 = z;
        ArrayList c = ywb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.V1 = c;
        ge0 ge0Var = new ge0(c);
        this.Z1 = ge0Var;
        ge0Var.b = false;
        ArrayList c2 = ywb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.W1 = c2;
        ge0 ge0Var2 = new ge0(c2);
        this.a2 = ge0Var2;
        ge0Var2.b = false;
        this.X1 = ywb.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.Y1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.X1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.X1.get(i3);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.Y1.add(stargiftattributemodel);
                    this.X1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new ps7((byte) 3)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new ps7((byte) 4)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new ps7((byte) 5)));
        List.EL.sort(this.Y1, Comparator$CC.comparingDouble(new ps7((byte) 5)));
        ge0 ge0Var3 = new ge0(this.X1);
        this.b2 = ge0Var3;
        ge0Var3.b = false;
        ViewParent parent = this.o1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.o1);
        }
        this.F1 = false;
        this.E1 = hl.M(6.0f);
        this.x = true;
        int Z0 = Z0();
        this.t2 = Z0;
        t0(Z0);
        J();
        g15 d = this.X0.d(new sua(this));
        if (Build.VERSION.SDK_INT >= 31 && qia.f()) {
            gr3 gr3Var = new gr3(false);
            this.m2 = gr3Var;
            this.X0.a(gr3Var);
            j15 j15Var = new j15(d);
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
            this.n2 = ll0Var;
            ll0Var.k = true;
            if (oa6.e(262144)) {
                M = hl.M(8.0f);
            } else {
                M = hl.M(48.0f);
            }
            ll0Var.d = M;
            ll0Var.e = M;
        } else {
            this.m2 = null;
            ll0 ll0Var2 = new ll0(d, d, d);
            this.n2 = ll0Var2;
            ll0Var = ll0Var2;
        }
        ll0Var.j = this.X0;
        b84 b84Var = new b84(3, false);
        this.c2 = b84Var;
        b84Var.O = new cr1(this, (byte) 17);
        this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(74.0f));
        this.n1.setClipToPadding(false);
        this.n1.setLayoutManager(b84Var);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.j(new jc8(this, (byte) 25));
        this.X0.b(this.n1);
        ?? lc3Var = new lc3();
        this.d2 = lc3Var;
        lc3Var.C = false;
        lc3Var.m = false;
        lc3Var.n(280L);
        lc3Var.o(v43.h);
        lc3Var.D = (byte) 30;
        this.n1.setItemAnimator(lc3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        frameLayout.setClipChildren(false);
        uua uuaVar = new uua(this, context, trbVar, new lqa(this, (byte) 3), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1));
        this.j2 = uuaVar;
        uuaVar.d(new uxa(1, 1));
        uuaVar.setPreviewingAttributes(arrayList);
        uuaVar.removeView(uuaVar.Q);
        int i4 = -1;
        frameLayout.addView(uuaVar, rwe.c(-1.0f, -1));
        int i5 = this.u0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.h2 = imageView;
        imageView.setBackground(xrb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new cr8(this, (byte) 29));
        c3f.a(imageView);
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.i2 = imageView2;
        imageView2.setBackground(xrb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new b19(this, arrayList, (byte) 15));
        c3f.a(imageView2);
        frameLayout.addView(imageView2, rwe.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.k2 = l;
        float f = 13.0f;
        ls2.q(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.U1 = new c81[3];
        this.e2 = new zua(context, trbVar, new hl9(this, (byte) 7));
        int i8 = 0;
        while (true) {
            c81[] c81VarArr = this.U1;
            if (i8 < c81VarArr.length) {
                c81 c81Var = new c81(context);
                float f2 = f;
                c81Var.setClipChildren(false);
                in inVar = new in(context, true, false, false);
                c81Var.c = inVar;
                inVar.setTypeface(hl.o());
                inVar.setTextSize(hl.M(f2));
                inVar.setTextColor(i4);
                inVar.setGravity(i6);
                c81Var.addView(inVar, rwe.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                c81Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                c81Var.addView(textView2, rwe.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                in inVar2 = new in(context, false, false, false);
                c81Var.d = inVar2;
                inVar2.setTypeface(hl.o());
                inVar2.setTextColor(i4);
                inVar2.setGravity(5);
                inVar2.getDrawable().U = true;
                inVar2.setTextSize(hl.M(11.0f));
                inVar2.setPadding(hl.M(4.0f), hl.M(1.0f), hl.M(4.0f), hl.M(1.0f));
                inVar2.setSizeableBackground(new fya(hl.M(10.0f), 285212671));
                c81Var.addView(inVar2, rwe.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                c81VarArr[i8] = c81Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.U1[i8].b).setText(xd6.M0(2131749405, null));
                        }
                    } else {
                        ((TextView) this.U1[i8].b).setText(xd6.M0(2131749424, null));
                    }
                } else {
                    ((TextView) this.U1[i8].b).setText(xd6.M0(2131749407, null));
                }
                c3f.a(this.U1[i8]);
                this.U1[i8].setOnClickListener(new w0(this, i8, (byte) 24));
                this.U1[i8].setBackground(xrb.Z(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.T1;
                c81[] c81VarArr2 = this.U1;
                c81 c81Var2 = c81VarArr2[i8];
                if (i8 != c81VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(c81Var2, rwe.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i7 = -1879048193;
                i6 = 17;
            } else {
                this.g2.addView(this.T1, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.g2, rwe.e(-1, 315, 55));
                int Z02 = Z0();
                View view = new View(context);
                this.l2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fn2.o(Z02, 160), Z02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = rwe.e(-1, 0, 48);
                e.height = hl.m;
                this.b.addView(view, e);
                this.e2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                jl0 c3 = this.n2.c(this.e2, null, false);
                c3.r(hl.M(4.0f));
                c3.s(hl.M(28.0f));
                c3.q(new cl0(xrb.d6, trbVar));
                this.e2.setBackground(c3);
                this.b.addView(this.e2, rwe.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.o2 = new wua((TL_stars.starGiftAttributeBackdrop) ywb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) ywb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) ywb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.f2.O(false);
                d1(false);
                ra9 ra9Var = this.n1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ra9Var);
                this.r2 = new klc(ra9Var, viewGroup, new je5(ra9Var, (byte) 0));
                this.X0.i(this.b);
                n05 n05Var = this.X0;
                n05Var.a = new sua(this);
                n05Var.d = new y05(hl.M(48.0f));
                return;
            }
        }
    }

    public static double a1(TL_stars.StarGiftAttribute starGiftAttribute) {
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
    public final qa9 H0(ra9 ra9Var) {
        vua vuaVar = new vua(this, this.n1, getContext(), this.S1, new wl8(this, (byte) 24), this.J0);
        this.f2 = vuaVar;
        vuaVar.r = false;
        return vuaVar;
    }

    @Override
    public final ra9 I0(Context context) {
        return new yz9(this, context, this.J0, (byte) 4);
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public final boolean U(float f, float f2) {
        FrameLayout frameLayout = this.g2;
        if (frameLayout.getVisibility() == 0 && frameLayout.getY() > f2) {
            return true;
        }
        return false;
    }

    public final int Z0() {
        return fn2.f(0.1f, xrb.v0(xrb.i5, this.J0), xrb.v0(xrb.h5, this.J0));
    }

    public final boolean b1(wua wuaVar) {
        if (this.u2 != 1) {
            int i = this.e2.s;
            wua wuaVar2 = this.o2;
            if (wuaVar2 != null) {
                if (i == 1) {
                    if (wuaVar.a != wuaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (wuaVar.b != wuaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || wuaVar.c != wuaVar2.c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c1(int i) {
        int i2;
        int i3;
        if (this.u2 == i) {
            return;
        }
        this.u2 = i;
        if (i == 2) {
            i2 = 2131231120;
        } else {
            i2 = 2131231119;
        }
        this.i2.setImageResource(i2);
        if (i == 2) {
            i3 = 2131750010;
        } else {
            i3 = 2131750011;
        }
        this.k2.setText(xd6.M0(i3, null));
        e1();
    }

    public final void d1(boolean z) {
        uua uuaVar = this.j2;
        if (uuaVar.getUpgradeImageViewAttribute() != null && uuaVar.getUpgradeBackdropAttribute() != null && uuaVar.getUpgradePatternAttribute() != null) {
            c81[] c81VarArr = this.U1;
            ((in) c81VarArr[0].c).c(uuaVar.getUpgradeImageViewAttribute().name, z, true);
            ((in) c81VarArr[0].d).setText(sya.A1(uuaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((in) c81VarArr[1].c).c(uuaVar.getUpgradeBackdropAttribute().name, z, true);
            ((in) c81VarArr[1].d).c(cc.I0(uuaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((in) c81VarArr[2].c).c(uuaVar.getUpgradePatternAttribute().name, z, true);
            ((in) c81VarArr[2].d).c(cc.I0(uuaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void e1() {
        yua yuaVar;
        wua wuaVar;
        ra9 ra9Var = this.n1;
        int childCount = ra9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ra9Var.getChildAt(i);
            if ((childAt instanceof yua) && (wuaVar = (yuaVar = (yua) childAt).w) != null) {
                boolean b1 = b1(wuaVar);
                yuaVar.c.f(b1, true);
                yuaVar.r.a(b1, true);
            }
        }
    }

    @Override
    public final void n0() {
        int i;
        WindowInsets windowInsets = this.h;
        if (windowInsets != null) {
            i = windowInsets.getSystemWindowInsetBottom();
        } else {
            i = 0;
        }
        if (this.s2 != i) {
            this.s2 = i;
            this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(74.0f) + i);
            zua zuaVar = this.e2;
            ((ViewGroup.MarginLayoutParams) zuaVar.getLayoutParams()).bottomMargin = hl.M(5.0f) + this.s2;
            zuaVar.requestLayout();
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int Z0 = Z0();
            if (Z0 != this.t2) {
                this.t2 = Z0;
                t0(Z0);
                View view = this.l2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{fn2.o(Z0, 160), Z0 & 16777215});
                }
            }
            zua zuaVar = this.e2;
            if (zuaVar != null) {
                int i = xrb.Nl;
                trb trbVar = zuaVar.r;
                int p1 = xrb.p1(0.09411765f, xrb.v0(i, trbVar));
                xrb.p1(0.1254902f, xrb.v0(i, trbVar));
                zuaVar.e.setColor(p1);
                zuaVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.X0.g();
    }
}
