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
public final class lt8 extends dz0 implements uv7 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final hu8 C1;
    public int D1;
    public int E1;
    public int F1;
    public y30 G1;
    public final e k1;
    public final ct8 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final ht8 q1;
    public final u6a r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final lob v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public lt8(e eVar, Context context, int i, boolean z, int i2, boolean z2, hu8 hu8Var, wie wieVar) {
        super(1, wieVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = hu8Var;
        F(aje.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = mob.h(nm.z2(null, 2131624227));
        sx5 sx5Var = new sx5((byte) 16, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.z0(i, arrayList);
        } else {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new gu8(40, 2131231225, ki6.M0(2131750760, null), ki6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((gu8) this.m1.get(i3)).a == i2) {
                    break;
                }
                i3++;
            } else {
                i3 = 0;
                break;
            }
        }
        if (z2) {
            this.m1.clear();
            this.m1.add((gu8) this.m1.get(i3));
            i3 = 0;
        }
        gu8 gu8Var = (gu8) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        ot8 ot8Var = new ot8(aje.Jk, aje.Kk, aje.Lk, -1, null);
        ot8Var.o = 1.1f;
        ot8Var.p = 1.5f;
        ot8Var.q = -0.2f;
        ot8Var.m = true;
        u6a u6aVar = new u6a(this, getContext(), ot8Var, (byte) 25);
        this.r1 = u6aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(ki6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = nm.M(12.0f);
        int p = ro2.p(-1, 40);
        int p2 = ro2.p(-1, 100);
        imageView.setBackground(aje.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, nqh.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final lt8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lt8 lt8Var = this.b;
                switch (b) {
                    case 0:
                        lt8Var.dismiss();
                        return;
                    default:
                        lt8Var.dismiss();
                        return;
                }
            }
        });
        sx5Var.addView(u6aVar, nqh.t(-1, -2, 1, 0, 16, 0, 0));
        ht8 ht8Var = new ht8(this, getContext());
        this.q1 = ht8Var;
        ht8Var.setOverScrollMode(2);
        ht8Var.setOffscreenPageLimit(0);
        ht8Var.setAdapter(new ai5(this, (byte) 2));
        this.z1 = i3;
        ht8Var.setCurrentItem(i3);
        sx5Var.addView(ht8Var, nqh.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        sx5Var.addView(frameLayout, nqh.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        py0 py0Var = new py0(getContext(), ht8Var, this.m1.size());
        ht8Var.b(new it8(this, py0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(sx5Var);
        linearLayout.setOrientation(1);
        int i4 = aje.P8;
        int i5 = aje.J9;
        py0Var.n = i4;
        py0Var.r = i5;
        if (!z2) {
            linearLayout.addView(py0Var, nqh.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        ct8 ct8Var = new ct8(wieVar, getContext(), true);
        this.l1 = ct8Var;
        ct8Var.y.setOnClickListener(new e93(this, eVar, z2, gu8Var, (byte) 6));
        ct8Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final lt8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lt8 lt8Var = this.b;
                switch (b) {
                    case 0:
                        lt8Var.dismiss();
                        return;
                    default:
                        lt8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(ct8Var, nqh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        cke.h(aje.b5, wieVar, frameLayout2);
        linearLayout.addView(frameLayout2, nqh.r(-1, 68, 80));
        if (i2 == 40) {
            ct8Var.c(c3b.k2(ki6.M0(2131743337, null)), true, false);
        } else if (b6f.h(i).p()) {
            ct8Var.c(ki6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        sy6.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        jt8 jt8Var = new jt8(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = jt8Var;
        int i6 = this.v0;
        jt8Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        ct8 ct8Var = this.l1;
        if (z) {
            ct8Var.n.setText(ki6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                ct8Var.n.setText(ki6.M0(2131743308, null));
                ct8Var.setIcon(2131624327);
            } else if (b == 10) {
                ct8Var.n.setText(ki6.M0(2131743309, null));
                ct8Var.setIcon(2131624327);
            } else {
                ct8Var.n.setText(ki6.M0(2131754938, null));
            }
        } else {
            ct8Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    public final void B0() {
        this.y1 = true;
        ct8 ct8Var = this.l1;
        ct8Var.w = false;
        ct8Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.s5 && i != yv7.p5) {
            if (i == yv7.o5) {
                boolean p = b6f.h(this.a).p();
                ct8 ct8Var = this.l1;
                if (p) {
                    ct8Var.c(ki6.M0(2131747396, null), false, true);
                    return;
                }
                ct8Var.w = false;
                ct8Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.e().n(this, yv7.s5);
        yv7.f(this.a).n(this, yv7.p5);
        yv7.f(this.a).n(this, yv7.o5);
        yv7.e().k(yv7.m1, 16);
    }

    @Override
    public final boolean g0() {
        ht8 ht8Var = this.q1;
        if (ht8Var.getChildCount() > 0) {
            kt8 kt8Var = (kt8) ht8Var.getChildAt(0);
            ViewGroup viewGroup = kt8Var.f;
            if (viewGroup instanceof ys8) {
                ys8 ys8Var = (ys8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(kt8Var.getMeasuredWidth(), 0.0f);
                ys8Var.setOffset(kt8Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new bg0(ys8Var, (byte) 10));
                ofFloat.addListener(new e98((Object) this, (Object) ys8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yv7.e().b(this, yv7.s5);
        yv7.f(this.a).b(this, yv7.p5);
        yv7.f(this.a).b(this, yv7.o5);
        y30 y30Var = new y30((byte) 5, getContext(), this);
        this.G1 = y30Var;
        cke.h(aje.b5, this.K0, y30Var);
        cke.l(this.G1, 5, aje.A6, this.K0);
        cke.l(this.G1, 3, aje.t8, this.K0);
        y30 y30Var2 = this.G1;
        int i = aje.s8;
        cke.l(y30Var2, 1, i, this.K0);
        cke.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(nm.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new fz5(this, (byte) 28));
        this.b.addView(this.G1, nqh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - nm.M(2.0f);
        nm.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((gu8) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(ki6.M0(2131743254, null));
            this.G1.requestLayout();
        } else if (((gu8) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(ki6.M0(2131743701, null));
            this.G1.requestLayout();
        } else {
            byte b = ((gu8) arrayList.get(this.z1)).a;
            y30 y30Var3 = this.G1;
            if (b == 40) {
                y30Var3.setTitle(ki6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            y30Var3.setTitle(ki6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        yv7.e().k(yv7.l1, 16);
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            ht8 ht8Var = this.q1;
            if (i >= ht8Var.getChildCount()) {
                return true;
            }
            kt8 kt8Var = (kt8) ht8Var.getChildAt(i);
            if (kt8Var.a == this.z1) {
                ViewGroup viewGroup = kt8Var.f;
                if (viewGroup instanceof li0) {
                    return !((li0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        ht8 ht8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            ht8Var = this.q1;
            if (i4 >= ht8Var.getChildCount()) {
                break;
            }
            kt8 kt8Var = (kt8) ht8Var.getChildAt(i4);
            int i5 = kt8Var.a;
            ViewGroup viewGroup = kt8Var.f;
            if (i5 == this.z1 && (viewGroup instanceof li0) && ((m2 = ((li0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (kt8Var.a == this.A1 && (viewGroup instanceof li0) && ((m = ((li0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) rh4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) rh4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        u6a u6aVar = this.r1;
        if (z2) {
            i = u6aVar.getMeasuredWidth();
        } else {
            i = -u6aVar.getMeasuredWidth();
        }
        u6aVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < ht8Var.getChildCount(); i7++) {
                if (!((kt8) ht8Var.getChildAt(i7)).h) {
                    ht8Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            u6aVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < nm.M(f)) {
                z = true;
            }
            nm.Y3(this.G1, z, 1.0f, true, true);
        }
    }

    public lt8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public lt8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public lt8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.hu8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, hu8):void");
    }

    public lt8(int i, wie wieVar, Context context) {
        this(null, context, b6f.w0, false, i, true, null, wieVar);
    }
}
