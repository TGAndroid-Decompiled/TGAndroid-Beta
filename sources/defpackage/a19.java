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
public final class a19 extends h01 implements r28 {
    public static final int H1 = 0;
    public int A1;
    public float B1;
    public final x19 C1;
    public int D1;
    public int E1;
    public int F1;
    public p40 G1;
    public final e k1;
    public final r09 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final w09 q1;
    public final xfa r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final jzb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    public a19(e eVar, Context context, int i, boolean z, int i2, boolean z2, x19 x19Var, z6c z6cVar) {
        super(1, z6cVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = 255;
        this.k1 = eVar;
        this.C1 = x19Var;
        H(d7c.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = kzb.h(cn.z2(null, 2131624227));
        ff6 ff6Var = new ff6((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.z0(i, arrayList);
        } else {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new w19(40, 2131231225, uo6.M0(2131750760, null), uo6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.m1.size()) {
                if (((w19) this.m1.get(i3)).a == i2) {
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
            this.m1.add((w19) this.m1.get(i3));
            i3 = 0;
        }
        w19 w19Var = (w19) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        d19 d19Var = new d19(d7c.Jk, d7c.Kk, d7c.Lk, -1, null);
        d19Var.o = 1.1f;
        d19Var.p = 1.5f;
        d19Var.q = -0.2f;
        d19Var.m = true;
        xfa xfaVar = new xfa(this, getContext(), d19Var, (byte) 23);
        this.r1 = xfaVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(uo6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232111);
        int M = cn.M(12.0f);
        int p = mr2.p(-1, 40);
        int p2 = mr2.p(-1, 100);
        imageView.setBackground(d7c.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, eff.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final a19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a19 a19Var = this.b;
                switch (b) {
                    case 0:
                        a19Var.dismiss();
                        return;
                    default:
                        a19Var.dismiss();
                        return;
                }
            }
        });
        ff6Var.addView(xfaVar, eff.t(-1, -2, 1, 0, 16, 0, 0));
        w09 w09Var = new w09(this, getContext());
        this.q1 = w09Var;
        w09Var.setOverScrollMode(2);
        w09Var.setOffscreenPageLimit(0);
        w09Var.setAdapter(new pn5(this, (byte) 2));
        this.z1 = i3;
        w09Var.setCurrentItem(i3);
        ff6Var.addView(w09Var, eff.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        ff6Var.addView(frameLayout, eff.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        tz0 tz0Var = new tz0(getContext(), w09Var, this.m1.size());
        w09Var.b(new x09(this, tz0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(ff6Var);
        linearLayout.setOrientation(1);
        int i4 = d7c.P8;
        int i5 = d7c.J9;
        tz0Var.n = i4;
        tz0Var.r = i5;
        if (!z2) {
            linearLayout.addView(tz0Var, eff.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        r09 r09Var = new r09(z6cVar, getContext(), true);
        this.l1 = r09Var;
        r09Var.y.setOnClickListener(new hc3(this, eVar, z2, w19Var, (byte) 6));
        r09Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final a19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a19 a19Var = this.b;
                switch (b) {
                    case 0:
                        a19Var.dismiss();
                        return;
                    default:
                        a19Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(r09Var, eff.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        f8c.h(d7c.b5, z6cVar, frameLayout2);
        linearLayout.addView(frameLayout2, eff.r(-1, 68, 80));
        if (i2 == 40) {
            r09Var.c(ndb.k2(uo6.M0(2131743337, null)), true, false);
        } else if (yuc.h(i).p()) {
            r09Var.c(uo6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        i57.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        y09 y09Var = new y09(this, getContext(), scrollView, getContext().getDrawable(2131231246).mutate());
        this.b = y09Var;
        int i6 = this.v0;
        y09Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            w09 w09Var = this.q1;
            if (i >= w09Var.getChildCount()) {
                return true;
            }
            z09 z09Var = (z09) w09Var.getChildAt(i);
            if (z09Var.a == this.z1) {
                ViewGroup viewGroup = z09Var.f;
                if (viewGroup instanceof hj0) {
                    return !((hj0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        boolean z = this.y1;
        r09 r09Var = this.l1;
        if (z) {
            r09Var.n.setText(uo6.M0(2131754938, null));
        } else if (this.x1) {
            byte b = this.w1;
            if (b == 4) {
                r09Var.n.setText(uo6.M0(2131743308, null));
                r09Var.setIcon(2131624327);
            } else if (b == 10) {
                r09Var.n.setText(uo6.M0(2131743309, null));
                r09Var.setIcon(2131624327);
            } else {
                r09Var.n.setText(uo6.M0(2131754938, null));
            }
        } else {
            r09Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
        }
    }

    public final void B0() {
        this.y1 = true;
        r09 r09Var = this.l1;
        r09Var.w = false;
        r09Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.s5 && i != v28.p5) {
            if (i == v28.o5) {
                boolean p = yuc.h(this.a).p();
                r09 r09Var = this.l1;
                if (p) {
                    r09Var.c(uo6.M0(2131747396, null), false, true);
                    return;
                }
                r09Var.w = false;
                r09Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.e().n(this, v28.s5);
        v28.f(this.a).n(this, v28.p5);
        v28.f(this.a).n(this, v28.o5);
        v28.e().k(v28.m1, 16);
    }

    @Override
    public final boolean f0() {
        w09 w09Var = this.q1;
        if (w09Var.getChildCount() > 0) {
            z09 z09Var = (z09) w09Var.getChildAt(0);
            ViewGroup viewGroup = z09Var.f;
            if (viewGroup instanceof n09) {
                n09 n09Var = (n09) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(z09Var.getMeasuredWidth(), 0.0f);
                n09Var.setOffset(z09Var.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new xg0(n09Var, (byte) 10));
                ofFloat.addListener(new fg8((Object) this, (Object) n09Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(k93.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v28.e().b(this, v28.s5);
        v28.f(this.a).b(this, v28.p5);
        v28.f(this.a).b(this, v28.o5);
        p40 p40Var = new p40((byte) 4, getContext(), this);
        this.G1 = p40Var;
        f8c.h(d7c.b5, this.K0, p40Var);
        f8c.l(this.G1, 5, d7c.A6, this.K0);
        f8c.l(this.G1, 3, d7c.t8, this.K0);
        p40 p40Var2 = this.G1;
        int i = d7c.s8;
        f8c.l(p40Var2, 1, i, this.K0);
        f8c.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(cn.M(2.0f));
        this.G1.setBackButtonImage(2131231249);
        this.G1.setActionBarMenuOnItemClick(new y46(this, (byte) 26));
        this.b.addView(this.G1, eff.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - cn.M(2.0f);
        cn.X3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((w19) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(uo6.M0(2131743254, null));
            this.G1.requestLayout();
        } else if (((w19) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(uo6.M0(2131743701, null));
            this.G1.requestLayout();
        } else {
            byte b = ((w19) arrayList.get(this.z1)).a;
            p40 p40Var3 = this.G1;
            if (b == 40) {
                p40Var3.setTitle(uo6.M0(2131750760, null));
                this.G1.requestLayout();
                return;
            }
            p40Var3.setTitle(uo6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        v28.e().k(v28.l1, 16);
    }

    public final void z0() {
        w09 w09Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            w09Var = this.q1;
            if (i4 >= w09Var.getChildCount()) {
                break;
            }
            z09 z09Var = (z09) w09Var.getChildAt(i4);
            int i5 = z09Var.a;
            ViewGroup viewGroup = z09Var.f;
            if (i5 == this.z1 && (viewGroup instanceof hj0) && ((m2 = ((hj0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (z09Var.a == this.A1 && (viewGroup instanceof hj0) && ((m = ((hj0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.E1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.B1;
            i6 = Math.min(i6, (int) pl4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.B1;
            i6 = Math.min(i6, (int) pl4.z(1.0f, f3, this.E1, i3 * f3));
        }
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(1.0f - this.o1);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.p1;
        xfa xfaVar = this.r1;
        if (z2) {
            i = xfaVar.getMeasuredWidth();
        } else {
            i = -xfaVar.getMeasuredWidth();
        }
        xfaVar.setTranslationX(i * this.o1);
        if (i6 != this.F1) {
            this.F1 = i6;
            for (int i7 = 0; i7 < w09Var.getChildCount(); i7++) {
                if (!((z09) w09Var.getChildAt(i7)).h) {
                    w09Var.getChildAt(i7).setTranslationY(this.F1);
                }
            }
            xfaVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            int i8 = this.F1;
            if (this.w1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < cn.M(f)) {
                z = true;
            }
            cn.X3(this.G1, z, 1.0f, true, true);
        }
    }

    public a19(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public a19(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public a19(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.x19 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a19.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, x19):void");
    }

    public a19(int i, z6c z6cVar, Context context) {
        this(null, context, yuc.w0, false, i, true, null, z6cVar);
    }
}
