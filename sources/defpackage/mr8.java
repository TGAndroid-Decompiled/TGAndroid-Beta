package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class mr8 extends ly0 implements nt7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public v20 D1;
    public final e h1;
    public final dr8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final ir8 n1;
    public final fu o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final pnb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final js8 z1;

    public mr8(e eVar, Context context, int i, boolean z, int i2, boolean z2, js8 js8Var, hvb hvbVar) {
        super(1, hvbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = js8Var;
        H(lvb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = qnb.h(pl.x2(null, 2131624212));
        k66 k66Var = new k66((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.r0(i, arrayList);
        } else {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new is8(40, 2131231222, ag6.M0(2131750794, null), ag6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((is8) this.j1.get(i3)).a == i2) {
                    break;
                }
                i3++;
            } else {
                i3 = 0;
                break;
            }
        }
        if (z2) {
            this.j1.clear();
            this.j1.add((is8) this.j1.get(i3));
            i3 = 0;
        }
        is8 is8Var = (is8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        pr8 pr8Var = new pr8(lvb.Rk, lvb.Sk, lvb.Tk, -1, null);
        pr8Var.o = 1.1f;
        pr8Var.p = 1.5f;
        pr8Var.q = -0.2f;
        pr8Var.m = true;
        fu fuVar = new fu(this, getContext(), pr8Var, (byte) 22);
        this.o1 = fuVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ag6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = pl.M(12.0f);
        int o = mo2.o(-1, 40);
        int o2 = mo2.o(-1, 100);
        imageView.setBackground(lvb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, j0f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final mr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mr8 mr8Var = this.b;
                switch (b) {
                    case 0:
                        mr8Var.dismiss();
                        return;
                    default:
                        mr8Var.dismiss();
                        return;
                }
            }
        });
        k66Var.addView(fuVar, j0f.t(-1, -2, 1, 0, 16, 0, 0));
        ir8 ir8Var = new ir8(this, getContext());
        this.n1 = ir8Var;
        ir8Var.setOverScrollMode(2);
        ir8Var.setOffscreenPageLimit(0);
        ir8Var.setAdapter(new jf5(this, (byte) 2));
        this.w1 = i3;
        ir8Var.setCurrentItem(i3);
        k66Var.addView(ir8Var, j0f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        k66Var.addView(frameLayout, j0f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        xx0 xx0Var = new xx0(getContext(), ir8Var, this.j1.size());
        ir8Var.b(new jr8(this, xx0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(k66Var);
        linearLayout.setOrientation(1);
        int i4 = lvb.V8;
        int i5 = lvb.P9;
        xx0Var.n = i4;
        xx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(xx0Var, j0f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        dr8 dr8Var = new dr8(hvbVar, getContext(), true);
        this.i1 = dr8Var;
        dr8Var.w.setOnClickListener(new d93(this, eVar, z2, is8Var, (byte) 6));
        dr8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final mr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mr8 mr8Var = this.b;
                switch (b) {
                    case 0:
                        mr8Var.dismiss();
                        return;
                    default:
                        mr8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(dr8Var, j0f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        jwb.h(lvb.h5, hvbVar, frameLayout2);
        linearLayout.addView(frameLayout2, j0f.r(-1, 68, 80));
        if (i2 == 40) {
            dr8Var.c(d2b.f2(ag6.M0(2131743484, null)), true, false);
        } else if (nic.h(i).p()) {
            dr8Var.c(ag6.M0(2131747505, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        sw6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        kr8 kr8Var = new kr8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = kr8Var;
        int i6 = this.s0;
        kr8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    public final void A0() {
        this.v1 = true;
        dr8 dr8Var = this.i1;
        dr8Var.r = false;
        dr8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.o5 && i != rt7.l5) {
            if (i == rt7.k5) {
                boolean p = nic.h(this.a).p();
                dr8 dr8Var = this.i1;
                if (p) {
                    dr8Var.c(ag6.M0(2131747505, null), false, true);
                    return;
                }
                dr8Var.r = false;
                dr8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rt7.e().n(this, rt7.o5);
        rt7.f(this.a).n(this, rt7.l5);
        rt7.f(this.a).n(this, rt7.k5);
        rt7.e().k(rt7.m1, 16);
    }

    @Override
    public final boolean f0() {
        ir8 ir8Var = this.n1;
        if (ir8Var.getChildCount() > 0) {
            lr8 lr8Var = (lr8) ir8Var.getChildAt(0);
            ViewGroup viewGroup = lr8Var.f;
            if (viewGroup instanceof ar8) {
                ar8 ar8Var = (ar8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lr8Var.getMeasuredWidth(), 0.0f);
                ar8Var.setOffset(lr8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new af0(ar8Var, (byte) 11));
                ofFloat.addListener(new ik8((Object) this, (Object) ar8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rt7.e().b(this, rt7.o5);
        rt7.f(this.a).b(this, rt7.l5);
        rt7.f(this.a).b(this, rt7.k5);
        v20 v20Var = new v20((byte) 4, getContext(), this);
        this.D1 = v20Var;
        jwb.h(lvb.h5, this.H0, v20Var);
        jwb.l(this.D1, 5, lvb.G6, this.H0);
        jwb.l(this.D1, 3, lvb.z8, this.H0);
        v20 v20Var2 = this.D1;
        int i = lvb.y8;
        jwb.l(v20Var2, 1, i, this.H0);
        jwb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(pl.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new hw5(this, (byte) 26));
        this.b.addView(this.D1, j0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - pl.M(2.0f);
        pl.V3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((is8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ag6.M0(2131743401, null));
            this.D1.requestLayout();
        } else if (((is8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ag6.M0(2131743846, null));
            this.D1.requestLayout();
        } else {
            byte b = ((is8) arrayList.get(this.w1)).a;
            v20 v20Var3 = this.D1;
            if (b == 40) {
                v20Var3.setTitle(ag6.M0(2131750794, null));
                this.D1.requestLayout();
                return;
            }
            v20Var3.setTitle(ag6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        rt7.e().k(rt7.l1, 16);
    }

    public final void y0() {
        ir8 ir8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            ir8Var = this.n1;
            if (i4 >= ir8Var.getChildCount()) {
                break;
            }
            lr8 lr8Var = (lr8) ir8Var.getChildAt(i4);
            int i5 = lr8Var.a;
            ViewGroup viewGroup = lr8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof kh0) && ((m2 = ((kh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (lr8Var.a == this.x1 && (viewGroup instanceof kh0) && ((m = ((kh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) tg4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) tg4.A(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        fu fuVar = this.o1;
        if (z2) {
            i = fuVar.getMeasuredWidth();
        } else {
            i = -fuVar.getMeasuredWidth();
        }
        fuVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < ir8Var.getChildCount(); i7++) {
                if (!((lr8) ir8Var.getChildAt(i7)).h) {
                    ir8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            fuVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < pl.M(f)) {
                z = true;
            }
            pl.V3(this.D1, z, 1.0f, true, true);
        }
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            ir8 ir8Var = this.n1;
            if (i >= ir8Var.getChildCount()) {
                return true;
            }
            lr8 lr8Var = (lr8) ir8Var.getChildAt(i);
            if (lr8Var.a == this.w1) {
                ViewGroup viewGroup = lr8Var.f;
                if (viewGroup instanceof kh0) {
                    return !((kh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        boolean z = this.v1;
        dr8 dr8Var = this.i1;
        if (z) {
            dr8Var.f.setText(ag6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                dr8Var.f.setText(ag6.M0(2131743455, null));
                dr8Var.setIcon(2131624312);
            } else if (b == 10) {
                dr8Var.f.setText(ag6.M0(2131743456, null));
                dr8Var.setIcon(2131624312);
            } else {
                dr8Var.f.setText(ag6.M0(2131754938, null));
            }
        } else {
            dr8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
        }
    }

    public mr8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public mr8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public mr8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.js8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, js8):void");
    }

    public mr8(int i, hvb hvbVar, Context context) {
        this(null, context, nic.t0, false, i, true, null, hvbVar);
    }
}
