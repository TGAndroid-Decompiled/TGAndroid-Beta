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
public abstract class en3 extends FrameLayout implements f38, hg4 {
    public final d53 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final an3 I;
    public float I0;
    public final an3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final de1 M;
    public float M0;
    public ws5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final vq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final th3 V;
    public final di6 W;
    public final fp0 a;
    public final kp a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final zm3 d;
    public final ImageView d0;
    public int e;
    public final pn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final xm3 h;
    public float h0;
    public final gq3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public ak9 n;
    public ValueAnimator n0;
    public cn3 o0;
    public boolean p0;
    public boolean q0;
    public final xm3 r;
    public float r0;
    public final upb s;
    public int s0;
    public dn3 t0;
    public a u0;
    public jy0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public en3(Context context, gq3 gq3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fp0(1, this, m93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        vo3 vo3Var = (vo3) this;
        an3 an3Var = new an3(vo3Var, false);
        this.I = an3Var;
        an3 an3Var2 = new an3(vo3Var, true);
        this.J = an3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        de1 de1Var = new de1(this);
        this.M = de1Var;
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
        this.A0 = new d53((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        vq4 vq4Var = new vq4(this);
        this.P0 = vq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = gq3Var;
        this.w0 = cn.M(68.0f);
        this.s = pq7.v1(i).R1();
        xm3 xm3Var = new xm3(vo3Var, context, (byte) 0);
        this.h = xm3Var;
        xm3Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        xm3Var.setClipToPadding(false);
        xm3Var.setClipChildren(false);
        de1Var.h = new um3(vo3Var, (byte) 0);
        wd wdVar = new wd(vo3Var, (byte) 27);
        de1Var.l = true;
        de1Var.j = wdVar;
        xm3Var.l(new bt2(vo3Var, (byte) 7));
        th3 th3Var = new th3();
        this.V = th3Var;
        th3Var.C = false;
        th3Var.n(150L);
        th3Var.m = false;
        xm3Var.setItemAnimator(th3Var);
        di6 di6Var = new di6(0, false);
        this.W = di6Var;
        xm3Var.setLayoutManager(di6Var);
        xm3Var.setOnItemClickListener(new t(vo3Var, (byte) 21));
        xm3Var.setOnItemLongClickListener(new wq2(vo3Var, (byte) 23));
        xm3Var.setAdapter(an3Var);
        addView(xm3Var, mgf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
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
        addView(kpVar, mgf.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(xo6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232815);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, mgf.c(22.0f, 90));
        pn pnVar = new pn(cn.M(26.0f), null);
        this.e0 = pnVar;
        pnVar.a = true;
        pnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pnVar);
        addView(imageView2, mgf.c(40.0f, 40));
        c6 c6Var = new c6(vo3Var, context, vq4Var);
        this.b0 = c6Var;
        addView(c6Var, mgf.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        this.c = getContext().getDrawable(2131232242);
        xm3 xm3Var2 = new xm3(vo3Var, getContext(), (byte) 1);
        this.r = xm3Var2;
        getContext();
        xm3Var2.setLayoutManager(new di6(0, false));
        xm3Var2.i(new ym3((byte) 0));
        ?? th3Var2 = new th3();
        this.d = th3Var2;
        th3Var2.C = false;
        th3Var2.m = false;
        xm3Var2.setItemAnimator(th3Var2);
        xm3Var2.setAdapter(an3Var2);
        xm3Var2.setClipChildren(false);
        addView(xm3Var2, mgf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(l8c.u8);
        }
        return f(l8c.J8);
    }

    private int getTextLogoColor() {
        return f(l8c.Pl);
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
                cn.g3(new sm3(this, (byte) 0));
            }
            int i2 = this.S;
            xm3 xm3Var = this.r;
            xm3 xm3Var2 = this.h;
            if (i2 == 0) {
                cn.e0(xm3Var2, new ap0((byte) 7));
                xm3Var.setVisibility(4);
                xm3Var2.setVisibility(0);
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
                        if (((bn3) arrayList2.get(i4)).c != hwc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((bn3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    xm3Var.setVisibility(4);
                    xm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    xm3Var.setVisibility(0);
                    xm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    ds7 ds7Var = pq7.v1(i3).R1().K;
                    cn.r(ds7Var);
                    ds7Var.run();
                    jy0 jy0Var = this.v0;
                    if (jy0Var != null) {
                        jy0Var.a();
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
        di6 di6Var = this.W;
        int M02 = di6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        upb upbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = di6Var.M0() + 9) < arrayList.size() && upbVar.D(0, ((bn3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!upbVar.z) {
                    return;
                }
            } else if (!upbVar.p) {
                return;
            }
            upbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = qhf.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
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
        if (i == j38.E5 && this.p0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            cn.g3(new sm3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final dn3 e(long j) {
        xm3 xm3Var;
        if (this.S == 2) {
            xm3Var = this.r;
        } else {
            xm3Var = this.h;
        }
        for (int i = 0; i < xm3Var.getChildCount(); i++) {
            View childAt = xm3Var.getChildAt(i);
            if (childAt instanceof dn3) {
                dn3 dn3Var = (dn3) childAt;
                if (dn3Var.I == j) {
                    return dn3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        gq3 gq3Var = this.i0;
        if (gq3Var != null && gq3Var.getResourceProvider() != null) {
            return gq3Var.getThemedColor(i);
        }
        return l8c.v0(null, i, false);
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

    public ws5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(hwc.h(this.f).n));
        this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, cqb.a(this.r), false);
    }

    public final void i(dn3 dn3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.L0) == null || !valueAnimator.isRunning()) && dn3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = dn3Var.J;
            upb upbVar = this.s;
            if (z2 && !upbVar.I()) {
                if (!pq7.v1(this.f).p5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (upbVar.J(dn3Var.I) || upbVar.L(dn3Var.I)) {
                TL_stories.PeerStories x = upbVar.x(dn3Var.I);
                long j = dn3Var.I;
                jy0 jy0Var = this.v0;
                if (jy0Var != null) {
                    jy0Var.a();
                    this.v0 = null;
                }
                ij2 ij2Var = new ij2(this, dn3Var, j, (byte) 21);
                if (z) {
                    ij2Var.run();
                    return;
                }
                jy0 n = kqb.n(x, ij2Var);
                dn3Var.e = n;
                this.v0 = n;
                if (n != null) {
                    upbVar.g0(dn3Var.I, true);
                }
            }
        }
    }

    public final void j(long j) {
        h8c h8cVar;
        dn3 dn3Var;
        zz n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        gq3 gq3Var = this.i0;
        int i2 = this.f;
        if (i == 0 && (n = pq7.v1(i2).R1().n()) != null && n.a(i2, 1)) {
            gq3Var.showDialog(new rh6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i3 = 0;
        while (true) {
            xm3 xm3Var = this.h;
            h8cVar = null;
            if (i3 < xm3Var.getChildCount()) {
                dn3Var = (dn3) xm3Var.getChildAt(i3);
                if (i == 0) {
                    if (dn3Var.J) {
                        break;
                    }
                    i3++;
                } else if (dn3Var.I == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                dn3Var = null;
                break;
            }
        }
        if (dn3Var == null) {
            return;
        }
        if (i != 0) {
            if (gq3Var != null) {
                h8cVar = gq3Var.getResourceProvider();
            }
            h8c h8cVar2 = h8cVar;
            ef efVar = new ef(3, h8cVar2, getContext());
            efVar.r(500L);
            pq7.v1(i2).R1().j(j, new xpc(this, efVar, j, dn3Var, (byte) 2), true, h8cVar2);
            return;
        }
        svb.D(gq3Var.getParentActivity(), i2).R(ovb.c(dn3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((bn3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            di6 di6Var = this.W;
            if (i < di6Var.H0()) {
                di6Var.g1(i, 0);
                return true;
            } else if (i > di6Var.L0()) {
                di6Var.h1(i, 0, true);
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
                        public final en3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            en3 en3Var = this.b;
                            switch (b) {
                                case 0:
                                    en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.b();
                                    return;
                                case 1:
                                    en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setInterpolator(m93.h);
                    float f6 = this.g0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.J0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final en3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            en3 en3Var = this.b;
                            switch (b) {
                                case 0:
                                    en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.b();
                                    return;
                                case 1:
                                    en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.invalidate();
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
                            public final en3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                en3 en3Var = this.b;
                                switch (b) {
                                    case 0:
                                        en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        en3Var.b();
                                        return;
                                    case 1:
                                        en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        en3Var.invalidate();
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
                            public final en3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                en3 en3Var = this.b;
                                switch (b) {
                                    case 0:
                                        en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        en3Var.b();
                                        return;
                                    case 1:
                                        en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        en3Var.invalidate();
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
                cn.e0(this.h, new ap0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = hwc.h(this.f).n;
        upb upbVar = this.s;
        if (!upbVar.K(j)) {
            if (!upbVar.I() || upbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ws5 ws5Var = this.N;
        if (ws5Var == null) {
            ws5 ws5Var2 = new ws5(getContext(), 1);
            ws5Var2.i(f(l8c.oj));
            ws5Var2.r(true);
            ws5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ws5Var2.p(0.0f, 29.0f);
            this.N = ws5Var2;
            SpannableStringBuilder R2 = cn.R2(xo6.N0("StoriesPremiumHint2").replace('\n', ' '), l8c.pj, 0, new sm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new etc(cn.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ws5 ws5Var3 = this.N;
            ws5Var3.h = ws5.a(R2, ws5Var3.getTextPaint());
            this.N.v(R2);
            this.N.setPadding(cn.M(8.0f), cn.M(24.0f), cn.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, mgf.e(-1, 150, 51));
            }
            ws5Var = this.N;
        }
        if (ws5Var != null) {
            if (ws5Var.c0) {
                tz0.APP_ERROR.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        jd5 jd5Var = kqb.b;
        if (jd5Var != null) {
            jd5Var.d(l8c.v0(null, l8c.Uk, false), l8c.v0(null, l8c.Vk, false), 0, 0);
        }
        jd5 jd5Var2 = kqb.c;
        if (jd5Var2 != null) {
            jd5Var2.d(l8c.v0(null, l8c.Wk, false), l8c.v0(null, l8c.Xk, false), 0, 0);
        }
        jd5[] jd5VarArr = kqb.a;
        jd5 jd5Var3 = jd5VarArr[0];
        if (jd5Var3 != null) {
            jd5Var3.d(l8c.v0(null, l8c.Sk, false), l8c.v0(null, l8c.Tk, false), 0, 0);
        }
        jd5 jd5Var4 = jd5VarArr[1];
        if (jd5Var4 != null) {
            jd5Var4.d(l8c.v0(null, l8c.Qk, false), l8c.v0(null, l8c.Rk, false), 0, 0);
        }
        if (kqb.d != null) {
            int v0 = l8c.v0(null, l8c.gk, false);
            int v02 = l8c.v0(null, l8c.k7, false);
            kqb.d.d(or2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cn.e0(this.h, new tm3(textColor, (byte) 0));
        cn.e0(this.r, new ap0((byte) 9));
        try {
            pn pnVar = this.e0;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(f(l8c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        j38.f(this.f).b(this, j38.E5);
        vq4 vq4Var = this.P0;
        vq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) vq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.f).n(this, j38.E5);
        vq4 vq4Var = this.P0;
        vq4Var.a = false;
        ((AnimatorSet) vq4Var.d).cancel();
        jy0 jy0Var = this.v0;
        if (jy0Var != null) {
            jy0Var.a();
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
            xm3 xm3Var = this.r;
            int x = (int) (xm3Var.getX() + M);
            int y = (int) (xm3Var.getY() + xm3Var.getHeight());
            de1 de1Var = this.M;
            de1Var.getClass();
            RectF rectF = cn.P;
            rectF.set((int) xm3Var.getX(), (int) xm3Var.getY(), x, y);
            de1Var.i = false;
            de1Var.c = 0;
            de1Var.a(rectF);
            if (de1Var.b(motionEvent)) {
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
        upb upbVar = this.s;
        if (i != 1) {
            arrayList4.add(new bn3(hwc.h(i2).e()));
            arrayList = upbVar.g;
        } else {
            arrayList = upbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = km3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != hwc.h(i2).e()) {
                arrayList4.add(new bn3(n));
            }
        }
        int size = arrayList4.size();
        if (!upbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(upbVar.C(z3), size));
        this.j0 = null;
        boolean H = upbVar.H();
        kp kpVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (upbVar.L(hwc.h(i2).e())) {
                String M02 = xo6.M0(2131743246, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        zvc zvcVar = new zvc();
                        spannableStringBuilder.setSpan(zvcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        zvcVar.a = kpVar;
                        zvcVar.n = true;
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
                    M0 = xo6.M0(2131747932, null);
                }
                this.j0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.w0 < cn.M(50.0f)) {
                G = null;
            } else {
                G = xo6.G(max, "Stories", new Object[0]);
            }
            this.j0 = G;
        }
        if (!this.k0) {
            CharSequence charSequence = this.j0;
            if (z && !xo6.a0) {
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
            if (((bn3) arrayList2.get(i4)).c != hwc.h(i2).n || m()) {
                arrayList6.add((bn3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        xm3 xm3Var = this.h;
        xm3 xm3Var2 = this.r;
        if (z) {
            if (this.S == 2) {
                xm3Var2.setItemAnimator(this.d);
                xm3Var.setItemAnimator(null);
            } else {
                xm3Var.setItemAnimator(this.V);
                xm3Var2.setItemAnimator(null);
            }
        } else {
            xm3Var.setItemAnimator(null);
            xm3Var2.setItemAnimator(null);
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
        ws5 ws5Var = this.N;
        if (ws5Var != null) {
            ws5Var.setTranslationY(f);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
