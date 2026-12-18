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
public final class t8b extends k01 {
    public final int R1;
    public final LinearLayout S1;
    public final ga1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ag0 Y1;
    public final ag0 Z1;
    public final ag0 a2;
    public final zd4 b2;
    public final m8b c2;
    public final s8b d2;
    public o8b e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final n8b i2;
    public final TextView j2;
    public final View k2;
    public final jw3 l2;
    public final jn0 m2;
    public p8b n2;
    public final boolean o2;
    public boolean p2;
    public final f2d q2;
    public int r2;
    public int s2;
    public int t2;

    public t8b(Context context, f6c f6cVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, f6cVar);
        jn0 jn0Var;
        int i2;
        int M;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = vbc.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        ag0 ag0Var = new ag0(c);
        this.Y1 = ag0Var;
        ag0Var.b = false;
        ArrayList c2 = vbc.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        ag0 ag0Var2 = new ag0(c2);
        this.Z1 = ag0Var2;
        ag0Var2.b = false;
        this.W1 = vbc.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new x38((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new x38((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new x38((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new x38((byte) 5)));
        ag0 ag0Var3 = new ag0(this.W1);
        this.a2 = ag0Var3;
        ag0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = cm.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.s2 = T0;
        n0(T0);
        D();
        y95 d = this.Y0.d(new l8b(this));
        if (Build.VERSION.SDK_INT >= 31 && hwa.f()) {
            jw3 jw3Var = new jw3(false);
            this.l2 = jw3Var;
            this.Y0.a(jw3Var);
            ca5 ca5Var = new ca5(d);
            ca5Var.f = d;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
            this.m2 = jn0Var;
            jn0Var.k = true;
            if (fk6.e(262144)) {
                M = cm.M(8.0f);
            } else {
                M = cm.M(48.0f);
            }
            jn0Var.d = M;
            jn0Var.e = M;
        } else {
            this.l2 = null;
            jn0 jn0Var2 = new jn0(d, d, d);
            this.m2 = jn0Var2;
            jn0Var = jn0Var2;
        }
        jn0Var.j = this.Y0;
        zd4 zd4Var = new zd4(3, false);
        this.b2 = zd4Var;
        zd4Var.O = new ws0(this, (byte) 18);
        this.m1.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(zd4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new xu7(this, (byte) 28));
        this.Y0.b(this.m1);
        ?? pg3Var = new pg3();
        this.c2 = pg3Var;
        pg3Var.C = false;
        pg3Var.m = false;
        pg3Var.n(280L);
        pg3Var.o(i83.h);
        pg3Var.D = (byte) 30;
        this.m1.setItemAnimator(pg3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        n8b n8bVar = new n8b(this, context, f6cVar, new cla(this, (byte) 24), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1));
        this.i2 = n8bVar;
        n8bVar.d(new rbb(1, 1));
        n8bVar.setPreviewingAttributes(arrayList);
        n8bVar.removeView(n8bVar.U);
        int i4 = -1;
        frameLayout.addView(n8bVar, zdf.c(-1.0f, -1));
        int i5 = this.v0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(j6c.W(0, 285212671, 16, 16));
        imageView.setImageResource(2131231248);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new wya(this, (byte) 4));
        nkf.a(imageView);
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(j6c.W(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new g59(this, arrayList, (byte) 18));
        nkf.a(imageView2);
        frameLayout.addView(imageView2, zdf.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = l;
        float f = 13.0f;
        xv2.q(13.0f, 1, 2131749985, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new ga1[3];
        this.d2 = new s8b(context, f6cVar, new nx9(this, (byte) 8));
        int i8 = 0;
        while (true) {
            ga1[] ga1VarArr = this.T1;
            if (i8 < ga1VarArr.length) {
                ga1 ga1Var = new ga1(context);
                float f2 = f;
                ga1Var.setClipChildren(false);
                ko koVar = new ko(context, true, false, false);
                ga1Var.c = koVar;
                koVar.setTypeface(cm.o());
                koVar.setTextSize(cm.M(f2));
                koVar.setTextColor(i4);
                koVar.setGravity(i6);
                ga1Var.addView(koVar, zdf.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                ga1Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                ga1Var.addView(textView2, zdf.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                ko koVar2 = new ko(context, false, false, false);
                ga1Var.d = koVar2;
                koVar2.setTypeface(cm.o());
                koVar2.setTextColor(i4);
                koVar2.setGravity(5);
                koVar2.getDrawable().U = true;
                koVar2.setTextSize(cm.M(11.0f));
                koVar2.setPadding(cm.M(4.0f), cm.M(1.0f), cm.M(4.0f), cm.M(1.0f));
                koVar2.setSizeableBackground(new ccb(cm.M(10.0f), 285212671));
                ga1Var.addView(koVar2, zdf.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                ga1VarArr[i8] = ga1Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.T1[i8].b).setText(on6.M0(2131749356, null));
                        }
                    } else {
                        ((TextView) this.T1[i8].b).setText(on6.M0(2131749375, null));
                    }
                } else {
                    ((TextView) this.T1[i8].b).setText(on6.M0(2131749358, null));
                }
                nkf.a(this.T1[i8]);
                this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
                this.T1[i8].setBackground(j6c.W(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                ga1[] ga1VarArr2 = this.T1;
                ga1 ga1Var2 = ga1VarArr2[i8];
                if (i8 != ga1VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(ga1Var2, zdf.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.f2.addView(this.S1, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, zdf.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lq2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = zdf.e(-1, 0, 48);
                e.height = cm.m;
                this.b.addView(view, e);
                this.d2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                hn0 c3 = this.m2.c(this.d2, null, false);
                c3.r(cm.M(4.0f));
                c3.s(cm.M(28.0f));
                c3.q(new an0(j6c.X5, f6cVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, zdf.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new p8b((TL_stars.starGiftAttributeBackdrop) vbc.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) vbc.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) vbc.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                X0(false);
                bn9 bn9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(bn9Var);
                this.q2 = new f2d(bn9Var, viewGroup, new nn5(bn9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new l8b(this);
                return;
            }
        }
    }

    public static double U0(TL_stars.StarGiftAttribute starGiftAttribute) {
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
    public final an9 B0(bn9 bn9Var) {
        o8b o8bVar = new o8b(this, this.m1, getContext(), this.R1, new zx8(this, (byte) 25), this.K0);
        this.e2 = o8bVar;
        o8bVar.r = false;
        return o8bVar;
    }

    @Override
    public final bn9 C0(Context context) {
        return new mca(this, context, this.K0, (byte) 5);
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

    public final int T0() {
        return lq2.f(0.1f, j6c.u0(j6c.c5, this.K0), j6c.u0(j6c.b5, this.K0));
    }

    public final boolean V0(p8b p8bVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            p8b p8bVar2 = this.n2;
            if (p8bVar2 != null) {
                if (i == 1) {
                    if (p8bVar.a != p8bVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (p8bVar.b != p8bVar2.b) {
                        return false;
                    }
                } else if (i != 0 || p8bVar.c != p8bVar2.c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void W0(int i) {
        int i2;
        int i3;
        if (this.t2 == i) {
            return;
        }
        this.t2 = i;
        if (i == 2) {
            i2 = 2131231120;
        } else {
            i2 = 2131231119;
        }
        this.h2.setImageResource(i2);
        if (i == 2) {
            i3 = 2131749984;
        } else {
            i3 = 2131749985;
        }
        this.j2.setText(on6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        n8b n8bVar = this.i2;
        if (n8bVar.getUpgradeImageViewAttribute() != null && n8bVar.getUpgradeBackdropAttribute() != null && n8bVar.getUpgradePatternAttribute() != null) {
            ga1[] ga1VarArr = this.T1;
            ((ko) ga1VarArr[0].c).c(n8bVar.getUpgradeImageViewAttribute().name, z, true);
            ((ko) ga1VarArr[0].d).setText(pcb.w1(n8bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((ko) ga1VarArr[1].c).c(n8bVar.getUpgradeBackdropAttribute().name, z, true);
            ((ko) ga1VarArr[1].d).c(fc.R0(n8bVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((ko) ga1VarArr[2].c).c(n8bVar.getUpgradePatternAttribute().name, z, true);
            ((ko) ga1VarArr[2].d).c(fc.R0(n8bVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        r8b r8bVar;
        p8b p8bVar;
        bn9 bn9Var = this.m1;
        int childCount = bn9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bn9Var.getChildAt(i);
            if ((childAt instanceof r8b) && (p8bVar = (r8bVar = (r8b) childAt).w) != null) {
                boolean V0 = V0(p8bVar);
                r8bVar.c.g(V0, true);
                r8bVar.r.a(V0, true);
            }
        }
    }

    @Override
    public final void g0() {
        int i;
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            i = windowInsets.getSystemWindowInsetBottom();
        } else {
            i = 0;
        }
        if (this.r2 != i) {
            this.r2 = i;
            this.m1.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(74.0f) + i);
            s8b s8bVar = this.d2;
            ((ViewGroup.MarginLayoutParams) s8bVar.getLayoutParams()).bottomMargin = cm.M(5.0f) + this.r2;
            s8bVar.requestLayout();
        }
    }

    @Override
    public final void h0() {
        this.Y0.g();
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            int T0 = T0();
            if (T0 != this.s2) {
                this.s2 = T0;
                n0(T0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{lq2.o(T0, 160), T0 & 16777215});
                }
            }
            s8b s8bVar = this.d2;
            if (s8bVar != null) {
                int i = j6c.Fl;
                f6c f6cVar = s8bVar.r;
                int p1 = j6c.p1(0.09411765f, j6c.u0(i, f6cVar));
                j6c.p1(0.1254902f, j6c.u0(i, f6cVar));
                s8bVar.e.setColor(p1);
                s8bVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
