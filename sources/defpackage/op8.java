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
public final class op8 extends yx0 implements kr7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public h20 D1;
    public final e h1;
    public final fp8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final kp8 n1;
    public final rt o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final jlb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final lq8 z1;

    public op8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lq8 lq8Var, atb atbVar) {
        super(1, atbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = lq8Var;
        I(etb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = klb.h(gl.w2(null, 2131624212));
        f56 f56Var = new f56((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.r0(i, arrayList);
        } else {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new kq8(40, 2131231222, ue6.M0(2131750794, null), ue6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((kq8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((kq8) this.j1.get(i3));
            i3 = 0;
        }
        kq8 kq8Var = (kq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        rp8 rp8Var = new rp8(etb.Rk, etb.Sk, etb.Tk, -1, null);
        rp8Var.o = 1.1f;
        rp8Var.p = 1.5f;
        rp8Var.q = -0.2f;
        rp8Var.m = true;
        rt rtVar = new rt(this, getContext(), rp8Var, (byte) 22);
        this.o1 = rtVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ue6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = gl.M(12.0f);
        int o = yn2.o(-1, 40);
        int o2 = yn2.o(-1, 100);
        imageView.setBackground(etb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, vxe.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final op8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                op8 op8Var = this.b;
                switch (b) {
                    case 0:
                        op8Var.dismiss();
                        return;
                    default:
                        op8Var.dismiss();
                        return;
                }
            }
        });
        f56Var.addView(rtVar, vxe.t(-1, -2, 1, 0, 16, 0, 0));
        kp8 kp8Var = new kp8(this, getContext());
        this.n1 = kp8Var;
        kp8Var.setOverScrollMode(2);
        kp8Var.setOffscreenPageLimit(0);
        kp8Var.setAdapter(new ge5(this, (byte) 2));
        this.w1 = i3;
        kp8Var.setCurrentItem(i3);
        f56Var.addView(kp8Var, vxe.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        f56Var.addView(frameLayout, vxe.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        kx0 kx0Var = new kx0(getContext(), kp8Var, this.j1.size());
        kp8Var.b(new lp8(this, kx0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(f56Var);
        linearLayout.setOrientation(1);
        int i4 = etb.V8;
        int i5 = etb.P9;
        kx0Var.n = i4;
        kx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(kx0Var, vxe.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        fp8 fp8Var = new fp8(atbVar, getContext(), true);
        this.i1 = fp8Var;
        fp8Var.w.setOnClickListener(new k83(this, eVar, z2, kq8Var, (byte) 5));
        fp8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final op8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                op8 op8Var = this.b;
                switch (b) {
                    case 0:
                        op8Var.dismiss();
                        return;
                    default:
                        op8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(fp8Var, vxe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        cub.h(etb.h5, atbVar, frameLayout2);
        linearLayout.addView(frameLayout2, vxe.r(-1, 68, 80));
        if (i2 == 40) {
            fp8Var.c(xza.f2(ue6.M0(2131743530, null)), true, false);
        } else if (dgc.h(i).p()) {
            fp8Var.c(ue6.M0(2131747545, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        nv6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        mp8 mp8Var = new mp8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = mp8Var;
        int i6 = this.s0;
        mp8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            kp8 kp8Var = this.n1;
            if (i >= kp8Var.getChildCount()) {
                return true;
            }
            np8 np8Var = (np8) kp8Var.getChildAt(i);
            if (np8Var.a == this.w1) {
                ViewGroup viewGroup = np8Var.f;
                if (viewGroup instanceof wg0) {
                    return !((wg0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        fp8 fp8Var = this.i1;
        fp8Var.r = false;
        fp8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.m5 && i != or7.j5) {
            if (i == or7.i5) {
                boolean p = dgc.h(this.a).p();
                fp8 fp8Var = this.i1;
                if (p) {
                    fp8Var.c(ue6.M0(2131747545, null), false, true);
                    return;
                }
                fp8Var.r = false;
                fp8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        or7.e().n(this, or7.m5);
        or7.f(this.a).n(this, or7.j5);
        or7.f(this.a).n(this, or7.i5);
        or7.e().k(or7.k1, 16);
    }

    @Override
    public final boolean f0() {
        kp8 kp8Var = this.n1;
        if (kp8Var.getChildCount() > 0) {
            np8 np8Var = (np8) kp8Var.getChildAt(0);
            ViewGroup viewGroup = np8Var.f;
            if (viewGroup instanceof cp8) {
                cp8 cp8Var = (cp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(np8Var.getMeasuredWidth(), 0.0f);
                cp8Var.setOffset(np8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new me0(cp8Var, (byte) 11));
                ofFloat.addListener(new ki8((Object) this, (Object) cp8Var, (byte) 1));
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
        or7.e().b(this, or7.m5);
        or7.f(this.a).b(this, or7.j5);
        or7.f(this.a).b(this, or7.i5);
        h20 h20Var = new h20((byte) 4, getContext(), this);
        this.D1 = h20Var;
        cub.h(etb.h5, this.H0, h20Var);
        cub.l(this.D1, 5, etb.G6, this.H0);
        cub.l(this.D1, 3, etb.z8, this.H0);
        h20 h20Var2 = this.D1;
        int i = etb.y8;
        cub.l(h20Var2, 1, i, this.H0);
        cub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(gl.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new dv5(this, (byte) 26));
        this.b.addView(this.D1, vxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - gl.M(2.0f);
        gl.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((kq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ue6.M0(2131743447, null));
            this.D1.requestLayout();
        } else if (((kq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ue6.M0(2131743892, null));
            this.D1.requestLayout();
        } else {
            byte b = ((kq8) arrayList.get(this.w1)).a;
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
        or7.e().k(or7.j1, 16);
    }

    public final void y0() {
        kp8 kp8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            kp8Var = this.n1;
            if (i4 >= kp8Var.getChildCount()) {
                break;
            }
            np8 np8Var = (np8) kp8Var.getChildAt(i4);
            int i5 = np8Var.a;
            ViewGroup viewGroup = np8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof wg0) && ((m2 = ((wg0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (np8Var.a == this.x1 && (viewGroup instanceof wg0) && ((m = ((wg0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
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
            for (int i7 = 0; i7 < kp8Var.getChildCount(); i7++) {
                if (!((np8) kp8Var.getChildAt(i7)).h) {
                    kp8Var.getChildAt(i7).setTranslationY(this.C1);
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
        fp8 fp8Var = this.i1;
        if (z) {
            fp8Var.f.setText(ue6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                fp8Var.f.setText(ue6.M0(2131743501, null));
                fp8Var.setIcon(2131624312);
            } else if (b == 10) {
                fp8Var.f.setText(ue6.M0(2131743502, null));
                fp8Var.setIcon(2131624312);
            } else {
                fp8Var.f.setText(ue6.M0(2131754938, null));
            }
        } else {
            fp8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
        }
    }

    public op8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public op8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public op8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.lq8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, lq8):void");
    }

    public op8(int i, atb atbVar, Context context) {
        this(null, context, dgc.t0, false, i, true, null, atbVar);
    }
}
