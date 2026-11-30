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
public final class an8 extends nx0 implements ap7 {
    public static final int I1 = 0;
    public int A1;
    public int B1;
    public float C1;
    public final yn8 D1;
    public int E1;
    public int F1;
    public int G1;
    public x10 H1;
    public final e l1;
    public final rm8 m1;
    public final ArrayList n1;
    public float o1;
    public float p1;
    public boolean q1;
    public final wm8 r1;
    public final st s1;
    public int t1;
    public final FrameLayout u1;
    public boolean v1;
    public final wib w1;
    public final byte x1;
    public final boolean y1;
    public boolean z1;

    public an8(e eVar, Context context, int i, boolean z, int i2, boolean z2, yn8 yn8Var, kqb kqbVar) {
        super(1, kqbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.n1 = arrayList;
        this.E1 = 255;
        this.l1 = eVar;
        this.D1 = yn8Var;
        L(pqb.h5);
        this.x1 = i2;
        this.y1 = z2;
        this.w1 = xib.h(gl.w2(null, 2131624212));
        f36 f36Var = new f36((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.p0(i, arrayList);
        } else {
            PremiumPreviewFragment.o0(i, arrayList, false);
            PremiumPreviewFragment.o0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new xn8(40, 2131231222, sc6.M0(2131750794, null), sc6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.n1.size()) {
                if (((xn8) this.n1.get(i3)).a == i2) {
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
            this.n1.add((xn8) this.n1.get(i3));
            i3 = 0;
        }
        xn8 xn8Var = (xn8) this.n1.get(i3);
        this.v0 = false;
        this.w0 = false;
        this.T0 = false;
        dn8 dn8Var = new dn8(pqb.Rk, pqb.Sk, pqb.Tk, -1, null);
        dn8Var.o = 1.1f;
        dn8Var.p = 1.5f;
        dn8Var.q = -0.2f;
        dn8Var.m = true;
        st stVar = new st(this, getContext(), dn8Var, (byte) 22);
        this.s1 = stVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.u1 = frameLayout;
        frameLayout.setContentDescription(sc6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = gl.M(12.0f);
        int o = en2.o(-1, 40);
        int o2 = en2.o(-1, 100);
        imageView.setBackground(pqb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, que.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final an8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                an8 an8Var = this.b;
                switch (b) {
                    case 0:
                        an8Var.dismiss();
                        return;
                    default:
                        an8Var.dismiss();
                        return;
                }
            }
        });
        f36Var.addView(stVar, que.t(-1, -2, 1, 0, 16, 0, 0));
        wm8 wm8Var = new wm8(this, getContext());
        this.r1 = wm8Var;
        wm8Var.setOverScrollMode(2);
        wm8Var.setOffscreenPageLimit(0);
        wm8Var.setAdapter(new ec5(this, (byte) 2));
        this.A1 = i3;
        wm8Var.setCurrentItem(i3);
        f36Var.addView(wm8Var, que.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        f36Var.addView(frameLayout, que.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        zw0 zw0Var = new zw0(getContext(), wm8Var, this.n1.size());
        wm8Var.b(new xm8(this, zw0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(f36Var);
        linearLayout.setOrientation(1);
        int i4 = pqb.V8;
        int i5 = pqb.P9;
        zw0Var.n = i4;
        zw0Var.r = i5;
        if (!z2) {
            linearLayout.addView(zw0Var, que.t(this.n1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        rm8 rm8Var = new rm8(kqbVar, getContext(), true);
        this.m1 = rm8Var;
        rm8Var.w.setOnClickListener(new n73(this, eVar, z2, xn8Var, (byte) 5));
        rm8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final an8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                an8 an8Var = this.b;
                switch (b) {
                    case 0:
                        an8Var.dismiss();
                        return;
                    default:
                        an8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(rm8Var, que.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        nrb.h(pqb.h5, kqbVar, frameLayout2);
        linearLayout.addView(frameLayout2, que.r(-1, 68, 80));
        if (i2 == 40) {
            rm8Var.c(kxa.l2(sc6.M0(2131743535, null)), true, false);
        } else if (pdc.h(i).p()) {
            rm8Var.c(sc6.M0(2131747550, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.O = scrollView;
        ot6.d0(i).q1();
        F0();
        this.U0 = (byte) 83;
        ym8 ym8Var = new ym8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = ym8Var;
        int i6 = this.u0;
        ym8Var.setPadding(i6, this.t0 - 1, i6, 0);
    }

    @Override
    public final boolean D() {
        int i = 0;
        while (true) {
            wm8 wm8Var = this.r1;
            if (i >= wm8Var.getChildCount()) {
                return true;
            }
            zm8 zm8Var = (zm8) wm8Var.getChildAt(i);
            if (zm8Var.a == this.A1) {
                ViewGroup viewGroup = zm8Var.f;
                if (viewGroup instanceof lg0) {
                    return !((lg0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void E0() {
        wm8 wm8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            wm8Var = this.r1;
            if (i4 >= wm8Var.getChildCount()) {
                break;
            }
            zm8 zm8Var = (zm8) wm8Var.getChildAt(i4);
            int i5 = zm8Var.a;
            ViewGroup viewGroup = zm8Var.f;
            if (i5 == this.A1 && (viewGroup instanceof lg0) && ((m2 = ((lg0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (zm8Var.a == this.B1 && (viewGroup instanceof lg0) && ((m = ((lg0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.F1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.C1;
            i6 = Math.min(i6, (int) me4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.C1;
            i6 = Math.min(i6, (int) me4.A(1.0f, f3, this.F1, i3 * f3));
        }
        FrameLayout frameLayout = this.u1;
        frameLayout.setAlpha(1.0f - this.p1);
        if (this.o1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.q1;
        st stVar = this.s1;
        if (z2) {
            i = stVar.getMeasuredWidth();
        } else {
            i = -stVar.getMeasuredWidth();
        }
        stVar.setTranslationX(i * this.p1);
        if (i6 != this.G1) {
            this.G1 = i6;
            for (int i7 = 0; i7 < wm8Var.getChildCount(); i7++) {
                if (!((zm8) wm8Var.getChildAt(i7)).h) {
                    wm8Var.getChildAt(i7).setTranslationY(this.G1);
                }
            }
            stVar.setTranslationY(this.G1);
            frameLayout.setTranslationY(this.G1);
            this.b.invalidate();
            int i8 = this.G1;
            if (this.x1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < gl.M(f)) {
                z = true;
            }
            gl.U3(this.H1, z, 1.0f, true, true);
        }
    }

    public final void F0() {
        boolean z = this.z1;
        rm8 rm8Var = this.m1;
        if (z) {
            rm8Var.f.setText(sc6.M0(2131754938, null));
        } else if (this.y1) {
            byte b = this.x1;
            if (b == 4) {
                rm8Var.f.setText(sc6.M0(2131743506, null));
                rm8Var.setIcon(2131624312);
            } else if (b == 10) {
                rm8Var.f.setText(sc6.M0(2131743507, null));
                rm8Var.setIcon(2131624312);
            } else {
                rm8Var.f.setText(sc6.M0(2131754938, null));
            }
        } else {
            rm8Var.f.setText(PremiumPreviewFragment.q0(this.a, this.D1));
        }
    }

    public final void G0() {
        this.z1 = true;
        rm8 rm8Var = this.m1;
        rm8Var.r = false;
        rm8Var.d(true);
        F0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.m5 && i != ep7.j5) {
            if (i == ep7.i5) {
                boolean p = pdc.h(this.a).p();
                rm8 rm8Var = this.m1;
                if (p) {
                    rm8Var.c(sc6.M0(2131747550, null), false, true);
                    return;
                }
                rm8Var.r = false;
                rm8Var.d(true);
                return;
            }
            return;
        }
        F0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ep7.e().n(this, ep7.m5);
        ep7.f(this.a).n(this, ep7.j5);
        ep7.f(this.a).n(this, ep7.i5);
        ep7.e().k(ep7.k1, 16);
    }

    @Override
    public final boolean j0() {
        wm8 wm8Var = this.r1;
        if (wm8Var.getChildCount() > 0) {
            zm8 zm8Var = (zm8) wm8Var.getChildAt(0);
            ViewGroup viewGroup = zm8Var.f;
            if (viewGroup instanceof nm8) {
                nm8 nm8Var = (nm8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(zm8Var.getMeasuredWidth(), 0.0f);
                nm8Var.setOffset(zm8Var.getMeasuredWidth());
                this.v1 = true;
                ofFloat.addUpdateListener(new ce0(nm8Var, (byte) 11));
                ofFloat.addListener(new xf8((Object) this, (Object) nm8Var, (byte) 1));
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
        ep7.e().b(this, ep7.m5);
        ep7.f(this.a).b(this, ep7.j5);
        ep7.f(this.a).b(this, ep7.i5);
        x10 x10Var = new x10((byte) 5, getContext(), this);
        this.H1 = x10Var;
        nrb.h(pqb.h5, this.J0, x10Var);
        nrb.l(this.H1, 5, pqb.G6, this.J0);
        nrb.l(this.H1, 3, pqb.z8, this.J0);
        x10 x10Var2 = this.H1;
        int i = pqb.y8;
        nrb.l(x10Var2, 1, i, this.J0);
        nrb.b(this.H1, i, this.J0, true);
        this.H1.setCastShadows(true);
        this.H1.setExtraHeight(gl.M(2.0f));
        this.H1.setBackButtonImage(2131231246);
        this.H1.setActionBarMenuOnItemClick(new ym5(this, (byte) 27));
        this.b.addView(this.H1, que.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.H1.getLayoutParams()).topMargin = (-this.t0) - gl.M(2.0f);
        gl.U3(this.H1, false, 1.0f, true, false);
        int i2 = this.A1;
        ArrayList arrayList = this.n1;
        if (((xn8) arrayList.get(i2)).a == 14) {
            this.H1.setTitle(sc6.M0(2131743452, null));
            this.H1.requestLayout();
        } else if (((xn8) arrayList.get(this.A1)).a == 28) {
            this.H1.setTitle(sc6.M0(2131743897, null));
            this.H1.requestLayout();
        } else {
            byte b = ((xn8) arrayList.get(this.A1)).a;
            x10 x10Var3 = this.H1;
            if (b == 40) {
                x10Var3.setTitle(sc6.M0(2131750794, null));
                this.H1.requestLayout();
                return;
            }
            x10Var3.setTitle(sc6.M0(2131751306, null));
            this.H1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ep7.e().k(ep7.j1, 16);
    }

    public an8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public an8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public an8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.yn8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, yn8):void");
    }

    public an8(int i, kqb kqbVar, Context context) {
        this(null, context, pdc.t0, false, i, true, null, kqbVar);
    }
}
