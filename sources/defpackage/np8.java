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
public final class np8 extends yx0 implements jr7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public h20 D1;
    public final e h1;
    public final ep8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final jp8 n1;
    public final rt o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final ilb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final kq8 z1;

    public np8(e eVar, Context context, int i, boolean z, int i2, boolean z2, kq8 kq8Var, ysb ysbVar) {
        super(1, ysbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = kq8Var;
        I(ctb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = jlb.h(gl.w2(null, 2131624212));
        g56 g56Var = new g56((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.q0(i, arrayList);
        } else {
            PremiumPreviewFragment.p0(i, arrayList, false);
            PremiumPreviewFragment.p0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new jq8(40, 2131231222, ve6.M0(2131750794, null), ve6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((jq8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((jq8) this.j1.get(i3));
            i3 = 0;
        }
        jq8 jq8Var = (jq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        qp8 qp8Var = new qp8(ctb.Rk, ctb.Sk, ctb.Tk, -1, null);
        qp8Var.o = 1.1f;
        qp8Var.p = 1.5f;
        qp8Var.q = -0.2f;
        qp8Var.m = true;
        rt rtVar = new rt(this, getContext(), qp8Var, (byte) 22);
        this.o1 = rtVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ve6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = gl.M(12.0f);
        int o = yn2.o(-1, 40);
        int o2 = yn2.o(-1, 100);
        imageView.setBackground(ctb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, uxe.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final np8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                np8 np8Var = this.b;
                switch (b) {
                    case 0:
                        np8Var.dismiss();
                        return;
                    default:
                        np8Var.dismiss();
                        return;
                }
            }
        });
        g56Var.addView(rtVar, uxe.t(-1, -2, 1, 0, 16, 0, 0));
        jp8 jp8Var = new jp8(this, getContext());
        this.n1 = jp8Var;
        jp8Var.setOverScrollMode(2);
        jp8Var.setOffscreenPageLimit(0);
        jp8Var.setAdapter(new he5(this, (byte) 2));
        this.w1 = i3;
        jp8Var.setCurrentItem(i3);
        g56Var.addView(jp8Var, uxe.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        g56Var.addView(frameLayout, uxe.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        kx0 kx0Var = new kx0(getContext(), jp8Var, this.j1.size());
        jp8Var.b(new kp8(this, kx0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(g56Var);
        linearLayout.setOrientation(1);
        int i4 = ctb.V8;
        int i5 = ctb.P9;
        kx0Var.n = i4;
        kx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(kx0Var, uxe.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        ep8 ep8Var = new ep8(ysbVar, getContext(), true);
        this.i1 = ep8Var;
        ep8Var.w.setOnClickListener(new k83(this, eVar, z2, jq8Var, (byte) 5));
        ep8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final np8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                np8 np8Var = this.b;
                switch (b) {
                    case 0:
                        np8Var.dismiss();
                        return;
                    default:
                        np8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(ep8Var, uxe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        aub.h(ctb.h5, ysbVar, frameLayout2);
        linearLayout.addView(frameLayout2, uxe.r(-1, 68, 80));
        if (i2 == 40) {
            ep8Var.c(wza.f2(ve6.M0(2131743535, null)), true, false);
        } else if (bgc.h(i).p()) {
            ep8Var.c(ve6.M0(2131747550, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        ov6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        lp8 lp8Var = new lp8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = lp8Var;
        int i6 = this.s0;
        lp8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            jp8 jp8Var = this.n1;
            if (i >= jp8Var.getChildCount()) {
                return true;
            }
            mp8 mp8Var = (mp8) jp8Var.getChildAt(i);
            if (mp8Var.a == this.w1) {
                ViewGroup viewGroup = mp8Var.f;
                if (viewGroup instanceof wg0) {
                    return !((wg0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        ep8 ep8Var = this.i1;
        ep8Var.r = false;
        ep8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != nr7.m5 && i != nr7.j5) {
            if (i == nr7.i5) {
                boolean p = bgc.h(this.a).p();
                ep8 ep8Var = this.i1;
                if (p) {
                    ep8Var.c(ve6.M0(2131747550, null), false, true);
                    return;
                }
                ep8Var.r = false;
                ep8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        nr7.e().n(this, nr7.m5);
        nr7.f(this.a).n(this, nr7.j5);
        nr7.f(this.a).n(this, nr7.i5);
        nr7.e().k(nr7.k1, 16);
    }

    @Override
    public final boolean f0() {
        jp8 jp8Var = this.n1;
        if (jp8Var.getChildCount() > 0) {
            mp8 mp8Var = (mp8) jp8Var.getChildAt(0);
            ViewGroup viewGroup = mp8Var.f;
            if (viewGroup instanceof bp8) {
                bp8 bp8Var = (bp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(mp8Var.getMeasuredWidth(), 0.0f);
                bp8Var.setOffset(mp8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new me0(bp8Var, (byte) 11));
                ofFloat.addListener(new ji8((Object) this, (Object) bp8Var, (byte) 1));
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
        nr7.e().b(this, nr7.m5);
        nr7.f(this.a).b(this, nr7.j5);
        nr7.f(this.a).b(this, nr7.i5);
        h20 h20Var = new h20((byte) 4, getContext(), this);
        this.D1 = h20Var;
        aub.h(ctb.h5, this.H0, h20Var);
        aub.l(this.D1, 5, ctb.G6, this.H0);
        aub.l(this.D1, 3, ctb.z8, this.H0);
        h20 h20Var2 = this.D1;
        int i = ctb.y8;
        aub.l(h20Var2, 1, i, this.H0);
        aub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(gl.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new ev5(this, (byte) 26));
        this.b.addView(this.D1, uxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - gl.M(2.0f);
        gl.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((jq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ve6.M0(2131743452, null));
            this.D1.requestLayout();
        } else if (((jq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ve6.M0(2131743897, null));
            this.D1.requestLayout();
        } else {
            byte b = ((jq8) arrayList.get(this.w1)).a;
            h20 h20Var3 = this.D1;
            if (b == 40) {
                h20Var3.setTitle(ve6.M0(2131750794, null));
                this.D1.requestLayout();
                return;
            }
            h20Var3.setTitle(ve6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        nr7.e().k(nr7.j1, 16);
    }

    public final void y0() {
        jp8 jp8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            jp8Var = this.n1;
            if (i4 >= jp8Var.getChildCount()) {
                break;
            }
            mp8 mp8Var = (mp8) jp8Var.getChildAt(i4);
            int i5 = mp8Var.a;
            ViewGroup viewGroup = mp8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof wg0) && ((m2 = ((wg0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (mp8Var.a == this.x1 && (viewGroup instanceof wg0) && ((m = ((wg0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) of4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) of4.A(1.0f, f3, this.B1, i3 * f3));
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
            for (int i7 = 0; i7 < jp8Var.getChildCount(); i7++) {
                if (!((mp8) jp8Var.getChildAt(i7)).h) {
                    jp8Var.getChildAt(i7).setTranslationY(this.C1);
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
        ep8 ep8Var = this.i1;
        if (z) {
            ep8Var.f.setText(ve6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                ep8Var.f.setText(ve6.M0(2131743506, null));
                ep8Var.setIcon(2131624312);
            } else if (b == 10) {
                ep8Var.f.setText(ve6.M0(2131743507, null));
                ep8Var.setIcon(2131624312);
            } else {
                ep8Var.f.setText(ve6.M0(2131754938, null));
            }
        } else {
            ep8Var.f.setText(PremiumPreviewFragment.r0(this.a, this.z1));
        }
    }

    public np8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public np8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public np8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.kq8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, kq8):void");
    }

    public np8(int i, ysb ysbVar, Context context) {
        this(null, context, bgc.t0, false, i, true, null, ysbVar);
    }
}
