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
public final class qza extends wz0 {
    public final int O1;
    public final LinearLayout P1;
    public final m91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final of0 V1;
    public final of0 W1;
    public final of0 X1;
    public final z94 Y1;
    public final jza Z1;
    public final pza a2;
    public lza b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final kza f2;
    public final TextView g2;
    public final View h2;
    public final et3 i2;
    public final sm0 j2;
    public mza k2;
    public final boolean l2;
    public boolean m2;
    public final dqc n2;
    public int o2;
    public int p2;
    public int q2;

    public qza(Context context, iwb iwbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, iwbVar);
        sm0 sm0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = p1c.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        of0 of0Var = new of0(c);
        this.V1 = of0Var;
        of0Var.b = false;
        ArrayList c2 = p1c.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        of0 of0Var2 = new of0(c2);
        this.W1 = of0Var2;
        of0Var2.b = false;
        this.T1 = p1c.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new gx7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new gx7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new gx7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new gx7((byte) 5)));
        of0 of0Var3 = new of0(this.T1);
        this.X1 = of0Var3;
        of0Var3.b = false;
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
        s45 d = this.V0.d(new iza(this));
        if (Build.VERSION.SDK_INT >= 31 && bna.f()) {
            et3 et3Var = new et3(false);
            this.i2 = et3Var;
            this.V0.a(et3Var);
            v45 v45Var = new v45(d);
            v45Var.f = d;
            v45Var.d = et3Var;
            v45Var.e = -2;
            sm0Var = new sm0(v45Var, v45Var, v45Var);
            this.j2 = sm0Var;
            sm0Var.k = true;
            if (be6.e(262144)) {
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
        z94 z94Var = new z94(3, false);
        this.Y1 = z94Var;
        z94Var.O = new ls1(this, (byte) 17);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(z94Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new no7(this, (byte) 28));
        this.V0.b(this.j1);
        ?? je3Var = new je3();
        this.Z1 = je3Var;
        je3Var.C = false;
        je3Var.m = false;
        je3Var.n(280L);
        je3Var.o(t63.h);
        je3Var.D = (byte) 30;
        this.j1.setItemAnimator(je3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        kza kzaVar = new kza(this, context, iwbVar, new jea(this, (byte) 17), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1), new g20((byte) 1));
        this.f2 = kzaVar;
        kzaVar.d(new j2b(1, 1));
        kzaVar.setPreviewingAttributes(arrayList);
        kzaVar.removeView(kzaVar.R);
        int i4 = -1;
        frameLayout.addView(kzaVar, k1f.c(-1.0f, -1));
        int i5 = this.s0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(nwb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new lra(this, (byte) 2));
        w7f.a(imageView);
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(nwb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new px8(this, arrayList, (byte) 19));
        w7f.a(imageView2);
        frameLayout.addView(imageView2, k1f.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        lu2.q(13.0f, 1, 2131750012, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new m91[3];
        this.a2 = new pza(context, iwbVar, new xx9(this, (byte) 7));
        int i8 = 0;
        while (true) {
            m91[] m91VarArr = this.Q1;
            if (i8 < m91VarArr.length) {
                m91 m91Var = new m91(context);
                m91Var.setClipChildren(false);
                io ioVar = new io(context, true, false, false);
                m91Var.c = ioVar;
                ioVar.setTypeface(bm.o());
                ioVar.setTextSize(bm.M(13.0f));
                ioVar.setTextColor(i4);
                ioVar.setGravity(i6);
                m91Var.addView(ioVar, k1f.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                m91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                m91Var.addView(textView2, k1f.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                io ioVar2 = new io(context, false, false, false);
                m91Var.d = ioVar2;
                ioVar2.setTypeface(bm.o());
                ioVar2.setTextColor(i4);
                ioVar2.setGravity(5);
                ioVar2.getDrawable().U = true;
                ioVar2.setTextSize(bm.M(11.0f));
                ioVar2.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(4.0f), bm.M(1.0f));
                ioVar2.setSizeableBackground(new u2b(bm.M(10.0f), 285212671));
                m91Var.addView(ioVar2, k1f.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                m91VarArr[i8] = m91Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(kh6.M0(2131749397, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(kh6.M0(2131749416, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(kh6.M0(2131749399, null));
                }
                w7f.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 26));
                this.Q1[i8].setBackground(nwb.Z(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                m91[] m91VarArr2 = this.Q1;
                m91 m91Var2 = m91VarArr2[i8];
                if (i8 != m91VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(m91Var2, k1f.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                i4 = -1;
                i7 = -1879048193;
                i6 = 17;
            } else {
                this.c2.addView(this.P1, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, k1f.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = k1f.e(-1, 0, 48);
                e.height = bm.m;
                this.b.addView(view, e);
                this.a2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                qm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(bm.M(4.0f));
                c3.s(bm.M(28.0f));
                c3.q(new jm0(nwb.d6, iwbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, k1f.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new mza((TL_stars.starGiftAttributeBackdrop) p1c.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) p1c.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) p1c.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                hf9 hf9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(hf9Var);
                this.n2 = new dqc(hf9Var, viewGroup, new uh5(hf9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new iza(this);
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
    public final gf9 B0(hf9 hf9Var) {
        lza lzaVar = new lza(this, this.j1, getContext(), this.O1, new mq8(this, (byte) 25), this.H0);
        this.b2 = lzaVar;
        lzaVar.r = false;
        return lzaVar;
    }

    @Override
    public final hf9 C0(Context context) {
        return new t3a(this, context, this.H0, (byte) 5);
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
        return vo2.f(0.1f, nwb.w0(nwb.i5, this.H0), nwb.w0(nwb.h5, this.H0));
    }

    public final boolean V0(mza mzaVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            mza mzaVar2 = this.k2;
            if (mzaVar2 != null) {
                if (i == 1) {
                    if (mzaVar.a != mzaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (mzaVar.b != mzaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || mzaVar.c != mzaVar2.c) {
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
            i3 = 2131750011;
        } else {
            i3 = 2131750012;
        }
        this.g2.setText(kh6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        kza kzaVar = this.f2;
        if (kzaVar.getUpgradeImageViewAttribute() != null && kzaVar.getUpgradeBackdropAttribute() != null && kzaVar.getUpgradePatternAttribute() != null) {
            m91[] m91VarArr = this.Q1;
            ((io) m91VarArr[0].c).c(kzaVar.getUpgradeImageViewAttribute().name, z, true);
            ((io) m91VarArr[0].d).setText(h3b.u1(kzaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((io) m91VarArr[1].c).c(kzaVar.getUpgradeBackdropAttribute().name, z, true);
            ((io) m91VarArr[1].d).c(fc.J0(kzaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((io) m91VarArr[2].c).c(kzaVar.getUpgradePatternAttribute().name, z, true);
            ((io) m91VarArr[2].d).c(fc.J0(kzaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        oza ozaVar;
        mza mzaVar;
        hf9 hf9Var = this.j1;
        int childCount = hf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hf9Var.getChildAt(i);
            if ((childAt instanceof oza) && (mzaVar = (ozaVar = (oza) childAt).w) != null) {
                boolean V0 = V0(mzaVar);
                ozaVar.c.g(V0, true);
                ozaVar.r.a(V0, true);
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
            pza pzaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) pzaVar.getLayoutParams()).bottomMargin = bm.M(5.0f) + this.o2;
            pzaVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{vo2.o(T0, 160), T0 & 16777215});
                }
            }
            pza pzaVar = this.a2;
            if (pzaVar != null) {
                int i = nwb.Ll;
                iwb iwbVar = pzaVar.r;
                int r1 = nwb.r1(0.09411765f, nwb.w0(i, iwbVar));
                nwb.r1(0.1254902f, nwb.w0(i, iwbVar));
                pzaVar.e.setColor(r1);
                pzaVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
