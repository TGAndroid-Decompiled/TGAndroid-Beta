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
public final class m09 extends jz0 implements r18 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final k19 C1;
    public int D1;
    public int E1;
    public int F1;
    public o30 G1;
    public final e k1;
    public final d09 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final i09 q1;
    public final gfa r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final oyb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public m09(e eVar, Context context, int i, boolean z, int i2, boolean z2, k19 k19Var, f6c f6cVar) {
        super(1, f6cVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = k19Var;
        G(j6c.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = pyb.h(cm.y2(null, 2131624226));
        la6 la6Var = new la6((byte) 14, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.y0(i, arrayList);
        } else {
            PremiumPreviewFragment.x0(i, arrayList, false);
            PremiumPreviewFragment.x0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new j19(40, 2131231224, on6.M0(2131750796, null), on6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((j19) this.m1.get(i3)).a == i2) {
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
            this.m1.add((j19) this.m1.get(i3));
            i3 = 0;
        }
        j19 j19Var = (j19) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        p09 p09Var = new p09(j6c.Jk, j6c.Kk, j6c.Lk, -1, null);
        p09Var.o = 1.1f;
        p09Var.p = 1.5f;
        p09Var.q = -0.2f;
        p09Var.m = true;
        gfa gfaVar = new gfa(this, getContext(), p09Var, (byte) 23);
        this.r1 = gfaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(on6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232110);
        int M = cm.M(12.0f);
        int o = lq2.o(-1, 40);
        int o2 = lq2.o(-1, 100);
        imageView.setBackground(j6c.g0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, zdf.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final m09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m09 m09Var = this.b;
                switch (b) {
                    case 0:
                        m09Var.dismiss();
                        return;
                    default:
                        m09Var.dismiss();
                        return;
                }
            }
        });
        la6Var.addView(gfaVar, zdf.t(-1, -2, 1, 0, 16, 0, 0));
        i09 i09Var = new i09(this, getContext());
        this.q1 = i09Var;
        i09Var.setOverScrollMode(2);
        i09Var.setOffscreenPageLimit(0);
        i09Var.setAdapter(new mm5(this, (byte) 2));
        this.z1 = i3;
        i09Var.setCurrentItem(i3);
        la6Var.addView(i09Var, zdf.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        la6Var.addView(frameLayout, zdf.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        vy0 vy0Var = new vy0(getContext(), i09Var, this.m1.size());
        i09Var.b(new j09(this, vy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(la6Var);
        linearLayout.setOrientation(1);
        int i4 = j6c.P8;
        int i5 = j6c.J9;
        vy0Var.n = i4;
        vy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(vy0Var, zdf.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        d09 d09Var = new d09(f6cVar, getContext(), true);
        this.l1 = d09Var;
        d09Var.y.setOnClickListener(new fb3(this, eVar, z2, j19Var, (byte) 6));
        d09Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final m09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m09 m09Var = this.b;
                switch (b) {
                    case 0:
                        m09Var.dismiss();
                        return;
                    default:
                        m09Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(d09Var, zdf.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        m7c.h(j6c.b5, f6cVar, frameLayout2);
        linearLayout.addView(frameLayout2, zdf.r(-1, 68, 80));
        if (i2 == 40) {
            d09Var.c(pcb.h2(on6.M0(2131743410, null)), true, false);
        } else if (ztc.h(i).p()) {
            d09Var.c(on6.M0(2131747437, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        l47.d0(i).q1();
        y0();
        this.V0 = (byte) 83;
        k09 k09Var = new k09(this, getContext(), scrollView, getContext().getDrawable(2131231245).mutate());
        this.b = k09Var;
        int i6 = this.v0;
        k09Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        this.y1 = true;
        d09 d09Var = this.l1;
        d09Var.w = false;
        d09Var.d(true);
        y0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.o5 && i != v18.l5) {
            if (i == v18.k5) {
                boolean p = ztc.h(this.a).p();
                d09 d09Var = this.l1;
                if (p) {
                    d09Var.c(on6.M0(2131747437, null), false, true);
                    return;
                }
                d09Var.w = false;
                d09Var.d(true);
                return;
            }
            return;
        }
        y0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.e().n(this, v18.o5);
        v18.f(this.a).n(this, v18.l5);
        v18.f(this.a).n(this, v18.k5);
        v18.e().k(v18.m1, 16);
    }

    @Override
    public final boolean e0() {
        i09 i09Var = this.q1;
        if (i09Var.getChildCount() > 0) {
            l09 l09Var = (l09) i09Var.getChildAt(0);
            ViewGroup viewGroup = l09Var.f;
            if (viewGroup instanceof zz8) {
                zz8 zz8Var = (zz8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(l09Var.getMeasuredWidth(), 0.0f);
                zz8Var.setOffset(l09Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new wf0(zz8Var, (byte) 10));
                ofFloat.addListener(new sf8((Object) this, (Object) zz8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(i83.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v18.e().b(this, v18.o5);
        v18.f(this.a).b(this, v18.l5);
        v18.f(this.a).b(this, v18.k5);
        o30 o30Var = new o30((byte) 4, getContext(), this);
        this.G1 = o30Var;
        m7c.h(j6c.b5, this.K0, o30Var);
        m7c.l(this.G1, 5, j6c.A6, this.K0);
        m7c.l(this.G1, 3, j6c.t8, this.K0);
        o30 o30Var2 = this.G1;
        int i = j6c.s8;
        m7c.l(o30Var2, 1, i, this.K0);
        m7c.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(cm.M(2.0f));
        this.G1.setBackButtonImage(2131231248);
        this.G1.setActionBarMenuOnItemClick(new t36(this, (byte) 27));
        this.b.addView(this.G1, zdf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - cm.M(2.0f);
        cm.W3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((j19) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(on6.M0(2131743327, null));
            this.G1.requestLayout();
        } else if (((j19) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(on6.M0(2131743772, null));
            this.G1.requestLayout();
        } else {
            byte b = ((j19) arrayList.get(this.z1)).a;
            o30 o30Var3 = this.G1;
            if (b == 40) {
                o30Var3.setTitle(on6.M0(2131750796, null));
                this.G1.requestLayout();
                return;
            }
            o30Var3.setTitle(on6.M0(2131751308, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        v18.e().k(v18.l1, 16);
    }

    public final void x0() {
        i09 i09Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            i09Var = this.q1;
            if (i4 >= i09Var.getChildCount()) {
                break;
            }
            l09 l09Var = (l09) i09Var.getChildAt(i4);
            int i5 = l09Var.a;
            ViewGroup viewGroup = l09Var.f;
            if (i5 == this.z1 && (viewGroup instanceof hi0) && ((m2 = ((hi0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (l09Var.a == this.A1 && (viewGroup instanceof hi0) && ((m = ((hi0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) nk4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) nk4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        gfa gfaVar = this.r1;
        if (z2) {
            i = gfaVar.getMeasuredWidth();
        } else {
            i = -gfaVar.getMeasuredWidth();
        }
        gfaVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < i09Var.getChildCount(); i7++) {
                if (!((l09) i09Var.getChildAt(i7)).h) {
                    i09Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            gfaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < cm.M(f)) {
                z = true;
            }
            cm.W3(this.G1, z, 1.0f, true, true);
        }
    }

    public final void y0() {
        boolean z = this.y1;
        d09 d09Var = this.l1;
        if (z) {
            d09Var.n.setText(on6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                d09Var.n.setText(on6.M0(2131743381, null));
                d09Var.setIcon(2131624326);
            } else if (b == 10) {
                d09Var.n.setText(on6.M0(2131743382, null));
                d09Var.setIcon(2131624326);
            } else {
                d09Var.n.setText(on6.M0(2131754938, null));
            }
        } else {
            d09Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            i09 i09Var = this.q1;
            if (i >= i09Var.getChildCount()) {
                return true;
            }
            l09 l09Var = (l09) i09Var.getChildAt(i);
            if (l09Var.a == this.z1) {
                ViewGroup viewGroup = l09Var.f;
                if (viewGroup instanceof hi0) {
                    return !((hi0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public m09(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public m09(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public m09(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.k19 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m09.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, k19):void");
    }

    public m09(int i, f6c f6cVar, Context context) {
        this(null, context, ztc.w0, false, i, true, null, f6cVar);
    }
}
