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
public final class gq8 extends sy0 implements ss7 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final br8 C1;
    public int D1;
    public int E1;
    public int F1;
    public t30 G1;
    public final e k1;
    public final xp8 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final cq8 q1;
    public final o2a r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final ijb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public gq8(e eVar, Context context, int i, boolean z, int i2, boolean z2, br8 br8Var, wue wueVar) {
        super(1, wueVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = br8Var;
        F(ave.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = jjb.h(pm.z2(null, 2131624227));
        ju5 ju5Var = new ju5((byte) 16, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.y0(i, arrayList);
        } else {
            PremiumPreviewFragment.x0(i, arrayList, false);
            PremiumPreviewFragment.x0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ar8(40, 2131231225, rf6.M0(2131750760, null), rf6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((ar8) this.m1.get(i3)).a == i2) {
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
            this.m1.add((ar8) this.m1.get(i3));
            i3 = 0;
        }
        ar8 ar8Var = (ar8) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        jq8 jq8Var = new jq8(ave.Jk, ave.Kk, ave.Lk, -1, null);
        jq8Var.o = 1.1f;
        jq8Var.p = 1.5f;
        jq8Var.q = -0.2f;
        jq8Var.m = true;
        o2a o2aVar = new o2a(this, getContext(), jq8Var, (byte) 25);
        this.r1 = o2aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(rf6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = pm.M(12.0f);
        int p = en2.p(-1, 40);
        int p2 = en2.p(-1, 100);
        imageView.setBackground(ave.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, g2i.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final gq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gq8 gq8Var = this.b;
                switch (b) {
                    case 0:
                        gq8Var.dismiss();
                        return;
                    default:
                        gq8Var.dismiss();
                        return;
                }
            }
        });
        ju5Var.addView(o2aVar, g2i.t(-1, -2, 1, 0, 16, 0, 0));
        cq8 cq8Var = new cq8(this, getContext());
        this.q1 = cq8Var;
        cq8Var.setOverScrollMode(2);
        cq8Var.setOffscreenPageLimit(0);
        cq8Var.setAdapter(new uw(this, (byte) 3));
        this.z1 = i3;
        cq8Var.setCurrentItem(i3);
        ju5Var.addView(cq8Var, g2i.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        ju5Var.addView(frameLayout, g2i.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        ey0 ey0Var = new ey0(getContext(), cq8Var, this.m1.size());
        cq8Var.b(new dq8(this, ey0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(ju5Var);
        linearLayout.setOrientation(1);
        int i4 = ave.P8;
        int i5 = ave.J9;
        ey0Var.n = i4;
        ey0Var.r = i5;
        if (!z2) {
            linearLayout.addView(ey0Var, g2i.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        xp8 xp8Var = new xp8(wueVar, getContext(), true);
        this.l1 = xp8Var;
        xp8Var.y.setOnClickListener(new q73(this, eVar, z2, ar8Var, (byte) 6));
        xp8Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final gq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gq8 gq8Var = this.b;
                switch (b) {
                    case 0:
                        gq8Var.dismiss();
                        return;
                    default:
                        gq8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(xp8Var, g2i.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        bwe.h(ave.b5, wueVar, frameLayout2);
        linearLayout.addView(frameLayout2, g2i.r(-1, 68, 80));
        if (i2 == 40) {
            xp8Var.c(zxa.l2(rf6.M0(2131743301, null)), true, false);
        } else if (zhf.h(i).p()) {
            xp8Var.c(rf6.M0(2131747363, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        cw6.e0(i).r1();
        z0();
        this.V0 = (byte) 83;
        eq8 eq8Var = new eq8(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = eq8Var;
        int i6 = this.v0;
        eq8Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        this.y1 = true;
        xp8 xp8Var = this.l1;
        xp8Var.w = false;
        xp8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.s5 && i != ws7.p5) {
            if (i == ws7.o5) {
                boolean p = zhf.h(this.a).p();
                xp8 xp8Var = this.l1;
                if (p) {
                    xp8Var.c(rf6.M0(2131747363, null), false, true);
                    return;
                }
                xp8Var.w = false;
                xp8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.e().n(this, ws7.s5);
        ws7.f(this.a).n(this, ws7.p5);
        ws7.f(this.a).n(this, ws7.o5);
        ws7.e().k(ws7.m1, 16);
    }

    @Override
    public final boolean f0() {
        cq8 cq8Var = this.q1;
        if (cq8Var.getChildCount() > 0) {
            fq8 fq8Var = (fq8) cq8Var.getChildAt(0);
            ViewGroup viewGroup = fq8Var.f;
            if (viewGroup instanceof tp8) {
                tp8 tp8Var = (tp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fq8Var.getMeasuredWidth(), 0.0f);
                tp8Var.setOffset(fq8Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new vf0(tp8Var, (byte) 10));
                ofFloat.addListener(new j68((Object) this, (Object) tp8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ws7.e().b(this, ws7.s5);
        ws7.f(this.a).b(this, ws7.p5);
        ws7.f(this.a).b(this, ws7.o5);
        t30 t30Var = new t30((byte) 5, getContext(), this);
        this.G1 = t30Var;
        bwe.h(ave.b5, this.K0, t30Var);
        bwe.l(this.G1, 5, ave.A6, this.K0);
        bwe.l(this.G1, 3, ave.t8, this.K0);
        t30 t30Var2 = this.G1;
        int i = ave.s8;
        bwe.l(t30Var2, 1, i, this.K0);
        bwe.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(pm.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new po8(this, (byte) 1));
        this.b.addView(this.G1, g2i.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - pm.M(2.0f);
        pm.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((ar8) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(rf6.M0(2131743218, null));
            this.G1.requestLayout();
        } else if (((ar8) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(rf6.M0(2131743665, null));
            this.G1.requestLayout();
        } else {
            byte b = ((ar8) arrayList.get(this.z1)).a;
            t30 t30Var3 = this.G1;
            if (b == 40) {
                t30Var3.setTitle(rf6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            t30Var3.setTitle(rf6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ws7.e().k(ws7.l1, 16);
    }

    public final void y0() {
        cq8 cq8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            cq8Var = this.q1;
            if (i4 >= cq8Var.getChildCount()) {
                break;
            }
            fq8 fq8Var = (fq8) cq8Var.getChildAt(i4);
            int i5 = fq8Var.a;
            ViewGroup viewGroup = fq8Var.f;
            if (i5 == this.z1 && (viewGroup instanceof fi0) && ((m2 = ((fi0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (fq8Var.a == this.A1 && (viewGroup instanceof fi0) && ((m = ((fi0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) of4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) of4.A(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        o2a o2aVar = this.r1;
        if (z2) {
            i = o2aVar.getMeasuredWidth();
        } else {
            i = -o2aVar.getMeasuredWidth();
        }
        o2aVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < cq8Var.getChildCount(); i7++) {
                if (!((fq8) cq8Var.getChildAt(i7)).h) {
                    cq8Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            o2aVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < pm.M(f)) {
                z = true;
            }
            pm.Y3(this.G1, z, 1.0f, true, true);
        }
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            cq8 cq8Var = this.q1;
            if (i >= cq8Var.getChildCount()) {
                return true;
            }
            fq8 fq8Var = (fq8) cq8Var.getChildAt(i);
            if (fq8Var.a == this.z1) {
                ViewGroup viewGroup = fq8Var.f;
                if (viewGroup instanceof fi0) {
                    return !((fi0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        boolean z = this.y1;
        xp8 xp8Var = this.l1;
        if (z) {
            xp8Var.n.setText(rf6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                xp8Var.n.setText(rf6.M0(2131743272, null));
                xp8Var.setIcon(2131624327);
            } else if (b == 10) {
                xp8Var.n.setText(rf6.M0(2131743273, null));
                xp8Var.setIcon(2131624327);
            } else {
                xp8Var.n.setText(rf6.M0(2131754938, null));
            }
        } else {
            xp8Var.n.setText(PremiumPreviewFragment.z0(this.a, this.C1));
        }
    }

    public gq8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public gq8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public gq8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.br8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, br8):void");
    }

    public gq8(int i, wue wueVar, Context context) {
        this(null, context, zhf.w0, false, i, true, null, wueVar);
    }
}
