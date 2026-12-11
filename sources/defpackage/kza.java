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
public final class kza extends wz0 {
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
    public final y94 Y1;
    public final dza Z1;
    public final jza a2;
    public fza b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final eza f2;
    public final TextView g2;
    public final View h2;
    public final ct3 i2;
    public final tm0 j2;
    public gza k2;
    public final boolean l2;
    public boolean m2;
    public final tpc n2;
    public int o2;
    public int p2;
    public int q2;

    public kza(Context context, ewb ewbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, ewbVar);
        tm0 tm0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = j1c.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        of0 of0Var = new of0(c);
        this.V1 = of0Var;
        of0Var.b = false;
        ArrayList c2 = j1c.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        of0 of0Var2 = new of0(c2);
        this.W1 = of0Var2;
        of0Var2.b = false;
        this.T1 = j1c.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new tw7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new tw7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new tw7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new tw7((byte) 5)));
        of0 of0Var3 = new of0(this.T1);
        this.X1 = of0Var3;
        of0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = am.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        F();
        s45 d = this.V0.d(new cza(this));
        if (Build.VERSION.SDK_INT >= 31 && uma.f()) {
            ct3 ct3Var = new ct3(false);
            this.i2 = ct3Var;
            this.V0.a(ct3Var);
            v45 v45Var = new v45(d);
            v45Var.f = d;
            v45Var.d = ct3Var;
            v45Var.e = -2;
            tm0Var = new tm0(v45Var, v45Var, v45Var);
            this.j2 = tm0Var;
            tm0Var.k = true;
            if (ae6.e(262144)) {
                M = am.M(8.0f);
            } else {
                M = am.M(48.0f);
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
        y94 y94Var = new y94(3, false);
        this.Y1 = y94Var;
        y94Var.O = new js1(this, (byte) 17);
        this.j1.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(y94Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new ao7(this, (byte) 28));
        this.V0.b(this.j1);
        ?? he3Var = new he3();
        this.Z1 = he3Var;
        he3Var.C = false;
        he3Var.m = false;
        he3Var.n(280L);
        he3Var.o(r63.h);
        he3Var.D = (byte) 30;
        this.j1.setItemAnimator(he3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        eza ezaVar = new eza(this, context, ewbVar, new jia(this, (byte) 15), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
        this.f2 = ezaVar;
        ezaVar.d(new e2b(1, 1));
        ezaVar.setPreviewingAttributes(arrayList);
        ezaVar.removeView(ezaVar.R);
        int i4 = -1;
        frameLayout.addView(ezaVar, b1f.c(-1.0f, -1));
        int i5 = this.s0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(jwb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new opa(this, (byte) 4));
        n7f.a(imageView);
        frameLayout.addView(imageView, b1f.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(jwb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new gx8(this, arrayList, (byte) 18));
        n7f.a(imageView2);
        frameLayout.addView(imageView2, b1f.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = zr8.l(frameLayout, textView, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        float f = 13.0f;
        ku2.q(13.0f, 1, 2131750013, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new m91[3];
        this.a2 = new jza(context, ewbVar, new ox9(this, (byte) 7));
        int i8 = 0;
        while (true) {
            m91[] m91VarArr = this.Q1;
            if (i8 < m91VarArr.length) {
                m91 m91Var = new m91(context);
                float f2 = f;
                m91Var.setClipChildren(false);
                io ioVar = new io(context, true, false, false);
                m91Var.c = ioVar;
                ioVar.setTypeface(am.o());
                ioVar.setTextSize(am.M(f2));
                ioVar.setTextColor(i4);
                ioVar.setGravity(i6);
                m91Var.addView(ioVar, b1f.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                m91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                m91Var.addView(textView2, b1f.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                io ioVar2 = new io(context, false, false, false);
                m91Var.d = ioVar2;
                ioVar2.setTypeface(am.o());
                ioVar2.setTextColor(i4);
                ioVar2.setGravity(5);
                ioVar2.getDrawable().U = true;
                ioVar2.setTextSize(am.M(11.0f));
                ioVar2.setPadding(am.M(4.0f), am.M(1.0f), am.M(4.0f), am.M(1.0f));
                ioVar2.setSizeableBackground(new p2b(am.M(10.0f), 285212671));
                m91Var.addView(ioVar2, b1f.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                m91VarArr[i8] = m91Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(jh6.M0(2131749389, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(jh6.M0(2131749408, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(jh6.M0(2131749391, null));
                }
                n7f.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 26));
                this.Q1[i8].setBackground(jwb.Z(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                m91[] m91VarArr2 = this.Q1;
                m91 m91Var2 = m91VarArr2[i8];
                if (i8 != m91VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(m91Var2, b1f.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i6 = 17;
                i7 = -1879048193;
            } else {
                this.c2.addView(this.P1, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, b1f.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = b1f.e(-1, 0, 48);
                e.height = am.m;
                this.b.addView(view, e);
                this.a2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                rm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(am.M(4.0f));
                c3.s(am.M(28.0f));
                c3.q(new km0(jwb.d6, ewbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, b1f.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new gza((TL_stars.starGiftAttributeBackdrop) j1c.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) j1c.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) j1c.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                ye9 ye9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ye9Var);
                this.n2 = new tpc(ye9Var, viewGroup, new uh5(ye9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new cza(this);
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
    public final xe9 B0(ye9 ye9Var) {
        fza fzaVar = new fza(this, this.j1, getContext(), this.O1, new cq8(this, (byte) 25), this.H0);
        this.b2 = fzaVar;
        fzaVar.r = false;
        return fzaVar;
    }

    @Override
    public final ye9 C0(Context context) {
        return new k3a(this, context, this.H0, (byte) 5);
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
        return vo2.f(0.1f, jwb.w0(jwb.i5, this.H0), jwb.w0(jwb.h5, this.H0));
    }

    public final boolean V0(gza gzaVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            gza gzaVar2 = this.k2;
            if (gzaVar2 != null) {
                if (i == 1) {
                    if (gzaVar.a != gzaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (gzaVar.b != gzaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || gzaVar.c != gzaVar2.c) {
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
            i3 = 2131750012;
        } else {
            i3 = 2131750013;
        }
        this.g2.setText(jh6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        eza ezaVar = this.f2;
        if (ezaVar.getUpgradeImageViewAttribute() != null && ezaVar.getUpgradeBackdropAttribute() != null && ezaVar.getUpgradePatternAttribute() != null) {
            m91[] m91VarArr = this.Q1;
            ((io) m91VarArr[0].c).c(ezaVar.getUpgradeImageViewAttribute().name, z, true);
            ((io) m91VarArr[0].d).setText(d3b.v1(ezaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((io) m91VarArr[1].c).c(ezaVar.getUpgradeBackdropAttribute().name, z, true);
            ((io) m91VarArr[1].d).c(ec.K0(ezaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((io) m91VarArr[2].c).c(ezaVar.getUpgradePatternAttribute().name, z, true);
            ((io) m91VarArr[2].d).c(ec.K0(ezaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        iza izaVar;
        gza gzaVar;
        ye9 ye9Var = this.j1;
        int childCount = ye9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ye9Var.getChildAt(i);
            if ((childAt instanceof iza) && (gzaVar = (izaVar = (iza) childAt).w) != null) {
                boolean V0 = V0(gzaVar);
                izaVar.c.g(V0, true);
                izaVar.r.a(V0, true);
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
            this.j1.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(74.0f) + i);
            jza jzaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) jzaVar.getLayoutParams()).bottomMargin = am.M(5.0f) + this.o2;
            jzaVar.requestLayout();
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
            jza jzaVar = this.a2;
            if (jzaVar != null) {
                int i = jwb.Ll;
                ewb ewbVar = jzaVar.r;
                int r1 = jwb.r1(0.09411765f, jwb.w0(i, ewbVar));
                jwb.r1(0.1254902f, jwb.w0(i, ewbVar));
                jzaVar.e.setColor(r1);
                jzaVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
