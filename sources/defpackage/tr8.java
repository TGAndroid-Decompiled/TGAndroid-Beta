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
public final class tr8 extends qy0 implements ut7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public a30 D1;
    public final e h1;
    public final kr8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final pr8 n1;
    public final ku o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final xnb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final qs8 z1;

    public tr8(e eVar, Context context, int i, boolean z, int i2, boolean z2, qs8 qs8Var, nvb nvbVar) {
        super(1, nvbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = qs8Var;
        H(svb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = ynb.h(ul.x2(null, 2131624213));
        p66 p66Var = new p66((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.r0(i, arrayList);
        } else {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ps8(40, 2131231222, fg6.M0(2131750795, null), fg6.M0(2131750794, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((ps8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((ps8) this.j1.get(i3));
            i3 = 0;
        }
        ps8 ps8Var = (ps8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        wr8 wr8Var = new wr8(svb.Pk, svb.Qk, svb.Rk, -1, null);
        wr8Var.o = 1.1f;
        wr8Var.p = 1.5f;
        wr8Var.q = -0.2f;
        wr8Var.m = true;
        ku kuVar = new ku(this, getContext(), wr8Var, (byte) 22);
        this.o1 = kuVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(fg6.M0(2131751999, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = ul.M(12.0f);
        int o = qo2.o(-1, 40);
        int o2 = qo2.o(-1, 100);
        imageView.setBackground(svb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, n0f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final tr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tr8 tr8Var = this.b;
                switch (b) {
                    case 0:
                        tr8Var.dismiss();
                        return;
                    default:
                        tr8Var.dismiss();
                        return;
                }
            }
        });
        p66Var.addView(kuVar, n0f.t(-1, -2, 1, 0, 16, 0, 0));
        pr8 pr8Var = new pr8(this, getContext());
        this.n1 = pr8Var;
        pr8Var.setOverScrollMode(2);
        pr8Var.setOffscreenPageLimit(0);
        pr8Var.setAdapter(new pf5(this, (byte) 2));
        this.w1 = i3;
        pr8Var.setCurrentItem(i3);
        p66Var.addView(pr8Var, n0f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        p66Var.addView(frameLayout, n0f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        cy0 cy0Var = new cy0(getContext(), pr8Var, this.j1.size());
        pr8Var.b(new qr8(this, cy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(p66Var);
        linearLayout.setOrientation(1);
        int i4 = svb.V8;
        int i5 = svb.P9;
        cy0Var.n = i4;
        cy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(cy0Var, n0f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        kr8 kr8Var = new kr8(nvbVar, getContext(), true);
        this.i1 = kr8Var;
        kr8Var.w.setOnClickListener(new i93(this, eVar, z2, ps8Var, (byte) 6));
        kr8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final tr8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tr8 tr8Var = this.b;
                switch (b) {
                    case 0:
                        tr8Var.dismiss();
                        return;
                    default:
                        tr8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(kr8Var, n0f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        qwb.h(svb.h5, nvbVar, frameLayout2);
        linearLayout.addView(frameLayout2, n0f.r(-1, 68, 80));
        if (i2 == 40) {
            kr8Var.c(m2b.f2(fg6.M0(2131743485, null)), true, false);
        } else if (uic.h(i).p()) {
            kr8Var.c(fg6.M0(2131747506, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        yw6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        rr8 rr8Var = new rr8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = rr8Var;
        int i6 = this.s0;
        rr8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            pr8 pr8Var = this.n1;
            if (i >= pr8Var.getChildCount()) {
                return true;
            }
            sr8 sr8Var = (sr8) pr8Var.getChildAt(i);
            if (sr8Var.a == this.w1) {
                ViewGroup viewGroup = sr8Var.f;
                if (viewGroup instanceof oh0) {
                    return !((oh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        kr8 kr8Var = this.i1;
        kr8Var.r = false;
        kr8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.o5 && i != yt7.l5) {
            if (i == yt7.k5) {
                boolean p = uic.h(this.a).p();
                kr8 kr8Var = this.i1;
                if (p) {
                    kr8Var.c(fg6.M0(2131747506, null), false, true);
                    return;
                }
                kr8Var.r = false;
                kr8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt7.e().n(this, yt7.o5);
        yt7.f(this.a).n(this, yt7.l5);
        yt7.f(this.a).n(this, yt7.k5);
        yt7.e().k(yt7.m1, 16);
    }

    @Override
    public final boolean f0() {
        pr8 pr8Var = this.n1;
        if (pr8Var.getChildCount() > 0) {
            sr8 sr8Var = (sr8) pr8Var.getChildAt(0);
            ViewGroup viewGroup = sr8Var.f;
            if (viewGroup instanceof hr8) {
                hr8 hr8Var = (hr8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(sr8Var.getMeasuredWidth(), 0.0f);
                hr8Var.setOffset(sr8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new ff0(hr8Var, (byte) 11));
                ofFloat.addListener(new li8((Object) this, (Object) hr8Var, (byte) 2));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yt7.e().b(this, yt7.o5);
        yt7.f(this.a).b(this, yt7.l5);
        yt7.f(this.a).b(this, yt7.k5);
        a30 a30Var = new a30((byte) 4, getContext(), this);
        this.D1 = a30Var;
        qwb.h(svb.h5, this.H0, a30Var);
        qwb.l(this.D1, 5, svb.G6, this.H0);
        qwb.l(this.D1, 3, svb.z8, this.H0);
        a30 a30Var2 = this.D1;
        int i = svb.y8;
        qwb.l(a30Var2, 1, i, this.H0);
        qwb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(ul.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new mw5(this, (byte) 26));
        this.b.addView(this.D1, n0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - ul.M(2.0f);
        ul.V3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((ps8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(fg6.M0(2131743402, null));
            this.D1.requestLayout();
        } else if (((ps8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(fg6.M0(2131743847, null));
            this.D1.requestLayout();
        } else {
            byte b = ((ps8) arrayList.get(this.w1)).a;
            a30 a30Var3 = this.D1;
            if (b == 40) {
                a30Var3.setTitle(fg6.M0(2131750795, null));
                this.D1.requestLayout();
                return;
            }
            a30Var3.setTitle(fg6.M0(2131751307, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        yt7.e().k(yt7.l1, 16);
    }

    public final void y0() {
        pr8 pr8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            pr8Var = this.n1;
            if (i4 >= pr8Var.getChildCount()) {
                break;
            }
            sr8 sr8Var = (sr8) pr8Var.getChildAt(i4);
            int i5 = sr8Var.a;
            ViewGroup viewGroup = sr8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof oh0) && ((m2 = ((oh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (sr8Var.a == this.x1 && (viewGroup instanceof oh0) && ((m = ((oh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) xg4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) xg4.A(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        ku kuVar = this.o1;
        if (z2) {
            i = kuVar.getMeasuredWidth();
        } else {
            i = -kuVar.getMeasuredWidth();
        }
        kuVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < pr8Var.getChildCount(); i7++) {
                if (!((sr8) pr8Var.getChildAt(i7)).h) {
                    pr8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            kuVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < ul.M(f)) {
                z = true;
            }
            ul.V3(this.D1, z, 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        kr8 kr8Var = this.i1;
        if (z) {
            kr8Var.f.setText(fg6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                kr8Var.f.setText(fg6.M0(2131743456, null));
                kr8Var.setIcon(2131624313);
            } else if (b == 10) {
                kr8Var.f.setText(fg6.M0(2131743457, null));
                kr8Var.setIcon(2131624313);
            } else {
                kr8Var.f.setText(fg6.M0(2131754938, null));
            }
        } else {
            kr8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
        }
    }

    public tr8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public tr8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public tr8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.qs8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, qs8):void");
    }

    public tr8(int i, nvb nvbVar, Context context) {
        this(null, context, uic.t0, false, i, true, null, nvbVar);
    }
}
