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
public abstract class ak3 extends FrameLayout implements ax7, lc4 {
    public final b23 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final wj3 I;
    public float I0;
    public final wj3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final qc1 M;
    public float M0;
    public an5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final tm4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final re3 V;
    public final xb6 W;
    public final fo0 a;
    public final vo a0;
    public final int b;
    public final b6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final vj3 d;
    public final ImageView d0;
    public int e;
    public final an e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final tj3 h;
    public float h0;
    public final an3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public nc9 n;
    public ValueAnimator n0;
    public yj3 o0;
    public boolean p0;
    public boolean q0;
    public final tj3 r;
    public float r0;
    public final xfb s;
    public int s0;
    public zj3 t0;
    public a u0;
    public fx0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public ak3(Context context, an3 an3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fo0(1, this, i63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        rl3 rl3Var = (rl3) this;
        wj3 wj3Var = new wj3(rl3Var, false);
        this.I = wj3Var;
        wj3 wj3Var2 = new wj3(rl3Var, true);
        this.J = wj3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        qc1 qc1Var = new qc1(this);
        this.M = qc1Var;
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
        this.A0 = new b23((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        tm4 tm4Var = new tm4(this);
        this.P0 = tm4Var;
        this.b = i2;
        this.f = i;
        this.i0 = an3Var;
        this.w0 = nm.M(68.0f);
        this.s = mk7.w1(i).S1();
        tj3 tj3Var = new tj3(rl3Var, context, (byte) 0);
        this.h = tj3Var;
        tj3Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        tj3Var.setClipToPadding(false);
        tj3Var.setClipChildren(false);
        qc1Var.h = new qj3(rl3Var, (byte) 0);
        sd sdVar = new sd(rl3Var, (byte) 26);
        qc1Var.l = true;
        qc1Var.j = sdVar;
        tj3Var.l(new fq2(rl3Var, (byte) 7));
        re3 re3Var = new re3();
        this.V = re3Var;
        re3Var.C = false;
        re3Var.n(150L);
        re3Var.m = false;
        tj3Var.setItemAnimator(re3Var);
        xb6 xb6Var = new xb6(0, false);
        this.W = xb6Var;
        tj3Var.setLayoutManager(xb6Var);
        tj3Var.setOnItemClickListener(new t(rl3Var, (byte) 21));
        tj3Var.setOnItemLongClickListener(new ao2(rl3Var, (byte) 23));
        tj3Var.setAdapter(wj3Var);
        addView(tj3Var, euh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), true, true, false);
        this.a0 = voVar;
        voVar.setGravity(3);
        voVar.setTextColor(getTextLogoColor());
        voVar.setTypeface(nm.o());
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        if (!nm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        voVar.setTextSize(nm.M(f));
        voVar.setImportantForAccessibility(1);
        voVar.setFocusableInTouchMode(true);
        addView(voVar, euh.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(fj6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, euh.c(22.0f, 90));
        an anVar = new an(nm.M(26.0f), null);
        this.e0 = anVar;
        anVar.a = true;
        anVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(anVar);
        addView(imageView2, euh.c(40.0f, 40));
        b6 b6Var = new b6(rl3Var, context, tm4Var);
        this.b0 = b6Var;
        addView(b6Var, euh.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        tj3 tj3Var2 = new tj3(rl3Var, getContext(), (byte) 1);
        this.r = tj3Var2;
        getContext();
        tj3Var2.setLayoutManager(new xb6(0, false));
        tj3Var2.i(new uj3((byte) 0));
        ?? re3Var2 = new re3();
        this.d = re3Var2;
        re3Var2.C = false;
        re3Var2.m = false;
        tj3Var2.setItemAnimator(re3Var2);
        tj3Var2.setAdapter(wj3Var2);
        tj3Var2.setClipChildren(false);
        addView(tj3Var2, euh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(yle.u8);
        }
        return f(yle.J8);
    }

    private int getTextLogoColor() {
        return f(yle.Pl);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.R = 1.0f - nm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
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
                nm.h3(new oj3(this, (byte) 0));
            }
            int i2 = this.S;
            tj3 tj3Var = this.r;
            tj3 tj3Var2 = this.h;
            if (i2 == 0) {
                nm.e0(tj3Var2, new ao0((byte) 7));
                tj3Var.setVisibility(4);
                tj3Var2.setVisibility(0);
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
                        if (((xj3) arrayList2.get(i4)).c != t9f.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((xj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    tj3Var.setVisibility(4);
                    tj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    tj3Var.setVisibility(0);
                    tj3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    yl7 yl7Var = mk7.w1(i3).S1().K;
                    nm.r(yl7Var);
                    yl7Var.run();
                    fx0 fx0Var = this.v0;
                    if (fx0Var != null) {
                        fx0Var.a();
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
        xb6 xb6Var = this.W;
        int M02 = xb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        xfb xfbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = xb6Var.M0() + 9) < arrayList.size() && xfbVar.D(0, ((xj3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!xfbVar.z) {
                    return;
                }
            } else if (!xfbVar.p) {
                return;
            }
            xfbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = mvh.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        vo voVar = this.a0;
        if (voVar != null) {
            voVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            voVar.setVisibility(i3);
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
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.setAlpha(a);
            if (a > 0.0f) {
                i4 = 0;
            }
            b6Var.setVisibility(i4);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        if (i == ex7.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            nm.h3(new oj3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final zj3 e(long j) {
        tj3 tj3Var;
        if (this.S == 2) {
            tj3Var = this.r;
        } else {
            tj3Var = this.h;
        }
        for (int i = 0; i < tj3Var.getChildCount(); i++) {
            View childAt = tj3Var.getChildAt(i);
            if (childAt instanceof zj3) {
                zj3 zj3Var = (zj3) childAt;
                if (zj3Var.I == j) {
                    return zj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        an3 an3Var = this.i0;
        if (an3Var != null && an3Var.getResourceProvider() != null) {
            return an3Var.getThemedColor(i);
        }
        return yle.v0(null, i, false);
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

    public an5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(t9f.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, fgb.a(this.r), false);
    }

    public final void i(zj3 zj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && zj3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = zj3Var.J;
            xfb xfbVar = this.s;
            if (z2 && !xfbVar.I()) {
                if (!mk7.w1(this.f).p5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (xfbVar.J(zj3Var.I) || xfbVar.L(zj3Var.I)) {
                flc x = xfbVar.x(zj3Var.I);
                long j = zj3Var.I;
                fx0 fx0Var = this.v0;
                if (fx0Var != null) {
                    fx0Var.a();
                    this.v0 = null;
                }
                og2 og2Var = new og2(this, zj3Var, j, (byte) 21);
                if (z) {
                    og2Var.run();
                    return;
                }
                fx0 n = mgb.n(x, og2Var);
                zj3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    xfbVar.g0(zj3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        ule uleVar;
        zj3 zj3Var;
        iz n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an3 an3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = mk7.w1(i2).S1().n()) != null && n.a(i2, 1)) {
            an3Var.showDialog(new kb6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            tj3 tj3Var = this.h;
            uleVar = null;
            if (i3 < tj3Var.getChildCount()) {
                zj3Var = (zj3) tj3Var.getChildAt(i3);
                if (i == 0) {
                    if (zj3Var.J) {
                        break;
                    }
                    i3++;
                } else if (zj3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                zj3Var = null;
                break;
            }
        }
        if (zj3Var == null) {
            return;
        }
        if (i != 0) {
            if (an3Var != null) {
                uleVar = an3Var.getResourceProvider();
            }
            ule uleVar2 = uleVar;
            ze zeVar = new ze(3, uleVar2, getContext());
            zeVar.r(500L);
            mk7.w1(i2).S1().j(j, new k3f(this, zeVar, j, zj3Var, (byte) 2), true, uleVar2);
            return;
        }
        rlb.D(an3Var.getParentActivity(), i2).R(nlb.c(zj3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((xj3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            xb6 xb6Var = this.W;
            if (i < xb6Var.H0()) {
                xb6Var.g1(i, 0);
                return true;
            } else if (i > xb6Var.L0()) {
                xb6Var.h1(i, 0, true);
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
                        public final ak3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ak3 ak3Var = this.b;
                            switch (b) {
                                case 0:
                                    ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.b();
                                    return;
                                case 1:
                                    ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(i63.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ak3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ak3 ak3Var = this.b;
                            switch (b) {
                                case 0:
                                    ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.b();
                                    return;
                                case 1:
                                    ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.J0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O0 = animatorSet2;
                    animatorSet2.addListener(new y7(this, z2, (byte) 27));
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
                            public final ak3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ak3 ak3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ak3Var.b();
                                        return;
                                    case 1:
                                        ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ak3Var.invalidate();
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
                            public final ak3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ak3 ak3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ak3Var.b();
                                        return;
                                    case 1:
                                        ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ak3Var.invalidate();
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
                nm.e0(this.h, new ao0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = t9f.h(this.f).n;
        xfb xfbVar = this.s;
        if (!xfbVar.K(j)) {
            if (!xfbVar.I() || xfbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        an5 an5Var = this.N;
        if (an5Var == null) {
            an5 an5Var2 = new an5(getContext(), 1);
            an5Var2.i(f(yle.oj));
            an5Var2.r(true);
            an5Var2.O = Layout.Alignment.ALIGN_CENTER;
            an5Var2.p(0.0f, 29.0f);
            this.N = an5Var2;
            SpannableStringBuilder S2 = nm.S2(fj6.N0("StoriesPremiumHint2").replace('\n', ' '), yle.pj, 0, new oj3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new s6f(nm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            an5 an5Var3 = this.N;
            an5Var3.h = an5.a(S2, an5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(nm.M(8.0f), nm.M(24.0f), nm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, euh.e(-1, 150, 51));
            }
            an5Var = this.N;
        }
        if (an5Var != null) {
            if (an5Var.c0) {
                oy0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        b95 b95Var = mgb.b;
        if (b95Var != null) {
            b95Var.d(yle.v0(null, yle.Uk, false), yle.v0(null, yle.Vk, false), 0, 0);
        }
        b95 b95Var2 = mgb.c;
        if (b95Var2 != null) {
            b95Var2.d(yle.v0(null, yle.Wk, false), yle.v0(null, yle.Xk, false), 0, 0);
        }
        b95[] b95VarArr = mgb.a;
        b95 b95Var3 = b95VarArr[0];
        if (b95Var3 != null) {
            b95Var3.d(yle.v0(null, yle.Sk, false), yle.v0(null, yle.Tk, false), 0, 0);
        }
        b95 b95Var4 = b95VarArr[1];
        if (b95Var4 != null) {
            b95Var4.d(yle.v0(null, yle.Qk, false), yle.v0(null, yle.Rk, false), 0, 0);
        }
        if (mgb.d != null) {
            int v0 = yle.v0(null, yle.gk, false);
            int v02 = yle.v0(null, yle.k7, false);
            mgb.d.d(so2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        nm.e0(this.h, new pj3(textColor, (byte) 0));
        nm.e0(this.r, new ao0((byte) 9));
        try {
            an anVar = this.e0;
            if (anVar != null) {
                anVar.k(Integer.valueOf(f(yle.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ex7.f(this.f).b(this, ex7.E5);
        tm4 tm4Var = this.P0;
        tm4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) tm4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.f).n(this, ex7.E5);
        tm4 tm4Var = this.P0;
        tm4Var.b = false;
        ((AnimatorSet) tm4Var.e).cancel();
        fx0 fx0Var = this.v0;
        if (fx0Var != null) {
            fx0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!nm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(nm.M(f));
        this.Q = nm.M(70.0f);
        nm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = nm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            tj3 tj3Var = this.r;
            int x = (int) (tj3Var.getX() + M);
            int y = (int) (tj3Var.getY() + tj3Var.getHeight());
            qc1 qc1Var = this.M;
            qc1Var.getClass();
            RectF rectF = nm.P;
            rectF.set((int) tj3Var.getX(), (int) tj3Var.getY(), x, y);
            qc1Var.i = false;
            qc1Var.c = 0;
            qc1Var.a(rectF);
            if (qc1Var.b(motionEvent)) {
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
        xfb xfbVar = this.s;
        if (i != 1) {
            arrayList4.add(new xj3(t9f.h(i2).e()));
            arrayList = xfbVar.g;
        } else {
            arrayList = xfbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = gj3.n(((flc) arrayList.get(i3)).peer);
            if (n != t9f.h(i2).e()) {
                arrayList4.add(new xj3(n));
            }
        }
        int size = arrayList4.size();
        if (!xfbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(xfbVar.C(z3), size));
        this.j0 = null;
        boolean H = xfbVar.H();
        vo voVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (xfbVar.L(t9f.h(i2).e())) {
                String M02 = fj6.M0(2131743215, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        m9f m9fVar = new m9f();
                        spannableStringBuilder.setSpan(m9fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        m9fVar.a = voVar;
                        m9fVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < nm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = fj6.M0(2131747902, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < nm.M(50.0f)) {
                G = null;
            } else {
                G = fj6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !fj6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            voVar.c(charSequence, z6, true);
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
            if (((xj3) arrayList2.get(i4)).c != t9f.h(i2).n || m()) {
                arrayList6.add((xj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        tj3 tj3Var = this.h;
        tj3 tj3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                tj3Var2.setItemAnimator(this.d);
                tj3Var.setItemAnimator(null);
            } else {
                tj3Var.setItemAnimator(this.V);
                tj3Var2.setItemAnimator(null);
            }
        } else {
            tj3Var.setItemAnimator(null);
            tj3Var2.setItemAnimator(null);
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
        this.r0 = f / nm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        an5 an5Var = this.N;
        if (an5Var != null) {
            an5Var.setTranslationY(f);
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}
