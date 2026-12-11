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
public final class os8 extends vy0 implements nu7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final fs8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final ks8 n1;
    public final f6a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final pob s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final lt8 z1;

    public os8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lt8 lt8Var, ewb ewbVar) {
        super(1, ewbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = lt8Var;
        H(jwb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = qob.h(am.y2(null, 2131624213));
        u76 u76Var = new u76((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.s0(i, arrayList);
        } else {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new kt8(40, 2131231222, jh6.M0(2131750796, null), jh6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((kt8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((kt8) this.j1.get(i3));
            i3 = 0;
        }
        kt8 kt8Var = (kt8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        rs8 rs8Var = new rs8(jwb.Pk, jwb.Qk, jwb.Rk, -1, null);
        rs8Var.o = 1.1f;
        rs8Var.p = 1.5f;
        rs8Var.q = -0.2f;
        rs8Var.m = true;
        f6a f6aVar = new f6a(this, getContext(), rs8Var, (byte) 23);
        this.o1 = f6aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(jh6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232106);
        int M = am.M(12.0f);
        int o = vo2.o(-1, 40);
        int o2 = vo2.o(-1, 100);
        imageView.setBackground(jwb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, b1f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final os8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                os8 os8Var = this.b;
                switch (b) {
                    case 0:
                        os8Var.dismiss();
                        return;
                    default:
                        os8Var.dismiss();
                        return;
                }
            }
        });
        u76Var.addView(f6aVar, b1f.t(-1, -2, 1, 0, 16, 0, 0));
        ks8 ks8Var = new ks8(this, getContext());
        this.n1 = ks8Var;
        ks8Var.setOverScrollMode(2);
        ks8Var.setOffscreenPageLimit(0);
        ks8Var.setAdapter(new tg5(this, (byte) 2));
        this.w1 = i3;
        ks8Var.setCurrentItem(i3);
        u76Var.addView(ks8Var, b1f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        u76Var.addView(frameLayout, b1f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), ks8Var, this.j1.size());
        ks8Var.b(new ls8(this, hy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(u76Var);
        linearLayout.setOrientation(1);
        int i4 = jwb.V8;
        int i5 = jwb.P9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, b1f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        fs8 fs8Var = new fs8(ewbVar, getContext(), true);
        this.i1 = fs8Var;
        fs8Var.w.setOnClickListener(new l93(this, eVar, z2, kt8Var, (byte) 6));
        fs8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final os8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                os8 os8Var = this.b;
                switch (b) {
                    case 0:
                        os8Var.dismiss();
                        return;
                    default:
                        os8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(fs8Var, b1f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        hxb.h(jwb.h5, ewbVar, frameLayout2);
        linearLayout.addView(frameLayout2, b1f.r(-1, 68, 80));
        if (i2 == 40) {
            fs8Var.c(d3b.h2(jh6.M0(2131743462, null)), true, false);
        } else if (djc.h(i).p()) {
            fs8Var.c(jh6.M0(2131747489, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        rx6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        ms8 ms8Var = new ms8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = ms8Var;
        int i6 = this.s0;
        ms8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            ks8 ks8Var = this.n1;
            if (i >= ks8Var.getChildCount()) {
                return true;
            }
            ns8 ns8Var = (ns8) ks8Var.getChildAt(i);
            if (ns8Var.a == this.w1) {
                ViewGroup viewGroup = ns8Var.f;
                if (viewGroup instanceof vh0) {
                    return !((vh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        fs8 fs8Var = this.i1;
        fs8Var.r = false;
        fs8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.o5 && i != ru7.l5) {
            if (i == ru7.k5) {
                boolean p = djc.h(this.a).p();
                fs8 fs8Var = this.i1;
                if (p) {
                    fs8Var.c(jh6.M0(2131747489, null), false, true);
                    return;
                }
                fs8Var.r = false;
                fs8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ru7.e().n(this, ru7.o5);
        ru7.f(this.a).n(this, ru7.l5);
        ru7.f(this.a).n(this, ru7.k5);
        ru7.e().k(ru7.m1, 16);
    }

    @Override
    public final boolean f0() {
        ks8 ks8Var = this.n1;
        if (ks8Var.getChildCount() > 0) {
            ns8 ns8Var = (ns8) ks8Var.getChildAt(0);
            ViewGroup viewGroup = ns8Var.f;
            if (viewGroup instanceof cs8) {
                cs8 cs8Var = (cs8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ns8Var.getMeasuredWidth(), 0.0f);
                cs8Var.setOffset(ns8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new kf0(cs8Var, (byte) 11));
                ofFloat.addListener(new hj8((Object) this, (Object) cs8Var, (byte) 2));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(r63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ru7.e().b(this, ru7.o5);
        ru7.f(this.a).b(this, ru7.l5);
        ru7.f(this.a).b(this, ru7.k5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        hxb.h(jwb.h5, this.H0, e30Var);
        hxb.l(this.D1, 5, jwb.G6, this.H0);
        hxb.l(this.D1, 3, jwb.z8, this.H0);
        e30 e30Var2 = this.D1;
        int i = jwb.y8;
        hxb.l(e30Var2, 1, i, this.H0);
        hxb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(am.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new px5(this, (byte) 26));
        this.b.addView(this.D1, b1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - am.M(2.0f);
        am.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((kt8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(jh6.M0(2131743379, null));
            this.D1.requestLayout();
        } else if (((kt8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(jh6.M0(2131743824, null));
            this.D1.requestLayout();
        } else {
            byte b = ((kt8) arrayList.get(this.w1)).a;
            e30 e30Var3 = this.D1;
            if (b == 40) {
                e30Var3.setTitle(jh6.M0(2131750796, null));
                this.D1.requestLayout();
                return;
            }
            e30Var3.setTitle(jh6.M0(2131751308, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ru7.e().k(ru7.l1, 16);
    }

    public final void y0() {
        ks8 ks8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            ks8Var = this.n1;
            if (i4 >= ks8Var.getChildCount()) {
                break;
            }
            ns8 ns8Var = (ns8) ks8Var.getChildAt(i4);
            int i5 = ns8Var.a;
            ViewGroup viewGroup = ns8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (ns8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) ah4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) ah4.A(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        f6a f6aVar = this.o1;
        if (z2) {
            i = f6aVar.getMeasuredWidth();
        } else {
            i = -f6aVar.getMeasuredWidth();
        }
        f6aVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < ks8Var.getChildCount(); i7++) {
                if (!((ns8) ks8Var.getChildAt(i7)).h) {
                    ks8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            f6aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < am.M(f)) {
                z = true;
            }
            am.W3(this.D1, z, 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        fs8 fs8Var = this.i1;
        if (z) {
            fs8Var.f.setText(jh6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                fs8Var.f.setText(jh6.M0(2131743433, null));
                fs8Var.setIcon(2131624313);
            } else if (b == 10) {
                fs8Var.f.setText(jh6.M0(2131743434, null));
                fs8Var.setIcon(2131624313);
            } else {
                fs8Var.f.setText(jh6.M0(2131754938, null));
            }
        } else {
            fs8Var.f.setText(PremiumPreviewFragment.t0(this.a, this.z1));
        }
    }

    public os8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public os8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public os8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.lt8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, lt8):void");
    }

    public os8(int i, ewb ewbVar, Context context) {
        this(null, context, djc.t0, false, i, true, null, ewbVar);
    }
}
