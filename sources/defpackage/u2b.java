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
public final class u2b extends sz0 {
    public final int O1;
    public final LinearLayout P1;
    public final m91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final pf0 V1;
    public final pf0 W1;
    public final pf0 X1;
    public final ma4 Y1;
    public final n2b Z1;
    public final t2b a2;
    public p2b b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final o2b f2;
    public final TextView g2;
    public final View h2;
    public final wt3 i2;
    public final sm0 j2;
    public q2b k2;
    public final boolean l2;
    public boolean m2;
    public final fvc n2;
    public int o2;
    public int p2;
    public int q2;

    public u2b(Context context, k0c k0cVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, k0cVar);
        sm0 sm0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = c6c.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        pf0 pf0Var = new pf0(c);
        this.V1 = pf0Var;
        pf0Var.b = false;
        ArrayList c2 = c6c.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        pf0 pf0Var2 = new pf0(c2);
        this.W1 = pf0Var2;
        pf0Var2.b = false;
        this.T1 = c6c.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        if (z) {
            int i3 = 0;
            while (i3 < this.T1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.T1.get(i3);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.U1.add(stargiftattributemodel);
                    this.T1.remove(i3);
                    i3--;
                }
                i3++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new zy7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new zy7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new zy7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new zy7((byte) 5)));
        pf0 pf0Var3 = new pf0(this.T1);
        this.X1 = pf0Var3;
        pf0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = bm.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.p2 = U0;
        p0(U0);
        F();
        u55 d = this.V0.d(new m2b(this));
        if (Build.VERSION.SDK_INT >= 31 && hqa.f()) {
            wt3 wt3Var = new wt3(false);
            this.i2 = wt3Var;
            this.V0.a(wt3Var);
            y55 y55Var = new y55(d);
            y55Var.f = d;
            y55Var.d = wt3Var;
            y55Var.e = -2;
            sm0Var = new sm0(y55Var, y55Var, y55Var);
            this.j2 = sm0Var;
            sm0Var.k = true;
            if (nf6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            sm0Var.d = M;
            sm0Var.e = M;
        } else {
            this.i2 = null;
            sm0 sm0Var2 = new sm0(d, d, d);
            this.j2 = sm0Var2;
            sm0Var = sm0Var2;
        }
        sm0Var.j = this.V0;
        ma4 ma4Var = new ma4(3, false);
        this.Y1 = ma4Var;
        ma4Var.O = new es0(this, (byte) 18);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(ma4Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.l(new eq7(this, (byte) 28));
        this.V0.b(this.j1);
        ?? qe3Var = new qe3();
        this.Z1 = qe3Var;
        qe3Var.C = false;
        qe3Var.m = false;
        qe3Var.n(280L);
        qe3Var.o(a73.h);
        qe3Var.D = (byte) 30;
        this.j1.setItemAnimator(qe3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        o2b o2bVar = new o2b(this, context, k0cVar, new jha(this, (byte) 16), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
        this.f2 = o2bVar;
        o2bVar.d(new q5b(1, 1));
        o2bVar.setPreviewingAttributes(arrayList);
        o2bVar.removeView(o2bVar.R);
        frameLayout.addView(o2bVar, n6f.c(-1.0f, -1));
        int i4 = this.s0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(p0c.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231248);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i5 = 5;
        imageView.setOnClickListener(new wsa(this, (byte) 5));
        bdf.a(imageView);
        frameLayout.addView(imageView, n6f.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(p0c.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new b09(this, arrayList, (byte) 18));
        bdf.a(imageView2);
        frameLayout.addView(imageView2, n6f.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = vu8.m(frameLayout, textView, n6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = m;
        xu2.p(13.0f, 1, 2131749972, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, n6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new m91[3];
        this.a2 = new t2b(context, k0cVar, new gr9(this, (byte) 12));
        int i8 = 0;
        while (true) {
            m91[] m91VarArr = this.Q1;
            if (i8 < m91VarArr.length) {
                m91 m91Var = new m91(context);
                m91Var.setClipChildren(false);
                jo joVar = new jo(context, true, false, false);
                m91Var.c = joVar;
                joVar.setTypeface(bm.o());
                joVar.setTextSize(bm.M(13.0f));
                joVar.setTextColor(-1);
                joVar.setGravity(i6);
                m91Var.addView(joVar, n6f.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                m91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                m91Var.addView(textView2, n6f.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                jo joVar2 = new jo(context, false, false, false);
                m91Var.d = joVar2;
                joVar2.setTypeface(bm.o());
                joVar2.setTextColor(-1);
                joVar2.setGravity(i5);
                joVar2.getDrawable().U = true;
                joVar2.setTextSize(bm.M(11.0f));
                joVar2.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(4.0f), bm.M(1.0f));
                joVar2.setSizeableBackground(new b6b(bm.M(10.0f), 285212671));
                m91Var.addView(joVar2, n6f.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                m91VarArr[i8] = m91Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(wi6.M0(2131749343, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(wi6.M0(2131749362, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(wi6.M0(2131749345, null));
                }
                bdf.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 26));
                this.Q1[i8].setBackground(p0c.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                m91[] m91VarArr2 = this.Q1;
                m91 m91Var2 = m91VarArr2[i8];
                if (i8 != m91VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(m91Var2, n6f.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                i6 = 17;
                i7 = -1879048193;
                i5 = 5;
            } else {
                this.c2.addView(this.P1, n6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, n6f.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fp2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = n6f.e(-1, 0, 48);
                e.height = bm.m;
                this.b.addView(view, e);
                this.a2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                qm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(bm.M(4.0f));
                c3.s(bm.M(28.0f));
                c3.q(new jm0(p0c.X5, k0cVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, n6f.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new q2b((TL_stars.starGiftAttributeBackdrop) c6c.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) c6c.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) c6c.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                Y0(false);
                bi9 bi9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(bi9Var);
                this.n2 = new fvc(bi9Var, viewGroup, new fj5(bi9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new m2b(this);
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
    public final ai9 C0(bi9 bi9Var) {
        p2b p2bVar = new p2b(this, this.j1, getContext(), this.O1, new ys8(this, (byte) 25), this.H0);
        this.b2 = p2bVar;
        p2bVar.r = false;
        return p2bVar;
    }

    @Override
    public final bi9 D0(Context context) {
        return new r6a(this, context, this.H0, (byte) 5);
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final boolean R(float f, float f2) {
        FrameLayout frameLayout = this.c2;
        if (frameLayout.getVisibility() == 0 && frameLayout.getY() > f2) {
            return true;
        }
        return false;
    }

    public final int U0() {
        return fp2.f(0.1f, p0c.u0(p0c.c5, this.H0), p0c.u0(p0c.b5, this.H0));
    }

    public final boolean W0(q2b q2bVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            q2b q2bVar2 = this.k2;
            if (q2bVar2 != null) {
                if (i == 1) {
                    if (q2bVar.a != q2bVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (q2bVar.b != q2bVar2.b) {
                        return false;
                    }
                } else if (i != 0 || q2bVar.c != q2bVar2.c) {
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
        if (this.q2 == i) {
            return;
        }
        this.q2 = i;
        if (i == 2) {
            i2 = 2131231120;
        } else {
            i2 = 2131231119;
        }
        this.e2.setImageResource(i2);
        if (i == 2) {
            i3 = 2131749971;
        } else {
            i3 = 2131749972;
        }
        this.g2.setText(wi6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        o2b o2bVar = this.f2;
        if (o2bVar.getUpgradeImageViewAttribute() != null && o2bVar.getUpgradeBackdropAttribute() != null && o2bVar.getUpgradePatternAttribute() != null) {
            m91[] m91VarArr = this.Q1;
            ((jo) m91VarArr[0].c).c(o2bVar.getUpgradeImageViewAttribute().name, z, true);
            ((jo) m91VarArr[0].d).setText(o6b.y1(o2bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((jo) m91VarArr[1].c).c(o2bVar.getUpgradeBackdropAttribute().name, z, true);
            ((jo) m91VarArr[1].d).c(fc.K0(o2bVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((jo) m91VarArr[2].c).c(o2bVar.getUpgradePatternAttribute().name, z, true);
            ((jo) m91VarArr[2].d).c(fc.K0(o2bVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Z0() {
        s2b s2bVar;
        q2b q2bVar;
        bi9 bi9Var = this.j1;
        int childCount = bi9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bi9Var.getChildAt(i);
            if ((childAt instanceof s2b) && (q2bVar = (s2bVar = (s2b) childAt).w) != null) {
                boolean W0 = W0(q2bVar);
                s2bVar.c.f(W0, true);
                s2bVar.r.a(W0, true);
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
        if (this.o2 != i) {
            this.o2 = i;
            this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(74.0f) + i);
            t2b t2bVar = this.a2;
            ((ViewGroup.MarginLayoutParams) t2bVar.getLayoutParams()).bottomMargin = bm.M(5.0f) + this.o2;
            t2bVar.requestLayout();
        }
    }

    @Override
    public final void i0() {
        this.V0.g();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int U0 = U0();
            if (U0 != this.p2) {
                this.p2 = U0;
                p0(U0);
                View view = this.h2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{fp2.p(U0, 160), U0 & 16777215});
                }
            }
            t2b t2bVar = this.a2;
            if (t2bVar != null) {
                int i = p0c.Fl;
                k0c k0cVar = t2bVar.r;
                int p1 = p0c.p1(0.09411765f, p0c.u0(i, k0cVar));
                p0c.p1(0.1254902f, p0c.u0(i, k0cVar));
                t2bVar.e.setColor(p1);
                t2bVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
