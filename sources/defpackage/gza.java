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
import org.telegram.ui.ActionBar.e;
public final class gza extends d01 {
    public final int R1;
    public final LinearLayout S1;
    public final u91[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final fg0 Y1;
    public final fg0 Z1;
    public final fg0 a2;
    public final hb4 b2;
    public final aza c2;
    public final fza d2;
    public xb e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final bza i2;
    public final TextView j2;
    public final View k2;
    public final iu3 l2;
    public final kn0 m2;
    public cza n2;
    public final boolean o2;
    public boolean p2;
    public final ief q2;
    public int r2;
    public int s2;
    public int t2;

    public gza(Context context, wie wieVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, wieVar);
        kn0 kn0Var;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = goe.c(rpc.class, arrayList);
        this.U1 = c;
        fg0 fg0Var = new fg0(c);
        this.Y1 = fg0Var;
        fg0Var.b = false;
        ArrayList c2 = goe.c(xpc.class, arrayList);
        this.V1 = c2;
        fg0 fg0Var2 = new fg0(c2);
        this.Z1 = fg0Var2;
        fg0Var2.b = false;
        this.W1 = goe.c(tpc.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.W1.size()) {
                tpc tpcVar = (tpc) this.W1.get(i2);
                if (tpcVar.rarity instanceof mpc) {
                    this.X1.add(tpcVar);
                    this.W1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.EL.sort(this.U1, Comparator$CC.comparingDouble(new by7((byte) 3)));
        List.EL.sort(this.V1, Comparator$CC.comparingDouble(new by7((byte) 4)));
        List.EL.sort(this.W1, Comparator$CC.comparingDouble(new by7((byte) 5)));
        List.EL.sort(this.X1, Comparator$CC.comparingDouble(new by7((byte) 5)));
        fg0 fg0Var3 = new fg0(this.W1);
        this.a2 = fg0Var3;
        fg0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = nm.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        p0(U0);
        D();
        z65 d = this.Y0.d(new yya(this));
        if (Build.VERSION.SDK_INT >= 31 && fna.f()) {
            iu3 iu3Var = new iu3(false);
            this.l2 = iu3Var;
            this.Y0.a(iu3Var);
            d75 d75Var = new d75(d);
            d75Var.f = d;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            kn0Var = new kn0(d75Var, d75Var, d75Var);
            this.m2 = kn0Var;
            kn0Var.k = true;
            int M = crh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var.d = M;
            kn0Var.e = M;
        } else {
            this.l2 = null;
            kn0 kn0Var2 = new kn0(d, d, d);
            this.m2 = kn0Var2;
            kn0Var = kn0Var2;
        }
        kn0Var.j = this.Y0;
        hb4 hb4Var = new hb4(3, false);
        this.b2 = hb4Var;
        hb4Var.O = new ts0(this, (byte) 19);
        this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(hb4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new hsa(this, (byte) 2));
        this.Y0.b(this.m1);
        ?? qe3Var = new qe3();
        this.c2 = qe3Var;
        qe3Var.C = false;
        qe3Var.m = false;
        qe3Var.n(280L);
        qe3Var.o(h63.h);
        qe3Var.D = (byte) 30;
        this.m1.setItemAnimator(qe3Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        bza bzaVar = new bza(this, context, wieVar, new zya(this, (byte) 0), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1));
        this.i2 = bzaVar;
        bzaVar.d(new e2b(1, 1));
        bzaVar.setPreviewingAttributes(arrayList);
        bzaVar.removeView(bzaVar.U);
        int i3 = -1;
        frameLayout.addView(bzaVar, nqh.c(-1.0f, -1));
        int i4 = this.v0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(aje.X(0, 285212671, 16, 16));
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new dja(this, (byte) 7));
        cxh.a(imageView);
        frameLayout.addView(imageView, nqh.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(aje.X(0, 285212671, 16, 16));
        imageView2.setImageResource(2131231120);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new zx8(this, arrayList, (byte) 18));
        cxh.a(imageView2);
        frameLayout.addView(imageView2, nqh.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        du2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i6 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new u91[3];
        this.d2 = new fza(context, wieVar, new mo9(this, (byte) 11));
        int i7 = 0;
        while (true) {
            u91[] u91VarArr = this.T1;
            float f2 = f;
            if (i7 < u91VarArr.length) {
                u91 u91Var = new u91(context);
                u91Var.setClipChildren(false);
                vo voVar = new vo(context, true, false, false);
                u91Var.c = voVar;
                voVar.setTypeface(nm.o());
                voVar.setTextSize(nm.M(f2));
                voVar.setTextColor(i3);
                voVar.setGravity(i5);
                u91Var.addView(voVar, nqh.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
                TextView textView2 = new TextView(context);
                u91Var.b = textView2;
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(i6);
                textView2.setGravity(i5);
                u91Var.addView(textView2, nqh.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
                vo voVar2 = new vo(context, false, false, false);
                u91Var.d = voVar2;
                voVar2.setTypeface(nm.o());
                voVar2.setTextColor(i3);
                voVar2.setGravity(5);
                voVar2.getDrawable().U = true;
                voVar2.setTextSize(nm.M(11.0f));
                voVar2.setPadding(nm.M(4.0f), nm.M(1.0f), nm.M(4.0f), nm.M(1.0f));
                voVar2.setSizeableBackground(new p2b(nm.M(10.0f), 285212671));
                u91Var.addView(voVar2, nqh.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
                u91VarArr[i7] = u91Var;
                if (i7 == 0) {
                    ((TextView) this.T1[i7].b).setText(ki6.M0(2131749315, null));
                } else if (i7 == 1) {
                    ((TextView) this.T1[i7].b).setText(ki6.M0(2131749332, null));
                } else if (i7 == 2) {
                    ((TextView) this.T1[i7].b).setText(ki6.M0(2131749313, null));
                }
                cxh.a(this.T1[i7]);
                this.T1[i7].setOnClickListener(new v0(this, i7, (byte) 26));
                this.T1[i7].setBackground(aje.X(0, 285212671, 10, 10));
                LinearLayout linearLayout2 = this.S1;
                u91[] u91VarArr2 = this.T1;
                linearLayout2.addView(u91VarArr2[i7], nqh.q(0, 42, 1.0f, 7, 0, 0, i7 != u91VarArr2.length - 1 ? 11 : 0, 0));
                i7++;
                f = f2;
                i3 = -1;
                i5 = 17;
                i6 = -1879048193;
            } else {
                this.f2.addView(this.S1, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, nqh.e(-1, 315, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ro2.p(U02, 160), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = nqh.e(-1, 0, 48);
                e.height = nm.m;
                this.b.addView(view, e);
                this.d2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                in0 c3 = this.m2.c(this.d2, null, false);
                c3.r(nm.M(4.0f));
                c3.s(nm.M(28.0f));
                c3.q(new bn0(aje.X5, wieVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, nqh.d(268, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new cza((rpc) goe.d(arrayList, rpc.class), (xpc) goe.d(arrayList, xpc.class), (tpc) goe.d(arrayList, tpc.class));
                this.e2.O(false);
                Y0(false);
                kf9 kf9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(kf9Var);
                this.q2 = new ief(kf9Var, viewGroup, new aj5(kf9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new yya(this);
                return;
            }
        }
    }

    public static double V0(fpc fpcVar) {
        lpc lpcVar = fpcVar.rarity;
        if (lpcVar instanceof mpc) {
            return ((mpc) lpcVar).permille;
        }
        if (lpcVar instanceof opc) {
            return 0.01d;
        }
        if (lpcVar instanceof npc) {
            return 0.02d;
        }
        if (lpcVar instanceof ppc) {
            return 0.03d;
        }
        if (lpcVar instanceof qpc) {
            return 0.04d;
        }
        return 0.0d;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        xb xbVar = new xb(this, this.m1, getContext(), this.R1, new xq8(this, (byte) 25), this.K0);
        this.e2 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override
    public final kf9 D0(Context context) {
        return new sc8(this, context, this.K0, (byte) 7);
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
        return ro2.f(0.1f, aje.u0(aje.c5, this.K0), aje.u0(aje.b5, this.K0));
    }

    public final boolean W0(cza czaVar) {
        if (this.t2 != 1) {
            int i = this.d2.s;
            cza czaVar2 = this.n2;
            if (czaVar2 != null) {
                if (i == 1) {
                    if (czaVar.a != czaVar2.a) {
                        return false;
                    }
                } else if (i == 2) {
                    if (czaVar.b != czaVar2.b) {
                        return false;
                    }
                } else if (i != 0 || czaVar.c != czaVar2.c) {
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
        this.j2.setText(ki6.M0(i3, null));
        Z0();
    }

    public final void Y0(boolean z) {
        bza bzaVar = this.i2;
        if (bzaVar.getUpgradeImageViewAttribute() != null && bzaVar.getUpgradeBackdropAttribute() != null && bzaVar.getUpgradePatternAttribute() != null) {
            u91[] u91VarArr = this.T1;
            ((vo) u91VarArr[0].c).c(bzaVar.getUpgradeImageViewAttribute().name, z, true);
            ((vo) u91VarArr[0].d).setText(c3b.y1(bzaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
            ((vo) u91VarArr[1].c).c(bzaVar.getUpgradeBackdropAttribute().name, z, true);
            ((vo) u91VarArr[1].d).c(dc.R0(pzh.a(bzaVar.getUpgradeBackdropAttribute())), z, true);
            ((vo) u91VarArr[2].c).c(bzaVar.getUpgradePatternAttribute().name, z, true);
            ((vo) u91VarArr[2].d).c(dc.R0(pzh.a(bzaVar.getUpgradePatternAttribute())), z, true);
        }
    }

    public final void Z0() {
        eza ezaVar;
        cza czaVar;
        kf9 kf9Var = this.m1;
        int childCount = kf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kf9Var.getChildAt(i);
            if ((childAt instanceof eza) && (czaVar = (ezaVar = (eza) childAt).w) != null) {
                boolean W0 = W0(czaVar);
                ezaVar.c.f(W0, true);
                ezaVar.r.a(W0, true);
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
            this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(74.0f) + i);
            fza fzaVar = this.d2;
            ((ViewGroup.MarginLayoutParams) fzaVar.getLayoutParams()).bottomMargin = nm.M(5.0f) + this.r2;
            fzaVar.requestLayout();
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
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{ro2.p(U0, 160), U0 & 16777215});
                }
            }
            fza fzaVar = this.d2;
            if (fzaVar != null) {
                int i = aje.Fl;
                wie wieVar = fzaVar.r;
                int q1 = aje.q1(0.09411765f, aje.u0(i, wieVar));
                aje.q1(0.1254902f, aje.u0(i, wieVar));
                fzaVar.e.setColor(q1);
                fzaVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
