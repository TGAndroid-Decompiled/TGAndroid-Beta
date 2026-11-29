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
public final class jn8 extends my0 implements kp7 {
    public static final int I1 = 0;
    public int A1;
    public int B1;
    public float C1;
    public final go8 D1;
    public int E1;
    public int F1;
    public int G1;
    public x20 H1;
    public final e l1;
    public final an8 m1;
    public final ArrayList n1;
    public float o1;
    public float p1;
    public boolean q1;
    public final fn8 r1;
    public final su s1;
    public int t1;
    public final FrameLayout u1;
    public boolean v1;
    public final gjb w1;
    public final byte x1;
    public final boolean y1;
    public boolean z1;

    public jn8(e eVar, Context context, int i, boolean z, int i2, boolean z2, go8 go8Var, wqb wqbVar) {
        super(1, wqbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.n1 = arrayList;
        this.E1 = 255;
        this.l1 = eVar;
        this.D1 = go8Var;
        L(brb.h5);
        this.x1 = i2;
        this.y1 = z2;
        this.w1 = hjb.h(hm.v2(null, 2131624210));
        a46 a46Var = new a46((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.r0(i, arrayList);
        } else {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new fo8(40, 2131231220, nd6.M0(2131750770, null), nd6.M0(2131750769, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.n1.size()) {
                if (((fo8) this.n1.get(i3)).a == i2) {
                    break;
                }
                i3++;
            } else {
                i3 = 0;
                break;
            }
        }
        if (z2) {
            this.n1.clear();
            this.n1.add((fo8) this.n1.get(i3));
            i3 = 0;
        }
        fo8 fo8Var = (fo8) this.n1.get(i3);
        this.v0 = false;
        this.w0 = false;
        this.T0 = false;
        mn8 mn8Var = new mn8(brb.Rk, brb.Sk, brb.Tk, -1, null);
        mn8Var.o = 1.1f;
        mn8Var.p = 1.5f;
        mn8Var.q = -0.2f;
        mn8Var.m = true;
        su suVar = new su(this, getContext(), mn8Var, (byte) 22);
        this.s1 = suVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.u1 = frameLayout;
        frameLayout.setContentDescription(nd6.M0(2131751974, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232102);
        int L = hm.L(12.0f);
        int p = co2.p(-1, 40);
        int p2 = co2.p(-1, 100);
        imageView.setBackground(brb.i0(L, L, L, L, p, p2, p2));
        frameLayout.addView(imageView, dve.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final jn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jn8 jn8Var = this.b;
                switch (b) {
                    case 0:
                        jn8Var.dismiss();
                        return;
                    default:
                        jn8Var.dismiss();
                        return;
                }
            }
        });
        a46Var.addView(suVar, dve.t(-1, -2, 1, 0, 16, 0, 0));
        fn8 fn8Var = new fn8(this, getContext());
        this.r1 = fn8Var;
        fn8Var.setOverScrollMode(2);
        fn8Var.setOffscreenPageLimit(0);
        fn8Var.setAdapter(new ad5(this, (byte) 2));
        this.A1 = i3;
        fn8Var.setCurrentItem(i3);
        a46Var.addView(fn8Var, dve.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        a46Var.addView(frameLayout, dve.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        yx0 yx0Var = new yx0(getContext(), fn8Var, this.n1.size());
        fn8Var.b(new gn8((byte) 0, this, yx0Var));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(a46Var);
        linearLayout.setOrientation(1);
        int i4 = brb.V8;
        int i5 = brb.P9;
        yx0Var.n = i4;
        yx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(yx0Var, dve.t(this.n1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        an8 an8Var = new an8(wqbVar, getContext(), true);
        this.m1 = an8Var;
        an8Var.w.setOnClickListener(new m83(this, eVar, z2, fo8Var, (byte) 5));
        an8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final jn8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jn8 jn8Var = this.b;
                switch (b) {
                    case 0:
                        jn8Var.dismiss();
                        return;
                    default:
                        jn8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(an8Var, dve.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        asb.h(brb.h5, wqbVar, frameLayout2);
        linearLayout.addView(frameLayout2, dve.r(-1, 68, 80));
        if (i2 == 40) {
            an8Var.c(sxa.l2(nd6.M0(2131743511, null)), true, false);
        } else if (aec.h(i).p()) {
            an8Var.c(nd6.M0(2131747526, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.O = scrollView;
        iu6.d0(i).q1();
        F0();
        this.U0 = (byte) 83;
        hn8 hn8Var = new hn8(this, getContext(), scrollView, getContext().getDrawable(2131231241).mutate());
        this.b = hn8Var;
        int i6 = this.u0;
        hn8Var.setPadding(i6, this.t0 - 1, i6, 0);
    }

    @Override
    public final boolean D() {
        int i = 0;
        while (true) {
            fn8 fn8Var = this.r1;
            if (i >= fn8Var.getChildCount()) {
                return true;
            }
            in8 in8Var = (in8) fn8Var.getChildAt(i);
            if (in8Var.a == this.A1) {
                ViewGroup viewGroup = in8Var.f;
                if (viewGroup instanceof mh0) {
                    return !((mh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void E0() {
        fn8 fn8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            fn8Var = this.r1;
            if (i4 >= fn8Var.getChildCount()) {
                break;
            }
            in8 in8Var = (in8) fn8Var.getChildAt(i4);
            int i5 = in8Var.a;
            ViewGroup viewGroup = in8Var.f;
            if (i5 == this.A1 && (viewGroup instanceof mh0) && ((m2 = ((mh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (in8Var.a == this.B1 && (viewGroup instanceof mh0) && ((m = ((mh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.F1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.C1;
            i6 = Math.min(i6, (int) te4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.C1;
            i6 = Math.min(i6, (int) te4.A(1.0f, f3, this.F1, i3 * f3));
        }
        FrameLayout frameLayout = this.u1;
        frameLayout.setAlpha(1.0f - this.p1);
        if (this.o1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.q1;
        su suVar = this.s1;
        if (z2) {
            i = suVar.getMeasuredWidth();
        } else {
            i = -suVar.getMeasuredWidth();
        }
        suVar.setTranslationX(i * this.p1);
        if (i6 != this.G1) {
            this.G1 = i6;
            for (int i7 = 0; i7 < fn8Var.getChildCount(); i7++) {
                if (!((in8) fn8Var.getChildAt(i7)).h) {
                    fn8Var.getChildAt(i7).setTranslationY(this.G1);
                }
            }
            suVar.setTranslationY(this.G1);
            frameLayout.setTranslationY(this.G1);
            this.b.invalidate();
            int i8 = this.G1;
            if (this.x1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < hm.L(f)) {
                z = true;
            }
            hm.T3(this.H1, z, 1.0f, true, true);
        }
    }

    public final void F0() {
        boolean z = this.z1;
        an8 an8Var = this.m1;
        if (z) {
            an8Var.f.setText(nd6.M0(2131754938, null));
        } else if (this.y1) {
            byte b = this.x1;
            if (b == 4) {
                an8Var.f.setText(nd6.M0(2131743482, null));
                an8Var.setIcon(2131624310);
            } else if (b == 10) {
                an8Var.f.setText(nd6.M0(2131743483, null));
                an8Var.setIcon(2131624310);
            } else {
                an8Var.f.setText(nd6.M0(2131754938, null));
            }
        } else {
            an8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.D1));
        }
    }

    public final void G0() {
        this.z1 = true;
        an8 an8Var = this.m1;
        an8Var.r = false;
        an8Var.d(true);
        F0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.m5 && i != op7.j5) {
            if (i == op7.i5) {
                boolean p = aec.h(this.a).p();
                an8 an8Var = this.m1;
                if (p) {
                    an8Var.c(nd6.M0(2131747526, null), false, true);
                    return;
                }
                an8Var.r = false;
                an8Var.d(true);
                return;
            }
            return;
        }
        F0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        op7.e().n(this, op7.m5);
        op7.f(this.a).n(this, op7.j5);
        op7.f(this.a).n(this, op7.i5);
        op7.e().k(op7.k1, 16);
    }

    @Override
    public final boolean k0() {
        fn8 fn8Var = this.r1;
        if (fn8Var.getChildCount() > 0) {
            in8 in8Var = (in8) fn8Var.getChildAt(0);
            ViewGroup viewGroup = in8Var.f;
            if (viewGroup instanceof xm8) {
                xm8 xm8Var = (xm8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(in8Var.getMeasuredWidth(), 0.0f);
                xm8Var.setOffset(in8Var.getMeasuredWidth());
                this.v1 = true;
                ofFloat.addUpdateListener(new cf0(xm8Var, (byte) 11));
                ofFloat.addListener(new gg8((Object) this, (Object) xm8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(r53.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        op7.e().b(this, op7.m5);
        op7.f(this.a).b(this, op7.j5);
        op7.f(this.a).b(this, op7.i5);
        x20 x20Var = new x20((byte) 5, getContext(), this);
        this.H1 = x20Var;
        asb.h(brb.h5, this.J0, x20Var);
        asb.l(this.H1, 5, brb.G6, this.J0);
        asb.l(this.H1, 3, brb.z8, this.J0);
        x20 x20Var2 = this.H1;
        int i = brb.y8;
        asb.l(x20Var2, 1, i, this.J0);
        asb.b(this.H1, i, this.J0, true);
        this.H1.setCastShadows(true);
        this.H1.setExtraHeight(hm.L(2.0f));
        this.H1.setBackButtonImage(2131231244);
        this.H1.setActionBarMenuOnItemClick(new tn5(this, (byte) 27));
        this.b.addView(this.H1, dve.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.H1.getLayoutParams()).topMargin = (-this.t0) - hm.L(2.0f);
        hm.T3(this.H1, false, 1.0f, true, false);
        int i2 = this.A1;
        ArrayList arrayList = this.n1;
        if (((fo8) arrayList.get(i2)).a == 14) {
            this.H1.setTitle(nd6.M0(2131743428, null));
            this.H1.requestLayout();
        } else if (((fo8) arrayList.get(this.A1)).a == 28) {
            this.H1.setTitle(nd6.M0(2131743873, null));
            this.H1.requestLayout();
        } else {
            byte b = ((fo8) arrayList.get(this.A1)).a;
            x20 x20Var3 = this.H1;
            if (b == 40) {
                x20Var3.setTitle(nd6.M0(2131750770, null));
                this.H1.requestLayout();
                return;
            }
            x20Var3.setTitle(nd6.M0(2131751282, null));
            this.H1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        op7.e().k(op7.j1, 16);
    }

    public jn8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public jn8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public jn8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.go8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, go8):void");
    }

    public jn8(int i, wqb wqbVar, Context context) {
        this(null, context, aec.t0, false, i, true, null, wqbVar);
    }
}
