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
public final class dv8 extends dz0 implements ax7 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final aw8 C1;
    public int D1;
    public int E1;
    public int F1;
    public y30 G1;
    public final e k1;
    public final uu8 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final zu8 q1;
    public final p8a r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final tqb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public dv8(e eVar, Context context, int i, boolean z, int i2, boolean z2, aw8 aw8Var, ule uleVar) {
        super(1, uleVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = aw8Var;
        F(yle.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = uqb.h(nm.z2(null, 2131624227));
        tx5 tx5Var = new tx5((byte) 16, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.z0(i, arrayList);
        } else {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new zv8(40, 2131231225, fj6.M0(2131750760, null), fj6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((zv8) this.m1.get(i3)).a == i2) {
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
            this.m1.add((zv8) this.m1.get(i3));
            i3 = 0;
        }
        zv8 zv8Var = (zv8) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        gv8 gv8Var = new gv8(yle.Jk, yle.Kk, yle.Lk, -1, null);
        gv8Var.o = 1.1f;
        gv8Var.p = 1.5f;
        gv8Var.q = -0.2f;
        gv8Var.m = true;
        p8a p8aVar = new p8a(this, getContext(), gv8Var, (byte) 25);
        this.r1 = p8aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(fj6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = nm.M(12.0f);
        int p = so2.p(-1, 40);
        int p2 = so2.p(-1, 100);
        imageView.setBackground(yle.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, euh.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final dv8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dv8 dv8Var = this.b;
                switch (b) {
                    case 0:
                        dv8Var.dismiss();
                        return;
                    default:
                        dv8Var.dismiss();
                        return;
                }
            }
        });
        tx5Var.addView(p8aVar, euh.t(-1, -2, 1, 0, 16, 0, 0));
        zu8 zu8Var = new zu8(this, getContext());
        this.q1 = zu8Var;
        zu8Var.setOverScrollMode(2);
        zu8Var.setOffscreenPageLimit(0);
        zu8Var.setAdapter(new ci5(this, (byte) 2));
        this.z1 = i3;
        zu8Var.setCurrentItem(i3);
        tx5Var.addView(zu8Var, euh.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        tx5Var.addView(frameLayout, euh.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        py0 py0Var = new py0(getContext(), zu8Var, this.m1.size());
        zu8Var.b(new av8(this, py0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(tx5Var);
        linearLayout.setOrientation(1);
        int i4 = yle.P8;
        int i5 = yle.J9;
        py0Var.n = i4;
        py0Var.r = i5;
        if (!z2) {
            linearLayout.addView(py0Var, euh.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        uu8 uu8Var = new uu8(uleVar, getContext(), true);
        this.l1 = uu8Var;
        uu8Var.y.setOnClickListener(new f93(this, eVar, z2, zv8Var, (byte) 6));
        uu8Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final dv8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dv8 dv8Var = this.b;
                switch (b) {
                    case 0:
                        dv8Var.dismiss();
                        return;
                    default:
                        dv8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(uu8Var, euh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ane.h(yle.b5, uleVar, frameLayout2);
        linearLayout.addView(frameLayout2, euh.r(-1, 68, 80));
        if (i2 == 40) {
            uu8Var.c(v4b.k2(fj6.M0(2131743303, null)), true, false);
        } else if (t9f.h(i).p()) {
            uu8Var.c(fj6.M0(2131747363, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        zz6.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        bv8 bv8Var = new bv8(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = bv8Var;
        int i6 = this.v0;
        bv8Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        uu8 uu8Var = this.l1;
        if (z) {
            uu8Var.n.setText(fj6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                uu8Var.n.setText(fj6.M0(2131743274, null));
                uu8Var.setIcon(2131624327);
            } else if (b == 10) {
                uu8Var.n.setText(fj6.M0(2131743275, null));
                uu8Var.setIcon(2131624327);
            } else {
                uu8Var.n.setText(fj6.M0(2131754938, null));
            }
        } else {
            uu8Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    public final void B0() {
        this.y1 = true;
        uu8 uu8Var = this.l1;
        uu8Var.w = false;
        uu8Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.s5 && i != ex7.p5) {
            if (i == ex7.o5) {
                boolean p = t9f.h(this.a).p();
                uu8 uu8Var = this.l1;
                if (p) {
                    uu8Var.c(fj6.M0(2131747363, null), false, true);
                    return;
                }
                uu8Var.w = false;
                uu8Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ex7.e().n(this, ex7.s5);
        ex7.f(this.a).n(this, ex7.p5);
        ex7.f(this.a).n(this, ex7.o5);
        ex7.e().k(ex7.m1, 16);
    }

    @Override
    public final boolean g0() {
        zu8 zu8Var = this.q1;
        if (zu8Var.getChildCount() > 0) {
            cv8 cv8Var = (cv8) zu8Var.getChildAt(0);
            ViewGroup viewGroup = cv8Var.f;
            if (viewGroup instanceof qu8) {
                qu8 qu8Var = (qu8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cv8Var.getMeasuredWidth(), 0.0f);
                qu8Var.setOffset(cv8Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new bg0(qu8Var, (byte) 10));
                ofFloat.addListener(new wa8((Object) this, (Object) qu8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(i63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ex7.e().b(this, ex7.s5);
        ex7.f(this.a).b(this, ex7.p5);
        ex7.f(this.a).b(this, ex7.o5);
        y30 y30Var = new y30((byte) 5, getContext(), this);
        this.G1 = y30Var;
        ane.h(yle.b5, this.K0, y30Var);
        ane.l(this.G1, 5, yle.A6, this.K0);
        ane.l(this.G1, 3, yle.t8, this.K0);
        y30 y30Var2 = this.G1;
        int i = yle.s8;
        ane.l(y30Var2, 1, i, this.K0);
        ane.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(nm.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new gz5(this, (byte) 29));
        this.b.addView(this.G1, euh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - nm.M(2.0f);
        nm.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((zv8) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(fj6.M0(2131743220, null));
            this.G1.requestLayout();
        } else if (((zv8) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(fj6.M0(2131743667, null));
            this.G1.requestLayout();
        } else {
            byte b = ((zv8) arrayList.get(this.z1)).a;
            y30 y30Var3 = this.G1;
            if (b == 40) {
                y30Var3.setTitle(fj6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            y30Var3.setTitle(fj6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ex7.e().k(ex7.l1, 16);
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            zu8 zu8Var = this.q1;
            if (i >= zu8Var.getChildCount()) {
                return true;
            }
            cv8 cv8Var = (cv8) zu8Var.getChildAt(i);
            if (cv8Var.a == this.z1) {
                ViewGroup viewGroup = cv8Var.f;
                if (viewGroup instanceof li0) {
                    return !((li0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        zu8 zu8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            zu8Var = this.q1;
            if (i4 >= zu8Var.getChildCount()) {
                break;
            }
            cv8 cv8Var = (cv8) zu8Var.getChildAt(i4);
            int i5 = cv8Var.a;
            ViewGroup viewGroup = cv8Var.f;
            if (i5 == this.z1 && (viewGroup instanceof li0) && ((m2 = ((li0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (cv8Var.a == this.A1 && (viewGroup instanceof li0) && ((m = ((li0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) sh4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) sh4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        p8a p8aVar = this.r1;
        if (z2) {
            i = p8aVar.getMeasuredWidth();
        } else {
            i = -p8aVar.getMeasuredWidth();
        }
        p8aVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < zu8Var.getChildCount(); i7++) {
                if (!((cv8) zu8Var.getChildAt(i7)).h) {
                    zu8Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            p8aVar.setTranslationY(this.F1);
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

    public dv8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public dv8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public dv8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.aw8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, aw8):void");
    }

    public dv8(int i, ule uleVar, Context context) {
        this(null, context, t9f.w0, false, i, true, null, uleVar);
    }
}
