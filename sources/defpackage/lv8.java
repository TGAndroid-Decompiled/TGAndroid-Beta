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
public final class lv8 extends ry0 implements tw7 {
    public static final int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final cv8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final hv8 n1;
    public final k9a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final tsb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final jw8 z1;

    public lv8(e eVar, Context context, int i, boolean z, int i2, boolean z2, jw8 jw8Var, k0c k0cVar) {
        super(1, k0cVar, context, false);
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = 255;
        this.h1 = eVar;
        this.z1 = jw8Var;
        H(p0c.b5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = usb.h(bm.z2(null, 2131624214));
        bm6 bm6Var = new bm6((byte) 12, getContext(), this);
        if (!z && i2 != 35) {
            PremiumPreviewFragment.s0(i, arrayList);
        } else {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new iw8(40, 2131231224, wi6.M0(2131750793, null), wi6.M0(2131750792, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 < this.j1.size()) {
                if (((iw8) this.j1.get(i3)).a == i2) {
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
            this.j1.add((iw8) this.j1.get(i3));
            i3 = 0;
        }
        iw8 iw8Var = (iw8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        ov8 ov8Var = new ov8(p0c.Jk, p0c.Kk, p0c.Lk, -1, null);
        ov8Var.o = 1.1f;
        ov8Var.p = 1.5f;
        ov8Var.q = -0.2f;
        ov8Var.m = true;
        k9a k9aVar = new k9a(this, getContext(), ov8Var, (byte) 23);
        this.o1 = k9aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(wi6.M0(2131751997, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131232110);
        int M = bm.M(12.0f);
        int p = fp2.p(-1, 40);
        int p2 = fp2.p(-1, 100);
        imageView.setBackground(p0c.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, o6f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final lv8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lv8 lv8Var = this.b;
                switch (b) {
                    case 0:
                        lv8Var.dismiss();
                        return;
                    default:
                        lv8Var.dismiss();
                        return;
                }
            }
        });
        bm6Var.addView(k9aVar, o6f.t(-1, -2, 1, 0, 16, 0, 0));
        hv8 hv8Var = new hv8(this, getContext());
        this.n1 = hv8Var;
        hv8Var.setOverScrollMode(2);
        hv8Var.setOffscreenPageLimit(0);
        hv8Var.setAdapter(new ei5(this, (byte) 2));
        this.w1 = i3;
        hv8Var.setCurrentItem(i3);
        bm6Var.addView(hv8Var, o6f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        bm6Var.addView(frameLayout, o6f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        dy0 dy0Var = new dy0(getContext(), hv8Var, this.j1.size());
        hv8Var.b(new iv8(this, dy0Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(bm6Var);
        linearLayout.setOrientation(1);
        int i4 = p0c.P8;
        int i5 = p0c.J9;
        dy0Var.n = i4;
        dy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(dy0Var, o6f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        cv8 cv8Var = new cv8(k0cVar, getContext(), true);
        this.i1 = cv8Var;
        cv8Var.y.setOnClickListener(new u93(this, eVar, z2, iw8Var, (byte) 6));
        cv8Var.r.setOnClickListener(new View.OnClickListener(this) {
            public final lv8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lv8 lv8Var = this.b;
                switch (b) {
                    case 0:
                        lv8Var.dismiss();
                        return;
                    default:
                        lv8Var.dismiss();
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(cv8Var, o6f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        r1c.h(p0c.b5, k0cVar, frameLayout2);
        linearLayout.addView(frameLayout2, o6f.r(-1, 68, 80));
        if (i2 == 40) {
            cv8Var.c(o6b.k2(wi6.M0(2131743365, null)), true, false);
        } else if (znc.h(i).p()) {
            cv8Var.c(wi6.M0(2131747424, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        uz6.e0(i).r1();
        A0();
        this.S0 = (byte) 83;
        jv8 jv8Var = new jv8(this, getContext(), scrollView, getContext().getDrawable(2131231245).mutate());
        this.b = jv8Var;
        int i6 = this.s0;
        jv8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override
    public final boolean A() {
        int i = 0;
        while (true) {
            hv8 hv8Var = this.n1;
            if (i >= hv8Var.getChildCount()) {
                return true;
            }
            kv8 kv8Var = (kv8) hv8Var.getChildAt(i);
            if (kv8Var.a == this.w1) {
                ViewGroup viewGroup = kv8Var.f;
                if (viewGroup instanceof vh0) {
                    return !((vh0) viewGroup).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        boolean z = this.v1;
        cv8 cv8Var = this.i1;
        if (z) {
            cv8Var.n.setText(wi6.M0(2131754938, null));
        } else if (this.u1) {
            byte b = this.t1;
            if (b == 4) {
                cv8Var.n.setText(wi6.M0(2131743336, null));
                cv8Var.setIcon(2131624314);
            } else if (b == 10) {
                cv8Var.n.setText(wi6.M0(2131743337, null));
                cv8Var.setIcon(2131624314);
            } else {
                cv8Var.n.setText(wi6.M0(2131754938, null));
            }
        } else {
            cv8Var.n.setText(PremiumPreviewFragment.t0(this.a, this.z1));
        }
    }

    public final void B0() {
        this.v1 = true;
        cv8 cv8Var = this.i1;
        cv8Var.w = false;
        cv8Var.d(true);
        A0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.r5 && i != xw7.o5) {
            if (i == xw7.n5) {
                boolean p = znc.h(this.a).p();
                cv8 cv8Var = this.i1;
                if (p) {
                    cv8Var.c(wi6.M0(2131747424, null), false, true);
                    return;
                }
                cv8Var.w = false;
                cv8Var.d(true);
                return;
            }
            return;
        }
        A0();
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xw7.e().n(this, xw7.r5);
        xw7.f(this.a).n(this, xw7.o5);
        xw7.f(this.a).n(this, xw7.n5);
        xw7.e().k(xw7.m1, 16);
    }

    @Override
    public final boolean f0() {
        hv8 hv8Var = this.n1;
        if (hv8Var.getChildCount() > 0) {
            kv8 kv8Var = (kv8) hv8Var.getChildAt(0);
            ViewGroup viewGroup = kv8Var.f;
            if (viewGroup instanceof yu8) {
                yu8 yu8Var = (yu8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(kv8Var.getMeasuredWidth(), 0.0f);
                yu8Var.setOffset(kv8Var.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new lf0(yu8Var, (byte) 10));
                ofFloat.addListener(new sa8((Object) this, (Object) yu8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(a73.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xw7.e().b(this, xw7.r5);
        xw7.f(this.a).b(this, xw7.o5);
        xw7.f(this.a).b(this, xw7.n5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        r1c.h(p0c.b5, this.H0, e30Var);
        r1c.l(this.D1, 5, p0c.A6, this.H0);
        r1c.l(this.D1, 3, p0c.t8, this.H0);
        e30 e30Var2 = this.D1;
        int i = p0c.s8;
        r1c.l(e30Var2, 1, i, this.H0);
        r1c.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(2131231248);
        this.D1.setActionBarMenuOnItemClick(new bz5(this, (byte) 27));
        this.b.addView(this.D1, o6f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.X3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((iw8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(wi6.M0(2131743282, null));
            this.D1.requestLayout();
        } else if (((iw8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(wi6.M0(2131743729, null));
            this.D1.requestLayout();
        } else {
            byte b = ((iw8) arrayList.get(this.w1)).a;
            e30 e30Var3 = this.D1;
            if (b == 40) {
                e30Var3.setTitle(wi6.M0(2131750793, null));
                this.D1.requestLayout();
                return;
            }
            e30Var3.setTitle(wi6.M0(2131751305, null));
            this.D1.requestLayout();
        }
    }

    @Override
    public final void show() {
        super.show();
        xw7.e().k(xw7.l1, 16);
    }

    public final void z0() {
        hv8 hv8Var;
        int i;
        float f;
        View m;
        View m2;
        int i2 = -1;
        boolean z = false;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            hv8Var = this.n1;
            if (i4 >= hv8Var.getChildCount()) {
                break;
            }
            kv8 kv8Var = (kv8) hv8Var.getChildAt(i4);
            int i5 = kv8Var.a;
            ViewGroup viewGroup = kv8Var.f;
            if (i5 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i2 = m2.getTop()) < 0)) {
                i2 = 0;
            }
            if (kv8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i3 = m.getTop()) < 0)) {
                i3 = 0;
            }
            i4++;
        }
        int i6 = this.B1;
        if (i2 >= 0) {
            float f2 = 1.0f - this.y1;
            i6 = Math.min(i6, (int) ho4.z(1.0f, f2, i6, i2 * f2));
        }
        if (i3 >= 0) {
            float f3 = this.y1;
            i6 = Math.min(i6, (int) ho4.z(1.0f, f3, this.B1, i3 * f3));
        }
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(1.0f - this.l1);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z2 = this.m1;
        k9a k9aVar = this.o1;
        if (z2) {
            i = k9aVar.getMeasuredWidth();
        } else {
            i = -k9aVar.getMeasuredWidth();
        }
        k9aVar.setTranslationX(i * this.l1);
        if (i6 != this.C1) {
            this.C1 = i6;
            for (int i7 = 0; i7 < hv8Var.getChildCount(); i7++) {
                if (!((kv8) hv8Var.getChildAt(i7)).h) {
                    hv8Var.getChildAt(i7).setTranslationY(this.C1);
                }
            }
            k9aVar.setTranslationY(this.C1);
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
            bm.X3(this.D1, z, 1.0f, true, true);
        }
    }

    public lv8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public lv8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    public lv8(org.telegram.ui.ActionBar.e r11, android.content.Context r12, int r13, boolean r14, int r15, boolean r16, defpackage.jw8 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, boolean, int, boolean, jw8):void");
    }

    public lv8(int i, k0c k0cVar, Context context) {
        this(null, context, znc.t0, false, i, true, null, k0cVar);
    }
}
