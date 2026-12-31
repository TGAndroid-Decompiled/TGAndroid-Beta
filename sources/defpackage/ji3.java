package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public abstract class ji3 extends FrameLayout implements ss7, ka4 {
    public final m03 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final fi3 I;
    public float I0;
    public final fi3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final bc1 M;
    public float M0;
    public wj5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final gk4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final ad3 V;
    public final l86 W;
    public final zn0 a;
    public final xo a0;
    public final int b;
    public final d6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final ei3 d;
    public final ImageView d0;
    public int e;
    public final cn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final ci3 h;
    public float h0;
    public final jl3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public f79 n;
    public ValueAnimator n0;
    public hi3 o0;
    public boolean p0;
    public boolean q0;
    public final ci3 r;
    public float r0;
    public final t8b s;
    public int s0;
    public ii3 t0;
    public a u0;
    public uw0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public ji3(Context context, jl3 jl3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new zn0(1, this, t43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        bk3 bk3Var = (bk3) this;
        fi3 fi3Var = new fi3(bk3Var, false);
        this.I = fi3Var;
        fi3 fi3Var2 = new fi3(bk3Var, true);
        this.J = fi3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        bc1 bc1Var = new bc1(this);
        this.M = bc1Var;
        this.R = -1.0f;
        this.S = -1;
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = -1.0f;
        this.p0 = true;
        this.x0 = 1.0f;
        this.y0 = 0.95f;
        this.z0 = 0.9f;
        this.A0 = new m03((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        gk4 gk4Var = new gk4(this);
        this.P0 = gk4Var;
        this.b = i2;
        this.f = i;
        this.i0 = jl3Var;
        this.w0 = pm.M(68.0f);
        this.s = gg7.w1(i).S1();
        ci3 ci3Var = new ci3(bk3Var, context, (byte) 0);
        this.h = ci3Var;
        ci3Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        ci3Var.setClipToPadding(false);
        ci3Var.setClipChildren(false);
        bc1Var.h = new zh3(bk3Var, (byte) 0);
        ud udVar = new ud(bk3Var, (byte) 26);
        bc1Var.l = true;
        bc1Var.j = udVar;
        ci3Var.l(new qo2(bk3Var, (byte) 7));
        ad3 ad3Var = new ad3();
        this.V = ad3Var;
        ad3Var.C = false;
        ad3Var.n(150L);
        ad3Var.m = false;
        ci3Var.setItemAnimator(ad3Var);
        l86 l86Var = new l86(0, false);
        this.W = l86Var;
        ci3Var.setLayoutManager(l86Var);
        ci3Var.setOnItemClickListener(new t(bk3Var, (byte) 21));
        ci3Var.setOnItemLongClickListener(new mm2(bk3Var, (byte) 23));
        ci3Var.setAdapter(fi3Var);
        addView(ci3Var, g2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        xo xoVar = new xo(getContext(), true, true, false);
        this.a0 = xoVar;
        xoVar.setGravity(3);
        xoVar.setTextColor(getTextLogoColor());
        xoVar.setTypeface(pm.o());
        xoVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        if (!pm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        xoVar.setTextSize(pm.M(f));
        xoVar.setImportantForAccessibility(1);
        xoVar.setFocusableInTouchMode(true);
        addView(xoVar, g2i.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(rf6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, g2i.c(22.0f, 90));
        cn cnVar = new cn(pm.M(26.0f), null);
        this.e0 = cnVar;
        cnVar.a = true;
        cnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cnVar);
        addView(imageView2, g2i.c(40.0f, 40));
        d6 d6Var = new d6(bk3Var, context, gk4Var);
        this.b0 = d6Var;
        addView(d6Var, g2i.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        ci3 ci3Var2 = new ci3(bk3Var, getContext(), (byte) 1);
        this.r = ci3Var2;
        getContext();
        ci3Var2.setLayoutManager(new l86(0, false));
        ci3Var2.i(new di3((byte) 0));
        ?? ad3Var2 = new ad3();
        this.d = ad3Var2;
        ad3Var2.C = false;
        ad3Var2.m = false;
        ci3Var2.setItemAnimator(ad3Var2);
        ci3Var2.setAdapter(fi3Var2);
        ci3Var2.setClipChildren(false);
        addView(ci3Var2, g2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(ave.u8);
        }
        return f(ave.J8);
    }

    private int getTextLogoColor() {
        return f(ave.Pl);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.R = 1.0f - pm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        if (f == 1.0f) {
            i = 2;
        } else if (f != 0.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                pm.h3(new xh3(this, (byte) 0));
            }
            int i2 = this.S;
            ci3 ci3Var = this.r;
            ci3 ci3Var2 = this.h;
            if (i2 == 0) {
                pm.e0(ci3Var2, new un0((byte) 7));
                ci3Var.setVisibility(4);
                ci3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.Q0) {
                    this.Q0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.U;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((gi3) arrayList2.get(i4)).c != zhf.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((gi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ci3Var.setVisibility(4);
                    ci3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ci3Var.setVisibility(0);
                    ci3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    uh7 uh7Var = gg7.w1(i3).S1().K;
                    pm.r(uh7Var);
                    uh7Var.run();
                    uw0 uw0Var = this.v0;
                    if (uw0Var != null) {
                        uw0Var.a();
                        this.v0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        l86 l86Var = this.W;
        int M02 = l86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        t8b t8bVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = l86Var.M0() + 9) < arrayList.size() && t8bVar.D(0, ((gi3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!t8bVar.z) {
                    return;
                }
            } else if (!t8bVar.p) {
                return;
            }
            t8bVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = o3i.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        xo xoVar = this.a0;
        if (xoVar != null) {
            xoVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            xoVar.setVisibility(i3);
        }
        ImageView imageView = this.c0;
        if (imageView != null) {
            imageView.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        ImageView imageView2 = this.d0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            if (f4 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        d6 d6Var = this.b0;
        if (d6Var != null) {
            d6Var.setAlpha(a);
            if (a > 0.0f) {
                i4 = 0;
            }
            d6Var.setVisibility(i4);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        if (i == ws7.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            pm.h3(new xh3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final ii3 e(long j) {
        ci3 ci3Var;
        if (this.S == 2) {
            ci3Var = this.r;
        } else {
            ci3Var = this.h;
        }
        for (int i = 0; i < ci3Var.getChildCount(); i++) {
            View childAt = ci3Var.getChildAt(i);
            if (childAt instanceof ii3) {
                ii3 ii3Var = (ii3) childAt;
                if (ii3Var.I == j) {
                    return ii3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        jl3 jl3Var = this.i0;
        if (jl3Var != null && jl3Var.getResourceProvider() != null) {
            return jl3Var.getThemedColor(i);
        }
        return ave.v0(null, i, false);
    }

    public final boolean g() {
        int i = this.S;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public float getCollapsedProgress() {
        return this.R;
    }

    public float getOverScrollCoef() {
        return this.x0;
    }

    public wj5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(zhf.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, b9b.a(this.r), false);
    }

    public final void i(ii3 ii3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && ii3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = ii3Var.J;
            t8b t8bVar = this.s;
            if (z2 && !t8bVar.I()) {
                if (!gg7.w1(this.f).p5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (t8bVar.J(ii3Var.I) || t8bVar.L(ii3Var.I)) {
                qnc x = t8bVar.x(ii3Var.I);
                long j = ii3Var.I;
                uw0 uw0Var = this.v0;
                if (uw0Var != null) {
                    uw0Var.a();
                    this.v0 = null;
                }
                bf2 bf2Var = new bf2(this, ii3Var, j, (byte) 21);
                if (z) {
                    bf2Var.run();
                    return;
                }
                uw0 n = h9b.n(x, bf2Var);
                ii3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    t8bVar.g0(ii3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        wue wueVar;
        ii3 ii3Var;
        ez n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jl3 jl3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = gg7.w1(i2).S1().n()) != null && n.a(i2, 1)) {
            jl3Var.showDialog(new z76(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            ci3 ci3Var = this.h;
            wueVar = null;
            if (i3 < ci3Var.getChildCount()) {
                ii3Var = (ii3) ci3Var.getChildAt(i3);
                if (i == 0) {
                    if (ii3Var.J) {
                        break;
                    }
                    i3++;
                } else if (ii3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                ii3Var = null;
                break;
            }
        }
        if (ii3Var == null) {
            return;
        }
        if (i != 0) {
            if (jl3Var != null) {
                wueVar = jl3Var.getResourceProvider();
            }
            wue wueVar2 = wueVar;
            bf bfVar = new bf(3, wueVar2, getContext());
            bfVar.r(500L);
            gg7.w1(i2).S1().j(j, new sbf(this, bfVar, j, ii3Var, (byte) 2), true, wueVar2);
            return;
        }
        neb.D(jl3Var.getParentActivity(), i2).R(jeb.c(ii3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((gi3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            l86 l86Var = this.W;
            if (i < l86Var.H0()) {
                l86Var.g1(i, 0);
                return true;
            } else if (i > l86Var.L0()) {
                l86Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        boolean z2;
        float f2;
        float f3;
        if (this.g0 != f) {
            this.g0 = f;
            b();
            if (f > this.F0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != this.E0) {
                this.E0 = z2;
                AnimatorSet animatorSet = this.O0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.O0.cancel();
                    this.O0 = null;
                }
                float f4 = 1.0f;
                if (z) {
                    float f5 = this.h0;
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f2);
                    this.G0 = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ji3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ji3 ji3Var = this.b;
                            switch (b) {
                                case 0:
                                    ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.b();
                                    return;
                                case 1:
                                    ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(t43.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ji3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ji3 ji3Var = this.b;
                            switch (b) {
                                case 0:
                                    ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.b();
                                    return;
                                case 1:
                                    ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.J0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O0 = animatorSet2;
                    animatorSet2.addListener(new a8(this, z2, (byte) 27));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.G0);
                    arrayList.add(this.J0);
                    if (this.E0) {
                        this.O0.setDuration(1000L);
                        float f7 = this.h0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f7, f4);
                        this.H0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final ji3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ji3 ji3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ji3Var.b();
                                        return;
                                    case 1:
                                        ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ji3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.y0);
                        this.N0 = overshootInterpolator;
                        this.H0.setInterpolator(overshootInterpolator);
                        this.H0.setDuration(750L);
                        arrayList.add(this.H0);
                    } else {
                        float f8 = this.h0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        this.L0 = ValueAnimator.ofFloat(f8, f4);
                        this.L0.setInterpolator(new OvershootInterpolator(this.z0));
                        this.L0.setDuration(350L);
                        this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final ji3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ji3 ji3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ji3Var.b();
                                        return;
                                    case 1:
                                        ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ji3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        arrayList.add(this.L0);
                    }
                    this.O0.playTogether(arrayList);
                    this.O0.start();
                    return;
                }
                if (!z2) {
                    f4 = 0.0f;
                }
                this.h0 = f4;
                b();
                pm.e0(this.h, new un0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = zhf.h(this.f).n;
        t8b t8bVar = this.s;
        if (!t8bVar.K(j)) {
            if (!t8bVar.I() || t8bVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        wj5 wj5Var = this.N;
        if (wj5Var == null) {
            wj5 wj5Var2 = new wj5(getContext(), 1);
            wj5Var2.i(f(ave.oj));
            wj5Var2.r(true);
            wj5Var2.O = Layout.Alignment.ALIGN_CENTER;
            wj5Var2.p(0.0f, 29.0f);
            this.N = wj5Var2;
            SpannableStringBuilder S2 = pm.S2(rf6.N0("StoriesPremiumHint2").replace('\n', ' '), ave.pj, 0, new xh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new xef(pm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            wj5 wj5Var3 = this.N;
            wj5Var3.h = wj5.a(S2, wj5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(pm.M(8.0f), pm.M(24.0f), pm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, g2i.e(-1, 150, 51));
            }
            wj5Var = this.N;
        }
        if (wj5Var != null) {
            if (wj5Var.c0) {
                dy0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        g65 g65Var = h9b.b;
        if (g65Var != null) {
            g65Var.d(ave.v0(null, ave.Uk, false), ave.v0(null, ave.Vk, false), 0, 0);
        }
        g65 g65Var2 = h9b.c;
        if (g65Var2 != null) {
            g65Var2.d(ave.v0(null, ave.Wk, false), ave.v0(null, ave.Xk, false), 0, 0);
        }
        g65[] g65VarArr = h9b.a;
        g65 g65Var3 = g65VarArr[0];
        if (g65Var3 != null) {
            g65Var3.d(ave.v0(null, ave.Sk, false), ave.v0(null, ave.Tk, false), 0, 0);
        }
        g65 g65Var4 = g65VarArr[1];
        if (g65Var4 != null) {
            g65Var4.d(ave.v0(null, ave.Qk, false), ave.v0(null, ave.Rk, false), 0, 0);
        }
        if (h9b.d != null) {
            int v0 = ave.v0(null, ave.gk, false);
            int v02 = ave.v0(null, ave.k7, false);
            h9b.d.d(en2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        d6 d6Var = this.b0;
        if (d6Var != null) {
            d6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pm.e0(this.h, new yh3(textColor, (byte) 0));
        pm.e0(this.r, new un0((byte) 9));
        try {
            cn cnVar = this.e0;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(f(ave.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ws7.f(this.f).b(this, ws7.E5);
        gk4 gk4Var = this.P0;
        gk4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) gk4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.f).n(this, ws7.E5);
        gk4 gk4Var = this.P0;
        gk4Var.b = false;
        ((AnimatorSet) gk4Var.e).cancel();
        uw0 uw0Var = this.v0;
        if (uw0Var != null) {
            uw0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!pm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(pm.M(f));
        this.Q = pm.M(70.0f);
        pm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = pm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            ci3 ci3Var = this.r;
            int x = (int) (ci3Var.getX() + M);
            int y = (int) (ci3Var.getY() + ci3Var.getHeight());
            bc1 bc1Var = this.M;
            bc1Var.getClass();
            RectF rectF = pm.P;
            rectF.set((int) ci3Var.getX(), (int) ci3Var.getY(), x, y);
            bc1Var.i = false;
            bc1Var.c = 0;
            bc1Var.a(rectF);
            if (bc1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        boolean z3;
        ArrayList arrayList2;
        String G;
        boolean z4;
        boolean z5;
        boolean z6;
        String M0;
        if ((this.S == 1 || this.r0 != 0.0f) && !z2) {
            this.O = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.H;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        t8b t8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new gi3(zhf.h(i2).e()));
            arrayList = t8bVar.g;
        } else {
            arrayList = t8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = nth.n(((qnc) arrayList.get(i3)).peer);
            if (n != zhf.h(i2).e()) {
                arrayList4.add(new gi3(n));
            }
        }
        int size = arrayList4.size();
        if (!t8bVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(t8bVar.C(z3), size));
        this.j0 = null;
        boolean H = t8bVar.H();
        xo xoVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (t8bVar.L(zhf.h(i2).e())) {
                String M02 = rf6.M0(2131743213, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        qhf qhfVar = new qhf();
                        spannableStringBuilder.setSpan(qhfVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qhfVar.a = xoVar;
                        qhfVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < pm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = rf6.M0(2131747902, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < pm.M(50.0f)) {
                G = null;
            } else {
                G = rf6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !rf6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            xoVar.c(charSequence, z6, true);
        } else {
            z4 = true;
        }
        if (TextUtils.isEmpty(this.j0) && !this.k0) {
            z5 = false;
        } else {
            z5 = z4;
        }
        this.a.a(z5, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((gi3) arrayList2.get(i4)).c != zhf.h(i2).n || m()) {
                arrayList6.add((gi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ci3 ci3Var = this.h;
        ci3 ci3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                ci3Var2.setItemAnimator(this.d);
                ci3Var.setItemAnimator(null);
            } else {
                ci3Var.setItemAnimator(this.V);
                ci3Var2.setItemAnimator(null);
            }
        } else {
            ci3Var.setItemAnimator(null);
            ci3Var2.setItemAnimator(null);
        }
        this.I.E(arrayList3, arrayList2);
        this.J.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.u0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.w0 = f;
    }

    public void setOverscroll(float f) {
        this.r0 = f / pm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        wj5 wj5Var = this.N;
        if (wj5Var != null) {
            wj5Var.setTranslationY(f);
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
