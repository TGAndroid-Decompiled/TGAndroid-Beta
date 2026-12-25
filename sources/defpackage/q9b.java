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
public final class q9b extends j11 {
    public final int R1;
    public final LinearLayout S1;
    public final db1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bh0 Y1;
    public final bh0 Z1;
    public final bh0 a2;
    public final bf4 b2;
    public final j9b c2;
    public final p9b d2;
    public l9b e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final k9b i2;
    public final TextView j2;
    public final View k2;
    public final ox3 l2;
    public final jo0 m2;
    public m9b n2;
    public final boolean o2;
    public boolean p2;
    public final e3d q2;
    public int r2;
    public int s2;
    public int t2;

    public q9b(Context context, z6c z6cVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, z6cVar);
        jo0 jo0Var;
        int i2;
        int M;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = qcc.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        bh0 bh0Var = new bh0(c);
        this.Y1 = bh0Var;
        bh0Var.b = false;
        ArrayList c2 = qcc.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        bh0 bh0Var2 = new bh0(c2);
        this.Z1 = bh0Var2;
        bh0Var2.b = false;
        this.W1 = qcc.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new x48((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new x48((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new x48((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new x48((byte) 5)));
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
        fb5 d = this.Y0.d(new i9b(this));
        if (Build.VERSION.SDK_INT >= 31 && xwa.f()) {
            ox3 ox3Var = new ox3(false);
            this.l2 = ox3Var;
            this.Y0.a(ox3Var);
            jb5 jb5Var = new jb5(d);
            jb5Var.f = d;
            jb5Var.d = ox3Var;
            jb5Var.e = -2;
            jo0Var = new jo0(jb5Var, jb5Var, jb5Var);
            this.m2 = jo0Var;
            jo0Var.k = true;
            if (ml6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            jo0Var.d = M;
            jo0Var.e = M;
        } else {
            this.l2 = null;
            jo0 jo0Var2 = new jo0(d, d, d);
            this.m2 = jo0Var2;
            jo0Var = jo0Var2;
        }
        jo0Var.j = this.Y0;
        bf4 bf4Var = new bf4(3, false);
        this.b2 = bf4Var;
        bf4Var.O = new vt0(this, (byte) 18);
        this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(bf4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new wj7(this, (byte) 29));
        this.Y0.b(this.m1);
        ?? rh3Var = new rh3();
        this.c2 = rh3Var;
        rh3Var.C = false;
        rh3Var.m = false;
        rh3Var.n(280L);
        rh3Var.o(k93.h);
        rh3Var.D = (byte) 30;
        this.m1.setItemAnimator(rh3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        k9b k9bVar = new k9b(this, context, z6cVar, new kia(this, (byte) 29), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1));
        this.i2 = k9bVar;
        k9bVar.d(new pcb(1, 1));
        k9bVar.setPreviewingAttributes(arrayList);
        k9bVar.removeView(k9bVar.U);
        int i4 = -1;
        frameLayout.addView(k9bVar, eff.c(-1.0f, -1));
        int i5 = this.v0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(d7c.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new usa(this, (byte) 7));
        slf.a(imageView);
        frameLayout.addView(imageView, eff.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(d7c.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new t59(this, arrayList, (byte) 18));
        slf.a(imageView2);
        frameLayout.addView(imageView2, eff.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = k09.m(frameLayout, textView, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        yw2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new db1[3];
        this.d2 = new p9b(context, z6cVar, new yw9(this, (byte) 11));
        int i8 = 0;
        while (true) {
            db1[] db1VarArr = this.T1;
            float f2 = f;
            if (i8 < db1VarArr.length) {
                db1 db1Var = new db1(context);
                db1Var.setClipChildren(false);
                kp kpVar = new kp(context, true, false, false);
                db1Var.c = kpVar;
                kpVar.setTypeface(cn.o());
                kpVar.setTextSize(cn.M(f2));
                kpVar.setTextColor(i4);
                kpVar.setGravity(i6);
                db1Var.addView(kpVar, eff.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                db1Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                db1Var.addView(textView2, eff.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                kp kpVar2 = new kp(context, false, false, false);
                db1Var.d = kpVar2;
                kpVar2.setTypeface(cn.o());
                kpVar2.setTextColor(i4);
                kpVar2.setGravity(5);
                kpVar2.getDrawable().U = true;
                kpVar2.setTextSize(cn.M(11.0f));
                kpVar2.setPadding(cn.M(4.0f), cn.M(1.0f), cn.M(4.0f), cn.M(1.0f));
                kpVar2.setSizeableBackground(new adb(cn.M(10.0f), 285212671));
                db1Var.addView(kpVar2, eff.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                db1VarArr[i8] = db1Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.T1[i8].b).setText(uo6.M0(2131749313, null));
                        }
                    } else {
                        ((TextView) this.T1[i8].b).setText(uo6.M0(2131749332, null));
                    }
                } else {
                    ((TextView) this.T1[i8].b).setText(uo6.M0(2131749315, null));
                }
                slf.a(this.T1[i8]);
                this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
                this.T1[i8].setBackground(d7c.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                db1[] db1VarArr2 = this.T1;
                db1 db1Var2 = db1VarArr2[i8];
                if (i8 != db1VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(db1Var2, eff.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.f2.addView(this.S1, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, eff.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mr2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = eff.e(-1, 0, 48);
                e.height = cn.m;
                this.b.addView(view, e);
                this.d2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                ho0 c3 = this.m2.c(this.d2, null, false);
                c3.r(cn.M(4.0f));
                c3.s(cn.M(28.0f));
                c3.q(new ao0(d7c.X5, z6cVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, eff.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new m9b((TL_stars.starGiftAttributeBackdrop) qcc.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) qcc.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) qcc.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                Y0(false);
                un9 un9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(un9Var);
                this.q2 = new e3d(un9Var, viewGroup, new qo5(un9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new i9b(this);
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
    public final tn9 C0(un9 un9Var) {
        l9b l9bVar = new l9b(this, this.m1, getContext(), this.R1, new my8(this, (byte) 25), this.K0);
        this.e2 = l9bVar;
        l9bVar.r = false;
        return l9bVar;
    }

    @Override
    public final un9 D0(Context context) {
        return new bda(this, context, this.K0, (byte) 5);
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
        return mr2.f(0.1f, d7c.u0(d7c.c5, this.K0), d7c.u0(d7c.b5, this.K0));
    }

    public final boolean W0(m9b m9bVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            m9b m9bVar2 = this.n2;
            if (m9bVar2 != null) {
                if (i == 1) {
                    if (m9bVar.a != m9bVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (m9bVar.b != m9bVar2.b) {
                        return false;
                    }
                } else if (i != 0 || m9bVar.c != m9bVar2.c) {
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
        this.j2.setText(uo6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        k9b k9bVar = this.i2;
        if (k9bVar.getUpgradeImageViewAttribute() != null && k9bVar.getUpgradeBackdropAttribute() != null && k9bVar.getUpgradePatternAttribute() != null) {
            db1[] db1VarArr = this.T1;
            ((kp) db1VarArr[0].c).c(k9bVar.getUpgradeImageViewAttribute().name, z, true);
            ((kp) db1VarArr[0].d).setText(ndb.y1(k9bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((kp) db1VarArr[1].c).c(k9bVar.getUpgradeBackdropAttribute().name, z, true);
            ((kp) db1VarArr[1].d).c(fc.R0(k9bVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((kp) db1VarArr[2].c).c(k9bVar.getUpgradePatternAttribute().name, z, true);
            ((kp) db1VarArr[2].d).c(fc.R0(k9bVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Z0() {
        o9b o9bVar;
        m9b m9bVar;
        un9 un9Var = this.m1;
        int childCount = un9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = un9Var.getChildAt(i);
            if ((childAt instanceof o9b) && (m9bVar = (o9bVar = (o9b) childAt).w) != null) {
                boolean W0 = W0(m9bVar);
                o9bVar.c.f(W0, true);
                o9bVar.r.a(W0, true);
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
            p9b p9bVar = this.d2;
            ((ViewGroup.MarginLayoutParams) p9bVar.getLayoutParams()).bottomMargin = cn.M(5.0f) + this.r2;
            p9bVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{mr2.p(U0, 160), U0 & 16777215});
                }
            }
            p9b p9bVar = this.d2;
            if (p9bVar != null) {
                int i = d7c.Fl;
                z6c z6cVar = p9bVar.r;
                int q1 = d7c.q1(0.09411765f, d7c.u0(i, z6cVar));
                d7c.q1(0.1254902f, d7c.u0(i, z6cVar));
                p9bVar.e.setColor(q1);
                p9bVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
