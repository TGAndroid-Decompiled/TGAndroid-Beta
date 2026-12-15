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
public final class u0b extends wz0 {
    public final int O1;
    public final LinearLayout P1;
    public final p91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final pf0 V1;
    public final pf0 W1;
    public final pf0 X1;
    public final ma4 Y1;
    public final n0b Z1;
    public final t0b a2;
    public p0b b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final o0b f2;
    public final TextView g2;
    public final View h2;
    public final qt3 i2;
    public final tm0 j2;
    public q0b k2;
    public final boolean l2;
    public boolean m2;
    public final mrc n2;
    public int o2;
    public int p2;
    public int q2;

    public u0b(Context context, rxb rxbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, rxbVar);
        tm0 tm0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = b3c.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        pf0 pf0Var = new pf0(c);
        this.V1 = pf0Var;
        pf0Var.b = false;
        ArrayList c2 = b3c.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        pf0 pf0Var2 = new pf0(c2);
        this.W1 = pf0Var2;
        pf0Var2.b = false;
        this.T1 = b3c.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new qx7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new qx7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new qx7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new qx7((byte) 5)));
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
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        G();
        g55 d = this.V0.d(new m0b(this));
        if (Build.VERSION.SDK_INT >= 31 && doa.f()) {
            qt3 qt3Var = new qt3(false);
            this.i2 = qt3Var;
            this.V0.a(qt3Var);
            k55 k55Var = new k55(d);
            k55Var.f = d;
            k55Var.d = qt3Var;
            k55Var.e = -2;
            tm0Var = new tm0(k55Var, k55Var, k55Var);
            this.j2 = tm0Var;
            tm0Var.k = true;
            if (we6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            tm0Var.d = M;
            tm0Var.e = M;
        } else {
            this.i2 = null;
            tm0 tm0Var2 = new tm0(d, d, d);
            this.j2 = tm0Var2;
            tm0Var = tm0Var2;
        }
        tm0Var.j = this.V0;
        ma4 ma4Var = new ma4(3, false);
        this.Y1 = ma4Var;
        ma4Var.O = new is1(this, (byte) 17);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(ma4Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.k(new wo7(this, (byte) 28));
        this.V0.b(this.j1);
        ?? ve3Var = new ve3();
        this.Z1 = ve3Var;
        ve3Var.C = false;
        ve3Var.m = false;
        ve3Var.n(280L);
        ve3Var.o(f73.h);
        ve3Var.D = (byte) 30;
        this.j1.setItemAnimator(ve3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        o0b o0bVar = new o0b(this, context, rxbVar, new wea(this, (byte) 18), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
        this.f2 = o0bVar;
        o0bVar.d(new q3b(1, 1));
        o0bVar.setPreviewingAttributes(arrayList);
        o0bVar.removeView(o0bVar.R);
        int i4 = -1;
        frameLayout.addView(o0bVar, x2f.c(-1.0f, -1));
        int i5 = this.s0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(vxb.W(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new jra(this, (byte) 3));
        h9f.a(imageView);
        frameLayout.addView(imageView, x2f.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(vxb.W(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new gy8(this, arrayList, (byte) 18));
        h9f.a(imageView2);
        frameLayout.addView(imageView2, x2f.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = zs8.l(frameLayout, textView, x2f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        zu2.p(13.0f, 1, 2131750009, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, x2f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new p91[3];
        this.a2 = new t0b(context, rxbVar, new kq9(this, (byte) 8));
        int i8 = 0;
        while (true) {
            p91[] p91VarArr = this.Q1;
            if (i8 < p91VarArr.length) {
                p91 p91Var = new p91(context);
                p91Var.setClipChildren(false);
                jo joVar = new jo(context, true, false, false);
                p91Var.c = joVar;
                joVar.setTypeface(bm.o());
                joVar.setTextSize(bm.M(13.0f));
                joVar.setTextColor(i4);
                joVar.setGravity(i6);
                p91Var.addView(joVar, x2f.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                p91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                p91Var.addView(textView2, x2f.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                jo joVar2 = new jo(context, false, false, false);
                p91Var.d = joVar2;
                joVar2.setTypeface(bm.o());
                joVar2.setTextColor(i4);
                joVar2.setGravity(5);
                joVar2.getDrawable().U = true;
                joVar2.setTextSize(bm.M(11.0f));
                joVar2.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(4.0f), bm.M(1.0f));
                joVar2.setSizeableBackground(new b4b(bm.M(10.0f), 285212671));
                p91Var.addView(joVar2, x2f.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                p91VarArr[i8] = p91Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(fi6.M0(2131749380, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(fi6.M0(2131749399, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(fi6.M0(2131749382, null));
                }
                h9f.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 26));
                this.Q1[i8].setBackground(vxb.W(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                p91[] p91VarArr2 = this.Q1;
                p91 p91Var2 = p91VarArr2[i8];
                if (i8 != p91VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(p91Var2, x2f.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.c2.addView(this.P1, x2f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, x2f.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{hp2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = x2f.e(-1, 0, 48);
                e.height = bm.m;
                this.b.addView(view, e);
                this.a2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                rm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(bm.M(4.0f));
                c3.s(bm.M(28.0f));
                c3.q(new km0(vxb.X5, rxbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, x2f.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new q0b((TL_stars.starGiftAttributeBackdrop) b3c.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) b3c.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) b3c.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                ag9 ag9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ag9Var);
                this.n2 = new mrc(ag9Var, viewGroup, new pi5(ag9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new m0b(this);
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
    public final zf9 B0(ag9 ag9Var) {
        p0b p0bVar = new p0b(this, this.j1, getContext(), this.O1, new cr8(this, (byte) 25), this.H0);
        this.b2 = p0bVar;
        p0bVar.r = false;
        return p0bVar;
    }

    @Override
    public final ag9 C0(Context context) {
        return new tc9(this, context, this.H0, (byte) 6);
    }

    @Override
    public final CharSequence E0() {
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

    public final int T0() {
        return hp2.f(0.1f, vxb.u0(vxb.c5, this.H0), vxb.u0(vxb.b5, this.H0));
    }

    public final boolean V0(q0b q0bVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            q0b q0bVar2 = this.k2;
            if (q0bVar2 != null) {
                if (i == 1) {
                    if (q0bVar.a != q0bVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (q0bVar.b != q0bVar2.b) {
                        return false;
                    }
                } else if (i != 0 || q0bVar.c != q0bVar2.c) {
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
            i3 = 2131750008;
        } else {
            i3 = 2131750009;
        }
        this.g2.setText(fi6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        o0b o0bVar = this.f2;
        if (o0bVar.getUpgradeImageViewAttribute() != null && o0bVar.getUpgradeBackdropAttribute() != null && o0bVar.getUpgradePatternAttribute() != null) {
            p91[] p91VarArr = this.Q1;
            ((jo) p91VarArr[0].c).c(o0bVar.getUpgradeImageViewAttribute().name, z, true);
            ((jo) p91VarArr[0].d).setText(p4b.v1(o0bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((jo) p91VarArr[1].c).c(o0bVar.getUpgradeBackdropAttribute().name, z, true);
            ((jo) p91VarArr[1].d).c(fc.K0(o0bVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((jo) p91VarArr[2].c).c(o0bVar.getUpgradePatternAttribute().name, z, true);
            ((jo) p91VarArr[2].d).c(fc.K0(o0bVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        s0b s0bVar;
        q0b q0bVar;
        ag9 ag9Var = this.j1;
        int childCount = ag9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ag9Var.getChildAt(i);
            if ((childAt instanceof s0b) && (q0bVar = (s0bVar = (s0b) childAt).w) != null) {
                boolean V0 = V0(q0bVar);
                s0bVar.c.g(V0, true);
                s0bVar.r.a(V0, true);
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
            t0b t0bVar = this.a2;
            ((ViewGroup.MarginLayoutParams) t0bVar.getLayoutParams()).bottomMargin = bm.M(5.0f) + this.o2;
            t0bVar.requestLayout();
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
            int T0 = T0();
            if (T0 != this.p2) {
                this.p2 = T0;
                o0(T0);
                View view = this.h2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{hp2.o(T0, 160), T0 & 16777215});
                }
            }
            t0b t0bVar = this.a2;
            if (t0bVar != null) {
                int i = vxb.Fl;
                rxb rxbVar = t0bVar.r;
                int p1 = vxb.p1(0.09411765f, vxb.u0(i, rxbVar));
                vxb.p1(0.1254902f, vxb.u0(i, rxbVar));
                t0bVar.e.setColor(p1);
                t0bVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
