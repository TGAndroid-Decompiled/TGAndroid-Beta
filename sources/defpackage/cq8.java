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
public final class cq8 extends ky0 implements zr7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public u20 D1;
    public final e h1;
    public final tp8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final yp8 n1;
    public final eu o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final bmb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final zq8 z1;

    public cq8(e eVar, Context context, int i, boolean z, int i2, boolean z2, zq8 zq8Var, rtb rtbVar) {
        super(1, rtbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = zq8Var;
        I(wtb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = cmb.h(ol.w2(null, 2131624212));
        z56 z56Var = new z56((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.r0(i, arrayList);
        } else {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new yq8(40, 2131231222, of6.M0(2131750794, null), of6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((yq8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((yq8) this.j1.get(i3));
            i3 = 0;
        }
        yq8 yq8Var = (yq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        fq8 fq8Var = new fq8(wtb.Rk, wtb.Sk, wtb.Tk, -1, null);
        fq8Var.o = 1.1f;
        fq8Var.p = 1.5f;
        fq8Var.q = -0.2f;
        fq8Var.m = true;
        eu euVar = new eu(this, getContext(), fq8Var, (byte) 22);
        this.o1 = euVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(of6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232104);
        int M = ol.M(12.0f);
        int o = lo2.o(-1, 40);
        int o2 = lo2.o(-1, 100);
        imageView.setBackground(wtb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, sye.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final cq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cq8 cq8Var = this.b;
                switch (b) {
                    case 0:
                        cq8Var.dismiss();
                        return;
                    default:
                        cq8Var.dismiss();
                        return;
                }
            }
        });
        z56Var.addView(euVar, sye.t(-1, -2, 1, 0, 16, 0, 0));
        yp8 yp8Var = new yp8(this, getContext());
        this.n1 = yp8Var;
        yp8Var.setOverScrollMode(2);
        yp8Var.setOffscreenPageLimit(0);
        yp8Var.setAdapter(new af5(this, (byte) 2));
        this.w1 = i3;
        yp8Var.setCurrentItem(i3);
        z56Var.addView(yp8Var, sye.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        z56Var.addView(frameLayout, sye.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        wx0 wx0Var = new wx0(getContext(), yp8Var, this.j1.size());
        yp8Var.b(new zp8(this, wx0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(z56Var);
        linearLayout.setOrientation(1);
        int i4 = wtb.V8;
        int i5 = wtb.P9;
        wx0Var.n = i4;
        wx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(wx0Var, sye.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        tp8 tp8Var = new tp8(rtbVar, getContext(), true);
        this.i1 = tp8Var;
        tp8Var.w.setOnClickListener(new d93(this, eVar, z2, yq8Var, (byte) 5));
        tp8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final cq8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cq8 cq8Var = this.b;
                switch (b) {
                    case 0:
                        cq8Var.dismiss();
                        return;
                    default:
                        cq8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(tp8Var, sye.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        uub.h(wtb.h5, rtbVar, frameLayout2);
        linearLayout.addView(frameLayout2, sye.r(-1, 68, 80));
        if (i2 == 40) {
            tp8Var.c(p0b.f2(of6.M0(2131743529, null)), true, false);
        } else if (xgc.h(i).p()) {
            tp8Var.c(of6.M0(2131747545, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        gw6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        aq8 aq8Var = new aq8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = aq8Var;
        int i6 = this.s0;
        aq8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    public final void A0() {
        this.v1 = true;
        tp8 tp8Var = this.i1;
        tp8Var.r = false;
        tp8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.m5 && i != ds7.j5) {
            if (i == ds7.i5) {
                boolean p = xgc.h(this.a).p();
                tp8 tp8Var = this.i1;
                if (p) {
                    tp8Var.c(of6.M0(2131747545, null), false, true);
                    return;
                }
                tp8Var.r = false;
                tp8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ds7.e().n(this, ds7.m5);
        ds7.f(this.a).n(this, ds7.j5);
        ds7.f(this.a).n(this, ds7.i5);
        ds7.e().k(ds7.k1, 16);
    }

    @Override
    public final boolean f0() {
        yp8 yp8Var = this.n1;
        if (yp8Var.getChildCount() > 0) {
            bq8 bq8Var = (bq8) yp8Var.getChildAt(0);
            ViewGroup viewGroup = bq8Var.f;
            if (viewGroup instanceof qp8) {
                qp8 qp8Var = (qp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(bq8Var.getMeasuredWidth(), 0.0f);
                qp8Var.setOffset(bq8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new ze0(qp8Var, (byte) 11));
                ofFloat.addListener(new zi8((Object) this, (Object) qp8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ds7.e().b(this, ds7.m5);
        ds7.f(this.a).b(this, ds7.j5);
        ds7.f(this.a).b(this, ds7.i5);
        u20 u20Var = new u20((byte) 4, getContext(), this);
        this.D1 = u20Var;
        uub.h(wtb.h5, this.H0, u20Var);
        uub.l(this.D1, 5, wtb.G6, this.H0);
        uub.l(this.D1, 3, wtb.z8, this.H0);
        u20 u20Var2 = this.D1;
        int i = wtb.y8;
        uub.l(u20Var2, 1, i, this.H0);
        uub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(ol.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new xv5(this, (byte) 26));
        this.b.addView(this.D1, sye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - ol.M(2.0f);
        ol.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((yq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(of6.M0(2131743446, null));
            this.D1.requestLayout();
        } else if (((yq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(of6.M0(2131743891, null));
            this.D1.requestLayout();
        } else {
            byte b = ((yq8) arrayList.get(this.w1)).a;
            u20 u20Var3 = this.D1;
            if (b == 40) {
                u20Var3.setTitle(of6.M0(2131750794, null));
                this.D1.requestLayout();
                return;
            }
            u20Var3.setTitle(of6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ds7.e().k(ds7.j1, 16);
    }

    public final void y0() {
        yp8 yp8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            yp8Var = this.n1;
            if (i4 >= yp8Var.getChildCount()) {
                break;
            }
            bq8 bq8Var = (bq8) yp8Var.getChildAt(i4);
            int i5 = bq8Var.a;
            ViewGroup viewGroup = bq8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof jh0) && ((m2 = ((jh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (bq8Var.a == this.x1 && (viewGroup instanceof jh0) && ((m = ((jh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) ig4.A(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) ig4.A(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        eu euVar = this.o1;
        if (z2) {
            i = euVar.getMeasuredWidth();
        } else {
            i = -euVar.getMeasuredWidth();
        }
        euVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < yp8Var.getChildCount(); i7++) {
                if (!((bq8) yp8Var.getChildAt(i7)).h) {
                    yp8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            euVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < ol.M(f)) {
                z = true;
            }
            ol.U3(this.D1, z, 1.0f, true, true);
        }
    }

    @Override
    public final boolean z() {
        int i = 0;
        while (true) {
            yp8 yp8Var = this.n1;
            if (i >= yp8Var.getChildCount()) {
                return true;
            }
            bq8 bq8Var = (bq8) yp8Var.getChildAt(i);
            if (bq8Var.a == this.w1) {
                ViewGroup viewGroup = bq8Var.f;
                if (viewGroup instanceof jh0) {
                    return !((jh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        boolean z = this.v1;
        tp8 tp8Var = this.i1;
        if (z) {
            tp8Var.f.setText(of6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                tp8Var.f.setText(of6.M0(2131743500, null));
                tp8Var.setIcon(2131624312);
            } else if (b == 10) {
                tp8Var.f.setText(of6.M0(2131743501, null));
                tp8Var.setIcon(2131624312);
            } else {
                tp8Var.f.setText(of6.M0(2131754938, null));
            }
        } else {
            tp8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
        }
    }

    public cq8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public cq8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public cq8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.zq8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, zq8):void");
    }

    public cq8(int i, rtb rtbVar, Context context) {
        this(null, context, xgc.t0, false, i, true, null, rtbVar);
    }
}
