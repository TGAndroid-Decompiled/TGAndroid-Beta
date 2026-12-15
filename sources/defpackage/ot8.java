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
public final class ot8 extends vy0 implements kv7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final ft8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final kt8 n1;
    public final j7a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final aqb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final lu8 z1;

    public ot8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lu8 lu8Var, rxb rxbVar) {
        super(1, rxbVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = lu8Var;
        I(vxb.b5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = bqb.h(bm.y2(null, 2131624213));
        q86 q86Var = new q86((byte) 13, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.s0(i, arrayList);
        } else {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ku8(40, 2131231222, fi6.M0(2131750796, null), fi6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((ku8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((ku8) this.j1.get(i3));
            i3 = 0;
        }
        ku8 ku8Var = (ku8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        rt8 rt8Var = new rt8(vxb.Jk, vxb.Kk, vxb.Lk, -1, null);
        rt8Var.o = 1.1f;
        rt8Var.p = 1.5f;
        rt8Var.q = -0.2f;
        rt8Var.m = true;
        j7a j7aVar = new j7a(this, getContext(), rt8Var, (byte) 23);
        this.o1 = j7aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(fi6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232106);
        int M = bm.M(12.0f);
        int o = hp2.o(-1, 40);
        int o2 = hp2.o(-1, 100);
        imageView.setBackground(vxb.g0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, x2f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ot8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ot8 ot8Var = this.b;
                switch (b) {
                    case 0:
                        ot8Var.dismiss();
                        return;
                    default:
                        ot8Var.dismiss();
                        return;
                }
            }
        });
        q86Var.addView(j7aVar, x2f.t(-1, -2, 1, 0, 16, 0, 0));
        kt8 kt8Var = new kt8(this, getContext());
        this.n1 = kt8Var;
        kt8Var.setOverScrollMode(2);
        kt8Var.setOffscreenPageLimit(0);
        kt8Var.setAdapter(new oh5(this, (byte) 2));
        this.w1 = i3;
        kt8Var.setCurrentItem(i3);
        q86Var.addView(kt8Var, x2f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        q86Var.addView(frameLayout, x2f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), kt8Var, this.j1.size());
        kt8Var.b(new lt8(this, hy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(q86Var);
        linearLayout.setOrientation(1);
        int i4 = vxb.P8;
        int i5 = vxb.J9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, x2f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        ft8 ft8Var = new ft8(rxbVar, getContext(), true);
        this.i1 = ft8Var;
        ft8Var.w.setOnClickListener(new z93(this, eVar, z2, ku8Var, (byte) 6));
        ft8Var.h.setOnClickListener(new View.OnClickListener(this) {
            public final ot8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ot8 ot8Var = this.b;
                switch (b) {
                    case 0:
                        ot8Var.dismiss();
                        return;
                    default:
                        ot8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(ft8Var, x2f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        xyb.h(vxb.b5, rxbVar, frameLayout2);
        linearLayout.addView(frameLayout2, x2f.r(-1, 68, 80));
        if (i2 == 40) {
            ft8Var.c(p4b.g2(fi6.M0(2131743446, null)), true, false);
        } else if (wkc.h(i).p()) {
            ft8Var.c(fi6.M0(2131747473, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        my6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        mt8 mt8Var = new mt8(this, getContext(), scrollView, getContext().getDrawable(2131231243).mutate());
        this.b = mt8Var;
        int i6 = this.s0;
        mt8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            kt8 kt8Var = this.n1;
            if (i >= kt8Var.getChildCount()) {
                return true;
            }
            nt8 nt8Var = (nt8) kt8Var.getChildAt(i);
            if (nt8Var.a == this.w1) {
                ViewGroup viewGroup = nt8Var.f;
                if (viewGroup instanceof vh0) {
                    return !((vh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        ft8 ft8Var = this.i1;
        ft8Var.r = false;
        ft8Var.d(true);
        z0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.o5 && i != ov7.l5) {
            if (i == ov7.k5) {
                boolean p = wkc.h(this.a).p();
                ft8 ft8Var = this.i1;
                if (p) {
                    ft8Var.c(fi6.M0(2131747473, null), false, true);
                    return;
                }
                ft8Var.r = false;
                ft8Var.d(true);
                return;
            }
            return;
        }
        z0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ov7.e().n(this, ov7.o5);
        ov7.f(this.a).n(this, ov7.l5);
        ov7.f(this.a).n(this, ov7.k5);
        ov7.e().k(ov7.m1, 16);
    }

    @Override
    public final boolean f0() {
        kt8 kt8Var = this.n1;
        if (kt8Var.getChildCount() > 0) {
            nt8 nt8Var = (nt8) kt8Var.getChildAt(0);
            ViewGroup viewGroup = nt8Var.f;
            if (viewGroup instanceof ct8) {
                ct8 ct8Var = (ct8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nt8Var.getMeasuredWidth(), 0.0f);
                ct8Var.setOffset(nt8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new lf0(ct8Var, (byte) 11));
                ofFloat.addListener(new w88((Object) this, (Object) ct8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ov7.e().b(this, ov7.o5);
        ov7.f(this.a).b(this, ov7.l5);
        ov7.f(this.a).b(this, ov7.k5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        xyb.h(vxb.b5, this.H0, e30Var);
        xyb.l(this.D1, 5, vxb.A6, this.H0);
        xyb.l(this.D1, 3, vxb.t8, this.H0);
        e30 e30Var2 = this.D1;
        int i = vxb.s8;
        xyb.l(e30Var2, 1, i, this.H0);
        xyb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(2131231246);
        this.D1.setActionBarMenuOnItemClick(new ly5(this, (byte) 26));
        this.b.addView(this.D1, x2f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((ku8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(fi6.M0(2131743363, null));
            this.D1.requestLayout();
        } else if (((ku8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(fi6.M0(2131743808, null));
            this.D1.requestLayout();
        } else {
            byte b = ((ku8) arrayList.get(this.w1)).a;
            e30 e30Var3 = this.D1;
            if (b == 40) {
                e30Var3.setTitle(fi6.M0(2131750796, null));
                this.D1.requestLayout();
                return;
            }
            e30Var3.setTitle(fi6.M0(2131751308, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        ov7.e().k(ov7.l1, 16);
    }

    public final void y0() {
        kt8 kt8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            kt8Var = this.n1;
            if (i4 >= kt8Var.getChildCount()) {
                break;
            }
            nt8 nt8Var = (nt8) kt8Var.getChildAt(i4);
            int i5 = nt8Var.a;
            ViewGroup viewGroup = nt8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (nt8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) go4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) go4.z(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        j7a j7aVar = this.o1;
        if (z2) {
            i = j7aVar.getMeasuredWidth();
        } else {
            i = -j7aVar.getMeasuredWidth();
        }
        j7aVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < kt8Var.getChildCount(); i7++) {
                if (!((nt8) kt8Var.getChildAt(i7)).h) {
                    kt8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            j7aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            int i8 = this.C1;
            if (this.t1 == 40) {
                f = 5.0f;
            } else {
                f = 30.0f;
            }
            if (i8 < bm.M(f)) {
                z = true;
            }
            bm.W3(this.D1, z, 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        ft8 ft8Var = this.i1;
        if (z) {
            ft8Var.f.setText(fi6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                ft8Var.f.setText(fi6.M0(2131743417, null));
                ft8Var.setIcon(2131624313);
            } else if (b == 10) {
                ft8Var.f.setText(fi6.M0(2131743418, null));
                ft8Var.setIcon(2131624313);
            } else {
                ft8Var.f.setText(fi6.M0(2131754938, null));
            }
        } else {
            ft8Var.f.setText(PremiumPreviewFragment.t0(this.a, this.z1));
        }
    }

    public ot8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public ot8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public ot8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.lu8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, lu8):void");
    }

    public ot8(int i, rxb rxbVar, Context context) {
        this(null, context, wkc.t0, false, i, true, null, rxbVar);
    }
}
