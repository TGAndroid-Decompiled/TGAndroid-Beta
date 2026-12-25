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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
public abstract class cn3 extends FrameLayout implements r28, fg4 {
    public final b53 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final ym3 I;
    public float I0;
    public final ym3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final be1 M;
    public float M0;
    public ss5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final tq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final rh3 V;
    public final bi6 W;
    public final ep0 a;
    public final kp a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final xm3 d;
    public final ImageView d0;
    public int e;
    public final pn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final vm3 h;
    public float h0;
    public final eq3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public aj9 n;
    public ValueAnimator n0;
    public an3 o0;
    public boolean p0;
    public boolean q0;
    public final vm3 r;
    public float r0;
    public final uob s;
    public int s0;
    public bn3 t0;
    public a u0;
    public iy0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public cn3(Context context, eq3 eq3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new ep0(1, this, k93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        to3 to3Var = (to3) this;
        ym3 ym3Var = new ym3(to3Var, false);
        this.I = ym3Var;
        ym3 ym3Var2 = new ym3(to3Var, true);
        this.J = ym3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        be1 be1Var = new be1(this);
        this.M = be1Var;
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
        this.A0 = new b53((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        tq4 tq4Var = new tq4(this);
        this.P0 = tq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = eq3Var;
        this.w0 = cn.M(68.0f);
        this.s = cq7.w1(i).S1();
        vm3 vm3Var = new vm3(to3Var, context, (byte) 0);
        this.h = vm3Var;
        vm3Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        vm3Var.setClipToPadding(false);
        vm3Var.setClipChildren(false);
        be1Var.h = new sm3(to3Var, (byte) 0);
        wd wdVar = new wd(to3Var, (byte) 27);
        be1Var.l = true;
        be1Var.j = wdVar;
        vm3Var.l(new zs2(to3Var, (byte) 7));
        rh3 rh3Var = new rh3();
        this.V = rh3Var;
        rh3Var.C = false;
        rh3Var.n(150L);
        rh3Var.m = false;
        vm3Var.setItemAnimator(rh3Var);
        bi6 bi6Var = new bi6(0, false);
        this.W = bi6Var;
        vm3Var.setLayoutManager(bi6Var);
        vm3Var.setOnItemClickListener(new t(to3Var, (byte) 21));
        vm3Var.setOnItemLongClickListener(new uq2(to3Var, (byte) 23));
        vm3Var.setAdapter(ym3Var);
        addView(vm3Var, eff.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), true, true, false);
        this.a0 = kpVar;
        kpVar.setGravity(3);
        kpVar.setTextColor(getTextLogoColor());
        kpVar.setTypeface(cn.o());
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        if (!cn.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        kpVar.setTextSize(cn.M(f));
        kpVar.setImportantForAccessibility(1);
        kpVar.setFocusableInTouchMode(true);
        addView(kpVar, eff.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(uo6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, eff.c(22.0f, 90));
        pn pnVar = new pn(cn.M(26.0f), null);
        this.e0 = pnVar;
        pnVar.a = true;
        pnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pnVar);
        addView(imageView2, eff.c(40.0f, 40));
        c6 c6Var = new c6(to3Var, context, tq4Var);
        this.b0 = c6Var;
        addView(c6Var, eff.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        vm3 vm3Var2 = new vm3(to3Var, getContext(), (byte) 1);
        this.r = vm3Var2;
        getContext();
        vm3Var2.setLayoutManager(new bi6(0, false));
        vm3Var2.i(new wm3((byte) 0));
        ?? rh3Var2 = new rh3();
        this.d = rh3Var2;
        rh3Var2.C = false;
        rh3Var2.m = false;
        vm3Var2.setItemAnimator(rh3Var2);
        vm3Var2.setAdapter(ym3Var2);
        vm3Var2.setClipChildren(false);
        addView(vm3Var2, eff.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(d7c.u8);
        }
        return f(d7c.J8);
    }

    private int getTextLogoColor() {
        return f(d7c.Pl);
    }

    public final void b() {
        int i;
        this.R = 1.0f - cn.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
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
                cn.g3(new qm3(this, (byte) 0));
            }
            int i2 = this.S;
            vm3 vm3Var = this.r;
            vm3 vm3Var2 = this.h;
            if (i2 == 0) {
                cn.e0(vm3Var2, new zo0((byte) 7));
                vm3Var.setVisibility(4);
                vm3Var2.setVisibility(0);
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
                        if (((zm3) arrayList2.get(i4)).c != yuc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((zm3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    vm3Var.setVisibility(4);
                    vm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    vm3Var.setVisibility(0);
                    vm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    pr7 pr7Var = cq7.w1(i3).S1().K;
                    cn.r(pr7Var);
                    pr7Var.run();
                    iy0 iy0Var = this.v0;
                    if (iy0Var != null) {
                        iy0Var.a();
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
        bi6 bi6Var = this.W;
        int M02 = bi6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        uob uobVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = bi6Var.M0() + 9) < arrayList.size() && uobVar.D(0, ((zm3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!uobVar.z) {
                    return;
                }
            } else if (!uobVar.p) {
                return;
            }
            uobVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = igf.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        kp kpVar = this.a0;
        if (kpVar != null) {
            kpVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            kpVar.setVisibility(i3);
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
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            if (a > 0.0f) {
                i4 = 0;
            }
            c6Var.setVisibility(i4);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        if (i == v28.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            cn.g3(new qm3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final bn3 e(long j) {
        vm3 vm3Var;
        if (this.S == 2) {
            vm3Var = this.r;
        } else {
            vm3Var = this.h;
        }
        for (int i = 0; i < vm3Var.getChildCount(); i++) {
            View childAt = vm3Var.getChildAt(i);
            if (childAt instanceof bn3) {
                bn3 bn3Var = (bn3) childAt;
                if (bn3Var.I == j) {
                    return bn3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        eq3 eq3Var = this.i0;
        if (eq3Var != null && eq3Var.getResourceProvider() != null) {
            return eq3Var.getThemedColor(i);
        }
        return d7c.v0(null, i, false);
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

    public ss5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(yuc.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, cpb.a(this.r), false);
    }

    public final void i(bn3 bn3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && bn3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = bn3Var.J;
            uob uobVar = this.s;
            if (z2 && !uobVar.I()) {
                if (!cq7.w1(this.f).q5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (uobVar.J(bn3Var.I) || uobVar.L(bn3Var.I)) {
                TL_stories.PeerStories x = uobVar.x(bn3Var.I);
                long j = bn3Var.I;
                iy0 iy0Var = this.v0;
                if (iy0Var != null) {
                    iy0Var.a();
                    this.v0 = null;
                }
                gj2 gj2Var = new gj2(this, bn3Var, j, (byte) 21);
                if (z) {
                    gj2Var.run();
                    return;
                }
                iy0 n = lpb.n(x, gj2Var);
                bn3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    uobVar.g0(bn3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        z6c z6cVar;
        bn3 bn3Var;
        zz n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        eq3 eq3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = cq7.w1(i2).S1().n()) != null && n.a(i2, 1)) {
            eq3Var.showDialog(new ph6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            vm3 vm3Var = this.h;
            z6cVar = null;
            if (i3 < vm3Var.getChildCount()) {
                bn3Var = (bn3) vm3Var.getChildAt(i3);
                if (i == 0) {
                    if (bn3Var.J) {
                        break;
                    }
                    i3++;
                } else if (bn3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                bn3Var = null;
                break;
            }
        }
        if (bn3Var == null) {
            return;
        }
        if (i != 0) {
            if (eq3Var != null) {
                z6cVar = eq3Var.getResourceProvider();
            }
            z6c z6cVar2 = z6cVar;
            ef efVar = new ef(3, z6cVar2, getContext());
            efVar.r(500L);
            cq7.w1(i2).S1().j(j, new ooc(this, efVar, j, bn3Var, (byte) 2), true, z6cVar2);
            return;
        }
        uub.D(eq3Var.getParentActivity(), i2).R(pub.c(bn3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((zm3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            bi6 bi6Var = this.W;
            if (i < bi6Var.H0()) {
                bi6Var.g1(i, 0);
                return true;
            } else if (i > bi6Var.L0()) {
                bi6Var.h1(i, 0, true);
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
                        public final cn3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            cn3 cn3Var = this.b;
                            switch (b) {
                                case 0:
                                    cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.b();
                                    return;
                                case 1:
                                    cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(k93.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final cn3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            cn3 cn3Var = this.b;
                            switch (b) {
                                case 0:
                                    cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.b();
                                    return;
                                case 1:
                                    cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.J0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.O0 = animatorSet2;
                    animatorSet2.addListener(new a8((byte) 27, this, z2));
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
                            public final cn3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                cn3 cn3Var = this.b;
                                switch (b) {
                                    case 0:
                                        cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cn3Var.b();
                                        return;
                                    case 1:
                                        cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cn3Var.invalidate();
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
                            public final cn3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                cn3 cn3Var = this.b;
                                switch (b) {
                                    case 0:
                                        cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cn3Var.b();
                                        return;
                                    case 1:
                                        cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cn3Var.invalidate();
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
                cn.e0(this.h, new zo0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = yuc.h(this.f).n;
        uob uobVar = this.s;
        if (!uobVar.K(j)) {
            if (!uobVar.I() || uobVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ss5 ss5Var = this.N;
        if (ss5Var == null) {
            ss5 ss5Var2 = new ss5(getContext(), 1);
            ss5Var2.i(f(d7c.oj));
            ss5Var2.r(true);
            ss5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ss5Var2.p(0.0f, 29.0f);
            this.N = ss5Var2;
            SpannableStringBuilder R2 = cn.R2(uo6.N0("StoriesPremiumHint2").replace('\n', ' '), d7c.pj, 0, new qm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new vrc(cn.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ss5 ss5Var3 = this.N;
            ss5Var3.h = ss5.a(R2, ss5Var3.getTextPaint());
            this.N.v(R2);
            this.N.setPadding(cn.M(8.0f), cn.M(24.0f), cn.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, eff.e(-1, 150, 51));
            }
            ss5Var = this.N;
        }
        if (ss5Var != null) {
            if (ss5Var.c0) {
                sz0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        gd5 gd5Var = lpb.b;
        if (gd5Var != null) {
            gd5Var.d(d7c.v0(null, d7c.Uk, false), d7c.v0(null, d7c.Vk, false), 0, 0);
        }
        gd5 gd5Var2 = lpb.c;
        if (gd5Var2 != null) {
            gd5Var2.d(d7c.v0(null, d7c.Wk, false), d7c.v0(null, d7c.Xk, false), 0, 0);
        }
        gd5[] gd5VarArr = lpb.a;
        gd5 gd5Var3 = gd5VarArr[0];
        if (gd5Var3 != null) {
            gd5Var3.d(d7c.v0(null, d7c.Sk, false), d7c.v0(null, d7c.Tk, false), 0, 0);
        }
        gd5 gd5Var4 = gd5VarArr[1];
        if (gd5Var4 != null) {
            gd5Var4.d(d7c.v0(null, d7c.Qk, false), d7c.v0(null, d7c.Rk, false), 0, 0);
        }
        if (lpb.d != null) {
            int v0 = d7c.v0(null, d7c.gk, false);
            int v02 = d7c.v0(null, d7c.k7, false);
            lpb.d.d(mr2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cn.e0(this.h, new rm3(textColor, (byte) 0));
        cn.e0(this.r, new zo0((byte) 9));
        try {
            pn pnVar = this.e0;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(f(d7c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        v28.f(this.f).b(this, v28.E5);
        tq4 tq4Var = this.P0;
        tq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) tq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.f).n(this, v28.E5);
        tq4 tq4Var = this.P0;
        tq4Var.a = false;
        ((AnimatorSet) tq4Var.d).cancel();
        iy0 iy0Var = this.v0;
        if (iy0Var != null) {
            iy0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!cn.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.a0.setTextSize(cn.M(f));
        this.Q = cn.M(70.0f);
        cn.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int size = this.H.size();
            int M = cn.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            vm3 vm3Var = this.r;
            int x = (int) (vm3Var.getX() + M);
            int y = (int) (vm3Var.getY() + vm3Var.getHeight());
            be1 be1Var = this.M;
            be1Var.getClass();
            RectF rectF = cn.P;
            rectF.set((int) vm3Var.getX(), (int) vm3Var.getY(), x, y);
            be1Var.i = false;
            be1Var.c = 0;
            be1Var.a(rectF);
            if (be1Var.b(motionEvent)) {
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
        uob uobVar = this.s;
        if (i != 1) {
            arrayList4.add(new zm3(yuc.h(i2).e()));
            arrayList = uobVar.g;
        } else {
            arrayList = uobVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = im3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != yuc.h(i2).e()) {
                arrayList4.add(new zm3(n));
            }
        }
        int size = arrayList4.size();
        if (!uobVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(uobVar.C(z3), size));
        this.j0 = null;
        boolean H = uobVar.H();
        kp kpVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (uobVar.L(yuc.h(i2).e())) {
                String M02 = uo6.M0(2131743249, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        quc qucVar = new quc();
                        spannableStringBuilder.setSpan(qucVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qucVar.a = kpVar;
                        qucVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M02;
                }
            } else {
                if (this.w0 < cn.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = uo6.M0(2131747935, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < cn.M(50.0f)) {
                G = null;
            } else {
                G = uo6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !uo6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            kpVar.c(charSequence, z6, true);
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
            if (((zm3) arrayList2.get(i4)).c != yuc.h(i2).n || m()) {
                arrayList6.add((zm3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        vm3 vm3Var = this.h;
        vm3 vm3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                vm3Var2.setItemAnimator(this.d);
                vm3Var.setItemAnimator(null);
            } else {
                vm3Var.setItemAnimator(this.V);
                vm3Var2.setItemAnimator(null);
            }
        } else {
            vm3Var.setItemAnimator(null);
            vm3Var2.setItemAnimator(null);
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
        this.r0 = f / cn.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ss5 ss5Var = this.N;
        if (ss5Var != null) {
            ss5Var.setTranslationY(f);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
