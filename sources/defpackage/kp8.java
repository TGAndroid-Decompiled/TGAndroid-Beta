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
public final class kp8 extends yx0 implements gr7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public h20 D1;
    public final e h1;
    public final bp8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final gp8 n1;
    public final rt o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final flb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final hq8 z1;

    public kp8(e eVar, Context context, int i, boolean z, int i2, boolean z2, hq8 hq8Var, vsb vsbVar) {
        super(1, vsbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = hq8Var;
        I(zsb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = glb.h(gl.w2(null, 2131624212));
        f56 f56Var = new f56((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.q0(i, arrayList);
        } else {
            PremiumPreviewFragment.p0(i, arrayList, false);
            PremiumPreviewFragment.p0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new gq8(40, 2131231222, ue6.M0(2131750794, null), ue6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((gq8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((gq8) this.j1.get(i3));
            i3 = 0;
        }
        gq8 gq8Var = (gq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        np8 np8Var = new np8(zsb.Rk, zsb.Sk, zsb.Tk, -1, null);
        np8Var.o = 1.1f;
        np8Var.p = 1.5f;
        np8Var.q = -0.2f;
        np8Var.m = true;
        rt rtVar = new rt(this, getContext(), np8Var, (byte) 22);
        this.o1 = rtVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ue6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = gl.M(12.0f);
        int o = yn2.o(-1, 40);
        int o2 = yn2.o(-1, 100);
        imageView.setBackground(zsb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, rxe.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final kp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kp8 kp8Var = this.b;
                switch (b) {
                    case 0:
                        kp8Var.dismiss();
                        return;
                    default:
                        kp8Var.dismiss();
                        return;
                }
            }
        });
        f56Var.addView(rtVar, rxe.t(-1, -2, 1, 0, 16, 0, 0));
        gp8 gp8Var = new gp8(this, getContext());
        this.n1 = gp8Var;
        gp8Var.setOverScrollMode(2);
        gp8Var.setOffscreenPageLimit(0);
        gp8Var.setAdapter(new ge5(this, (byte) 2));
        this.w1 = i3;
        gp8Var.setCurrentItem(i3);
        f56Var.addView(gp8Var, rxe.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        f56Var.addView(frameLayout, rxe.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        kx0 kx0Var = new kx0(getContext(), gp8Var, this.j1.size());
        gp8Var.b(new hp8(this, kx0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(f56Var);
        linearLayout.setOrientation(1);
        int i4 = zsb.V8;
        int i5 = zsb.P9;
        kx0Var.n = i4;
        kx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(kx0Var, rxe.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        bp8 bp8Var = new bp8(vsbVar, getContext(), true);
        this.i1 = bp8Var;
        bp8Var.w.setOnClickListener(new k83(this, eVar, z2, gq8Var, (byte) 5));
        bp8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final kp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kp8 kp8Var = this.b;
                switch (b) {
                    case 0:
                        kp8Var.dismiss();
                        return;
                    default:
                        kp8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(bp8Var, rxe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        xtb.h(zsb.h5, vsbVar, frameLayout2);
        linearLayout.addView(frameLayout2, rxe.r(-1, 68, 80));
        if (i2 == 40) {
            bp8Var.c(tza.f2(ue6.M0(2131743535, null)), true, false);
        } else if (yfc.h(i).p()) {
            bp8Var.c(ue6.M0(2131747550, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        nv6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        ip8 ip8Var = new ip8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = ip8Var;
        int i6 = this.s0;
        ip8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            gp8 gp8Var = this.n1;
            if (i >= gp8Var.getChildCount()) {
                return true;
            }
            jp8 jp8Var = (jp8) gp8Var.getChildAt(i);
            if (jp8Var.a == this.w1) {
                ViewGroup viewGroup = jp8Var.f;
                if (viewGroup instanceof wg0) {
                    return !((wg0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        bp8 bp8Var = this.i1;
        bp8Var.r = false;
        bp8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != kr7.m5 && i != kr7.j5) {
            if (i == kr7.i5) {
                boolean p = yfc.h(this.a).p();
                bp8 bp8Var = this.i1;
                if (p) {
                    bp8Var.c(ue6.M0(2131747550, null), false, true);
                    return;
                }
                bp8Var.r = false;
                bp8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        kr7.e().n(this, kr7.m5);
        kr7.f(this.a).n(this, kr7.j5);
        kr7.f(this.a).n(this, kr7.i5);
        kr7.e().k(kr7.k1, 16);
    }

    @Override
    public final boolean f0() {
        gp8 gp8Var = this.n1;
        if (gp8Var.getChildCount() > 0) {
            jp8 jp8Var = (jp8) gp8Var.getChildAt(0);
            ViewGroup viewGroup = jp8Var.f;
            if (viewGroup instanceof yo8) {
                yo8 yo8Var = (yo8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jp8Var.getMeasuredWidth(), 0.0f);
                yo8Var.setOffset(jp8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new me0(yo8Var, (byte) 11));
                ofFloat.addListener(new gi8((Object) this, (Object) yo8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kr7.e().b(this, kr7.m5);
        kr7.f(this.a).b(this, kr7.j5);
        kr7.f(this.a).b(this, kr7.i5);
        h20 h20Var = new h20((byte) 4, getContext(), this);
        this.D1 = h20Var;
        xtb.h(zsb.h5, this.H0, h20Var);
        xtb.l(this.D1, 5, zsb.G6, this.H0);
        xtb.l(this.D1, 3, zsb.z8, this.H0);
        h20 h20Var2 = this.D1;
        int i = zsb.y8;
        xtb.l(h20Var2, 1, i, this.H0);
        xtb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(gl.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new dv5(this, (byte) 26));
        this.b.addView(this.D1, rxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - gl.M(2.0f);
        gl.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((gq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ue6.M0(2131743452, null));
            this.D1.requestLayout();
        } else if (((gq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ue6.M0(2131743897, null));
            this.D1.requestLayout();
        } else {
            byte b = ((gq8) arrayList.get(this.w1)).a;
            h20 h20Var3 = this.D1;
            if (b == 40) {
                h20Var3.setTitle(ue6.M0(2131750794, null));
                this.D1.requestLayout();
                return;
            }
            h20Var3.setTitle(ue6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        kr7.e().k(kr7.j1, 16);
    }

    public final void y0() {
        gp8 gp8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            gp8Var = this.n1;
            if (i4 >= gp8Var.getChildCount()) {
                break;
            }
            jp8 jp8Var = (jp8) gp8Var.getChildAt(i4);
            int i5 = jp8Var.a;
            ViewGroup viewGroup = jp8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof wg0) && ((m2 = ((wg0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (jp8Var.a == this.x1 && (viewGroup instanceof wg0) && ((m = ((wg0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) nf4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) nf4.A(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        rt rtVar = this.o1;
        if (z2) {
            i = rtVar.getMeasuredWidth();
        } else {
            i = -rtVar.getMeasuredWidth();
        }
        rtVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < gp8Var.getChildCount(); i7++) {
                if (!((jp8) gp8Var.getChildAt(i7)).h) {
                    gp8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            rtVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < gl.M(f)) {
                z = true;
            }
            gl.U3(this.D1, z, 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        bp8 bp8Var = this.i1;
        if (z) {
            bp8Var.f.setText(ue6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                bp8Var.f.setText(ue6.M0(2131743506, null));
                bp8Var.setIcon(2131624312);
            } else if (b == 10) {
                bp8Var.f.setText(ue6.M0(2131743507, null));
                bp8Var.setIcon(2131624312);
            } else {
                bp8Var.f.setText(ue6.M0(2131754938, null));
            }
        } else {
            bp8Var.f.setText(PremiumPreviewFragment.r0(this.a, this.z1));
        }
    }

    public kp8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public kp8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public kp8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.hq8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, hq8):void");
    }

    public kp8(int i, vsb vsbVar, Context context) {
        this(null, context, yfc.t0, false, i, true, null, vsbVar);
    }
}
