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
public final class ewa extends zy0 {
    public final int O1;
    public final LinearLayout P1;
    public final o81[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final qe0 V1;
    public final qe0 W1;
    public final qe0 X1;
    public final x84 Y1;
    public final xva Z1;
    public final dwa a2;
    public zva b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final yva f2;
    public final TextView g2;
    public final View h2;
    public final bs3 i2;
    public final wl0 j2;
    public awa k2;
    public final boolean l2;
    public boolean m2;
    public final omc n2;
    public int o2;
    public int p2;
    public int q2;

    public ewa(Context context, ysb ysbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, ysbVar);
        wl0 wl0Var;
        int i2;
        int M;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = eyb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        qe0 qe0Var = new qe0(c);
        this.V1 = qe0Var;
        qe0Var.b = false;
        ArrayList c2 = eyb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        qe0 qe0Var2 = new qe0(c2);
        this.W1 = qe0Var2;
        qe0Var2.b = false;
        this.T1 = eyb.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.EL.sort(this.R1, Comparator$CC.comparingDouble(new st7((byte) 3)));
        List.EL.sort(this.S1, Comparator$CC.comparingDouble(new st7((byte) 4)));
        List.EL.sort(this.T1, Comparator$CC.comparingDouble(new st7((byte) 5)));
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new st7((byte) 5)));
        qe0 qe0Var3 = new qe0(this.T1);
        this.X1 = qe0Var3;
        qe0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = gl.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        G();
        e25 d = this.V0.d(new wva(this));
        if (Build.VERSION.SDK_INT >= 31 && vja.f()) {
            bs3 bs3Var = new bs3(false);
            this.i2 = bs3Var;
            this.V0.a(bs3Var);
            h25 h25Var = new h25(d);
            h25Var.f = d;
            h25Var.d = bs3Var;
            h25Var.e = -2;
            wl0Var = new wl0(h25Var, h25Var, h25Var);
            this.j2 = wl0Var;
            wl0Var.k = true;
            if (mb6.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            wl0Var.d = M;
            wl0Var.e = M;
        } else {
            this.i2 = null;
            wl0 wl0Var2 = new wl0(d, d, d);
            this.j2 = wl0Var2;
            wl0Var = wl0Var2;
        }
        wl0Var.j = this.V0;
        x84 x84Var = new x84(3, false);
        this.Y1 = x84Var;
        x84Var.O = new nr1(this, (byte) 17);
        this.j1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(x84Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new vt7(this, (byte) 26));
        this.V0.b(this.j1);
        ?? fd3Var = new fd3();
        this.Z1 = fd3Var;
        fd3Var.C = false;
        fd3Var.m = false;
        fd3Var.n(280L);
        fd3Var.o(q53.h);
        fd3Var.D = (byte) 30;
        this.j1.setItemAnimator(fd3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        yva yvaVar = new yva(this, context, ysbVar, new hoa(this, (byte) 5), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1));
        this.f2 = yvaVar;
        yvaVar.d(new yya(1, 1));
        yvaVar.setPreviewingAttributes(arrayList);
        yvaVar.removeView(yvaVar.Q);
        int i4 = -1;
        frameLayout.addView(yvaVar, uxe.c(-1.0f, -1));
        int i5 = this.s0;
        frameLayout.setPadding(i5, 0, i5, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(ctb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new gs8(this, (byte) 29));
        f4f.a(imageView);
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(ctb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231119);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new e29(this, arrayList, (byte) 16));
        f4f.a(imageView2);
        frameLayout.addView(imageView2, uxe.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i6 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = yo8.l(frameLayout, textView, uxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        float f = 13.0f;
        et2.q(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i7 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, uxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new o81[3];
        this.a2 = new dwa(context, ysbVar, new km9(this, (byte) 7));
        int i8 = 0;
        while (true) {
            o81[] o81VarArr = this.Q1;
            if (i8 < o81VarArr.length) {
                o81 o81Var = new o81(context);
                float f2 = f;
                o81Var.setClipChildren(false);
                hn hnVar = new hn(context, true, false, false);
                o81Var.c = hnVar;
                hnVar.setTypeface(gl.o());
                hnVar.setTextSize(gl.M(f2));
                hnVar.setTextColor(i4);
                hnVar.setGravity(i6);
                o81Var.addView(hnVar, uxe.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                o81Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i7);
                textView2.setGravity(i6);
                o81Var.addView(textView2, uxe.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                hn hnVar2 = new hn(context, false, false, false);
                o81Var.d = hnVar2;
                hnVar2.setTypeface(gl.o());
                hnVar2.setTextColor(i4);
                hnVar2.setGravity(5);
                hnVar2.getDrawable().U = true;
                hnVar2.setTextSize(gl.M(11.0f));
                hnVar2.setPadding(gl.M(4.0f), gl.M(1.0f), gl.M(4.0f), gl.M(1.0f));
                hnVar2.setSizeableBackground(new jza(gl.M(10.0f), 285212671));
                o81Var.addView(hnVar2, uxe.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                o81VarArr[i8] = o81Var;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            ((TextView) this.Q1[i8].b).setText(ve6.M0(2131749405, null));
                        }
                    } else {
                        ((TextView) this.Q1[i8].b).setText(ve6.M0(2131749424, null));
                    }
                } else {
                    ((TextView) this.Q1[i8].b).setText(ve6.M0(2131749407, null));
                }
                f4f.a(this.Q1[i8]);
                this.Q1[i8].setOnClickListener(new w0(this, i8, (byte) 24));
                this.Q1[i8].setBackground(ctb.Z(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.P1;
                o81[] o81VarArr2 = this.Q1;
                o81 o81Var2 = o81VarArr2[i8];
                if (i8 != o81VarArr2.length - 1) {
                    i2 = 11;
                } else {
                    i2 = 0;
                }
                linearLayout2.addView(o81Var2, uxe.q(0, 42, 1.0f, 7, 0, 0, i2, 0));
                i8++;
                f = f2;
                i4 = -1;
                i7 = -1879048193;
                i6 = 17;
            } else {
                this.c2.addView(this.P1, uxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, uxe.e(-1, 315, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yn2.o(T02, 160), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = uxe.e(-1, 0, 48);
                e.height = gl.m;
                this.b.addView(view, e);
                this.a2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                ul0 c3 = this.j2.c(this.a2, null, false);
                c3.r(gl.M(4.0f));
                c3.s(gl.M(28.0f));
                c3.q(new nl0(ctb.d6, ysbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, uxe.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new awa((TL_stars.starGiftAttributeBackdrop) eyb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) eyb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) eyb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                tb9 tb9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(tb9Var);
                this.n2 = new omc(tb9Var, viewGroup, new if5(tb9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new wva(this);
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
    public final sb9 B0(tb9 tb9Var) {
        zva zvaVar = new zva(this, this.j1, getContext(), this.O1, new bn8(this, (byte) 24), this.H0);
        this.b2 = zvaVar;
        zvaVar.r = false;
        return zvaVar;
    }

    @Override
    public final tb9 C0(Context context) {
        return new b1a(this, context, this.H0, (byte) 4);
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
        return yn2.f(0.1f, ctb.v0(ctb.i5, this.H0), ctb.v0(ctb.h5, this.H0));
    }

    public final boolean V0(awa awaVar) {
        if (this.q2 != 1) {
            int i = this.a2.s;
            awa awaVar2 = this.k2;
            if (awaVar2 != null) {
                if (i == 1) {
                    if (awaVar.a != awaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (awaVar.b != awaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || awaVar.c != awaVar2.c) {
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
            i3 = 2131750010;
        } else {
            i3 = 2131750011;
        }
        this.g2.setText(ve6.M0(i3, null));
        Y0();
    }

    public final void X0(boolean z) {
        yva yvaVar = this.f2;
        if (yvaVar.getUpgradeImageViewAttribute() != null && yvaVar.getUpgradeBackdropAttribute() != null && yvaVar.getUpgradePatternAttribute() != null) {
            o81[] o81VarArr = this.Q1;
            ((hn) o81VarArr[0].c).c(yvaVar.getUpgradeImageViewAttribute().name, z, true);
            ((hn) o81VarArr[0].d).setText(wza.u1(yvaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((hn) o81VarArr[1].c).c(yvaVar.getUpgradeBackdropAttribute().name, z, true);
            ((hn) o81VarArr[1].d).c(bc.I0(yvaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
            ((hn) o81VarArr[2].c).c(yvaVar.getUpgradePatternAttribute().name, z, true);
            ((hn) o81VarArr[2].d).c(bc.I0(yvaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
        }
    }

    public final void Y0() {
        cwa cwaVar;
        awa awaVar;
        tb9 tb9Var = this.j1;
        int childCount = tb9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tb9Var.getChildAt(i);
            if ((childAt instanceof cwa) && (awaVar = (cwaVar = (cwa) childAt).w) != null) {
                boolean V0 = V0(awaVar);
                cwaVar.c.f(V0, true);
                cwaVar.r.a(V0, true);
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
            this.j1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(74.0f) + i);
            dwa dwaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) dwaVar.getLayoutParams()).bottomMargin = gl.M(5.0f) + this.o2;
            dwaVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{yn2.o(T0, 160), T0 & 16777215});
                }
            }
            dwa dwaVar = this.a2;
            if (dwaVar != null) {
                int i = ctb.Nl;
                ysb ysbVar = dwaVar.r;
                int p1 = ctb.p1(0.09411765f, ctb.v0(i, ysbVar));
                ctb.p1(0.1254902f, ctb.v0(i, ysbVar));
                dwaVar.e.setColor(p1);
                dwaVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
