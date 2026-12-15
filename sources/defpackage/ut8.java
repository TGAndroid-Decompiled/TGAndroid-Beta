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
public final class ut8 extends vy0 implements qv7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final lt8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final qt8 n1;
    public final p7a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final nqb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final ru8 z1;

    public ut8(e eVar, Context context, int i, boolean z, int i2, boolean z2, ru8 ru8Var, cyb cybVar) {
        super(1, cybVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = ru8Var;
        I(gyb.b5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = oqb.h(bm.y2(null, 2131624213));
        v86 v86Var = new v86((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.s0(i, arrayList);
        } else {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new qu8(40, 2131231222, ki6.M0(2131750796, null), ki6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((qu8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((qu8) this.j1.get(i3));
            i3 = 0;
        }
        qu8 qu8Var = (qu8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        xt8 xt8Var = new xt8(gyb.Jk, gyb.Kk, gyb.Lk, -1, null);
        xt8Var.o = 1.1f;
        xt8Var.p = 1.5f;
        xt8Var.q = -0.2f;
        xt8Var.m = true;
        p7a p7aVar = new p7a(this, getContext(), xt8Var, (byte) 23);
        this.o1 = p7aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ki6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232106);
        int M = bm.M(12.0f);
        int o = hp2.o(-1, 40);
        int o2 = hp2.o(-1, 100);
        imageView.setBackground(gyb.g0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, l3f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ut8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ut8 ut8Var = this.b;
                switch (b) {
                    case 0:
                        ut8Var.dismiss();
                        return;
                    default:
                        ut8Var.dismiss();
                        return;
                }
            }
        });
        v86Var.addView(p7aVar, l3f.t(-1, -2, 1, 0, 16, 0, 0));
        qt8 qt8Var = new qt8(this, getContext());
        this.n1 = qt8Var;
        qt8Var.setOverScrollMode(2);
        qt8Var.setOffscreenPageLimit(0);
        qt8Var.setAdapter(new th5(this, (byte) 2));
        this.w1 = i3;
        qt8Var.setCurrentItem(i3);
        v86Var.addView(qt8Var, l3f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        v86Var.addView(frameLayout, l3f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), qt8Var, this.j1.size());
        qt8Var.b(new rt8(this, hy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(v86Var);
        linearLayout.setOrientation(1);
        int i4 = gyb.P8;
        int i5 = gyb.J9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, l3f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        lt8 lt8Var = new lt8(cybVar, getContext(), true);
        this.i1 = lt8Var;
        lt8Var.w.setOnClickListener(new z93(this, eVar, z2, qu8Var, (byte) 6));
        lt8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final ut8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ut8 ut8Var = this.b;
                switch (b) {
                    case 0:
                        ut8Var.dismiss();
                        return;
                    default:
                        ut8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(lt8Var, l3f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        izb.h(gyb.b5, cybVar, frameLayout2);
        linearLayout.addView(frameLayout2, l3f.r(-1, 68, 80));
        if (i2 == 40) {
            lt8Var.c(v4b.g2(ki6.M0(2131743446, null)), true, false);
        } else if (ilc.h(i).p()) {
            lt8Var.c(ki6.M0(2131747473, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        sy6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        st8 st8Var = new st8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = st8Var;
        int i6 = this.s0;
        st8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            qt8 qt8Var = this.n1;
            if (i >= qt8Var.getChildCount()) {
                return true;
            }
            tt8 tt8Var = (tt8) qt8Var.getChildAt(i);
            if (tt8Var.a == this.w1) {
                ViewGroup viewGroup = tt8Var.f;
                if (viewGroup instanceof vh0) {
                    return !((vh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        lt8 lt8Var = this.i1;
        lt8Var.r = false;
        lt8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.o5 && i != uv7.l5) {
            if (i == uv7.k5) {
                boolean p = ilc.h(this.a).p();
                lt8 lt8Var = this.i1;
                if (p) {
                    lt8Var.c(ki6.M0(2131747473, null), false, true);
                    return;
                }
                lt8Var.r = false;
                lt8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        uv7.e().n(this, uv7.o5);
        uv7.f(this.a).n(this, uv7.l5);
        uv7.f(this.a).n(this, uv7.k5);
        uv7.e().k(uv7.m1, 16);
    }

    @Override
    public final boolean f0() {
        qt8 qt8Var = this.n1;
        if (qt8Var.getChildCount() > 0) {
            tt8 tt8Var = (tt8) qt8Var.getChildAt(0);
            ViewGroup viewGroup = tt8Var.f;
            if (viewGroup instanceof it8) {
                it8 it8Var = (it8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(tt8Var.getMeasuredWidth(), 0.0f);
                it8Var.setOffset(tt8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new lf0(it8Var, (byte) 11));
                ofFloat.addListener(new c98((Object) this, (Object) it8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uv7.e().b(this, uv7.o5);
        uv7.f(this.a).b(this, uv7.l5);
        uv7.f(this.a).b(this, uv7.k5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        izb.h(gyb.b5, this.H0, e30Var);
        izb.l(this.D1, 5, gyb.A6, this.H0);
        izb.l(this.D1, 3, gyb.t8, this.H0);
        e30 e30Var2 = this.D1;
        int i = gyb.s8;
        izb.l(e30Var2, 1, i, this.H0);
        izb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new qy5(this, (byte) 26));
        this.b.addView(this.D1, l3f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((qu8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ki6.M0(2131743363, null));
            this.D1.requestLayout();
        } else if (((qu8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ki6.M0(2131743808, null));
            this.D1.requestLayout();
        } else {
            byte b = ((qu8) arrayList.get(this.w1)).a;
            e30 e30Var3 = this.D1;
            if (b == 40) {
                e30Var3.setTitle(ki6.M0(2131750796, null));
                this.D1.requestLayout();
                return;
            }
            e30Var3.setTitle(ki6.M0(2131751308, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        uv7.e().k(uv7.l1, 16);
    }

    public final void y0() {
        qt8 qt8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            qt8Var = this.n1;
            if (i4 >= qt8Var.getChildCount()) {
                break;
            }
            tt8 tt8Var = (tt8) qt8Var.getChildAt(i4);
            int i5 = tt8Var.a;
            ViewGroup viewGroup = tt8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (tt8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) jo4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) jo4.z(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        p7a p7aVar = this.o1;
        if (z2) {
            i = p7aVar.getMeasuredWidth();
        } else {
            i = -p7aVar.getMeasuredWidth();
        }
        p7aVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < qt8Var.getChildCount(); i7++) {
                if (!((tt8) qt8Var.getChildAt(i7)).h) {
                    qt8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            p7aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < bm.M(f)) {
                z = true;
            }
            bm.W3(this.D1, z, 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        lt8 lt8Var = this.i1;
        if (z) {
            lt8Var.f.setText(ki6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                lt8Var.f.setText(ki6.M0(2131743417, null));
                lt8Var.setIcon(2131624313);
            } else if (b == 10) {
                lt8Var.f.setText(ki6.M0(2131743418, null));
                lt8Var.setIcon(2131624313);
            } else {
                lt8Var.f.setText(ki6.M0(2131754938, null));
            }
        } else {
            lt8Var.f.setText(PremiumPreviewFragment.t0(this.a, this.z1));
        }
    }

    public ut8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public ut8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public ut8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.ru8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, ru8):void");
    }

    public ut8(int i, cyb cybVar, Context context) {
        this(null, context, ilc.t0, false, i, true, null, cybVar);
    }
}
