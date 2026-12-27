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
public final class iab extends e11 {
    public final int R1;
    public final LinearLayout S1;
    public final za1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final yg0 Y1;
    public final yg0 Z1;
    public final yg0 a2;
    public final we4 b2;
    public final bab c2;
    public final hab d2;
    public dab e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final cab i2;
    public final TextView j2;
    public final View k2;
    public final kx3 l2;
    public final go0 m2;
    public eab n2;
    public final boolean o2;
    public boolean p2;
    public final vne q2;
    public int r2;
    public int s2;
    public int t2;

    public iab(Context context, krd krdVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, krdVar);
        go0 go0Var;
        int i2;
        int M;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = fxd.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        yg0 yg0Var = new yg0(c);
        this.Y1 = yg0Var;
        yg0Var.b = false;
        ArrayList c2 = fxd.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        yg0 yg0Var2 = new yg0(c2);
        this.Z1 = yg0Var2;
        yg0Var2.b = false;
        this.W1 = fxd.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.W1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.W1.get(i3);
                if (stargiftattributemodel.rarity instanceof a9c) {
                    this.X1.add(stargiftattributemodel);
                    this.W1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new g58((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new g58((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new g58((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new g58((byte) 5)));
        yg0 yg0Var3 = new yg0(this.W1);
        this.a2 = yg0Var3;
        yg0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = an.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        p0(U0);
        D();
        bb5 d = this.Y0.d(new aab(this));
        if (Build.VERSION.SDK_INT >= 31 && pxa.f()) {
            kx3 kx3Var = new kx3(false);
            this.l2 = kx3Var;
            this.Y0.a(kx3Var);
            fb5 fb5Var = new fb5(d);
            fb5Var.f = d;
            fb5Var.d = kx3Var;
            fb5Var.e = -2;
            go0Var = new go0(fb5Var, fb5Var, fb5Var);
            this.m2 = go0Var;
            go0Var.k = true;
            if (il6.e(262144)) {
                M = an.M(8.0f);
            } else {
                M = an.M(48.0f);
            }
            go0Var.d = M;
            go0Var.e = M;
        } else {
            this.l2 = null;
            go0 go0Var2 = new go0(d, d, d);
            this.m2 = go0Var2;
            go0Var = go0Var2;
        }
        go0Var.j = this.Y0;
        we4 we4Var = new we4(3, false);
        this.b2 = we4Var;
        we4Var.O = new rt0(this, (byte) 18);
        this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(we4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new bk7(this, (byte) 29));
        this.Y0.b(this.m1);
        ?? lh3Var = new lh3();
        this.c2 = lh3Var;
        lh3Var.C = false;
        lh3Var.m = false;
        lh3Var.n(280L);
        lh3Var.o(d93.h);
        lh3Var.D = (byte) 30;
        this.m1.setItemAnimator(lh3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        cab cabVar = new cab(this, context, krdVar, new yja(this, (byte) 27), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1));
        this.i2 = cabVar;
        cabVar.d(new idb(1, 1));
        cabVar.setPreviewingAttributes(arrayList);
        cabVar.removeView(cabVar.U);
        int i4 = -1;
        frameLayout.addView(cabVar, tzg.c(-1.0f, -1));
        int i5 = this.v0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(ord.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new nta(this, (byte) 7));
        m6h.a(imageView);
        frameLayout.addView(imageView, tzg.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(ord.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new n69(this, arrayList, (byte) 18));
        m6h.a(imageView2);
        frameLayout.addView(imageView2, tzg.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        sw2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new za1[3];
        this.d2 = new hab(context, krdVar, new rx9(this, (byte) 11));
        int i8 = 0;
        while (true) {
            za1[] za1VarArr = this.T1;
            float f2 = f;
            if (i8 < za1VarArr.length) {
                za1 za1Var = new za1(context);
                za1Var.setClipChildren(false);
                ip ipVar = new ip(context, true, false, false);
                za1Var.c = ipVar;
                ipVar.setTypeface(an.o());
                ipVar.setTextSize(an.M(f2));
                ipVar.setTextColor(i4);
                ipVar.setGravity(i6);
                za1Var.addView(ipVar, tzg.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                za1Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                za1Var.addView(textView2, tzg.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                ip ipVar2 = new ip(context, false, false, false);
                za1Var.d = ipVar2;
                ipVar2.setTypeface(an.o());
                ipVar2.setTextColor(i4);
                ipVar2.setGravity(5);
                ipVar2.getDrawable().U = true;
                ipVar2.setTextSize(an.M(11.0f));
                ipVar2.setPadding(an.M(4.0f), an.M(1.0f), an.M(4.0f), an.M(1.0f));
                ipVar2.setSizeableBackground(new tdb(an.M(10.0f), 285212671));
                za1Var.addView(ipVar2, tzg.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                za1VarArr[i8] = za1Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.T1[i8].b).setText(qo6.M0(2131749313, null));
                        }
                    } else {
                        ((TextView) this.T1[i8].b).setText(qo6.M0(2131749332, null));
                    }
                } else {
                    ((TextView) this.T1[i8].b).setText(qo6.M0(2131749315, null));
                }
                m6h.a(this.T1[i8]);
                this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
                this.T1[i8].setBackground(ord.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                za1[] za1VarArr2 = this.T1;
                za1 za1Var2 = za1VarArr2[i8];
                if (i8 != za1VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(za1Var2, tzg.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.f2.addView(this.S1, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, tzg.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gr2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = tzg.e(-1, 0, 48);
                e.height = an.m;
                this.b.addView(view, e);
                this.d2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                eo0 c3 = this.m2.c(this.d2, null, false);
                c3.r(an.M(4.0f));
                c3.s(an.M(28.0f));
                c3.q(new xn0(ord.X5, krdVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, tzg.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new eab((TL_stars.starGiftAttributeBackdrop) fxd.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) fxd.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) fxd.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                Y0(false);
                oo9 oo9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(oo9Var);
                this.q2 = new vne(oo9Var, viewGroup, new lo5(oo9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new aab(this);
                return;
            }
        }
    }

    public static double V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        z8c z8cVar = starGiftAttribute.rarity;
        if (z8cVar instanceof a9c) {
            return ((a9c) z8cVar).permille;
        }
        if (z8cVar instanceof c9c) {
            return 0.01d;
        }
        if (z8cVar instanceof b9c) {
            return 0.02d;
        }
        if (z8cVar instanceof d9c) {
            return 0.03d;
        }
        if (z8cVar instanceof e9c) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        dab dabVar = new dab(this, this.m1, getContext(), this.R1, new hz8(this, (byte) 25), this.K0);
        this.e2 = dabVar;
        dabVar.r = false;
        return dabVar;
    }

    @Override
    public final oo9 D0(Context context) {
        return new tda(this, context, this.K0, (byte) 5);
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
        return gr2.f(0.1f, ord.u0(ord.c5, this.K0), ord.u0(ord.b5, this.K0));
    }

    public final boolean W0(eab eabVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            eab eabVar2 = this.n2;
            if (eabVar2 != null) {
                if (i == 1) {
                    if (eabVar.a != eabVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (eabVar.b != eabVar2.b) {
                        return false;
                    }
                } else if (i != 0 || eabVar.c != eabVar2.c) {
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
        this.j2.setText(qo6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        cab cabVar = this.i2;
        if (cabVar.getUpgradeImageViewAttribute() != null && cabVar.getUpgradeBackdropAttribute() != null && cabVar.getUpgradePatternAttribute() != null) {
            za1[] za1VarArr = this.T1;
            ((ip) za1VarArr[0].c).c(cabVar.getUpgradeImageViewAttribute().name, z, true);
            ((ip) za1VarArr[0].d).setText(geb.y1(cabVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((ip) za1VarArr[1].c).c(cabVar.getUpgradeBackdropAttribute().name, z, true);
            ((ip) za1VarArr[1].d).c(fc.R0(cabVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((ip) za1VarArr[2].c).c(cabVar.getUpgradePatternAttribute().name, z, true);
            ((ip) za1VarArr[2].d).c(fc.R0(cabVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Z0() {
        gab gabVar;
        eab eabVar;
        oo9 oo9Var = this.m1;
        int childCount = oo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oo9Var.getChildAt(i);
            if ((childAt instanceof gab) && (eabVar = (gabVar = (gab) childAt).w) != null) {
                boolean W0 = W0(eabVar);
                gabVar.c.f(W0, true);
                gabVar.r.a(W0, true);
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
            this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(74.0f) + i);
            hab habVar = this.d2;
            ((ViewGroup.MarginLayoutParams) habVar.getLayoutParams()).bottomMargin = an.M(5.0f) + this.r2;
            habVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{gr2.p(U0, 160), U0 & 16777215});
                }
            }
            hab habVar = this.d2;
            if (habVar != null) {
                int i = ord.Fl;
                krd krdVar = habVar.r;
                int q1 = ord.q1(0.09411765f, ord.u0(i, krdVar));
                ord.q1(0.1254902f, ord.u0(i, krdVar));
                habVar.e.setColor(q1);
                habVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
