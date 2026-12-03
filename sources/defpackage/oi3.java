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
public abstract class oi3 extends FrameLayout implements as7, ta4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ki3 F;
    public float F0;
    public final ki3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final ac1 J;
    public float J0;
    public gk5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final qk4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final zd3 S;
    public final w86 T;
    public final vn U;
    public final c6 V;
    public final ImageView W;
    public final dn0 a;
    public final ImageView a0;
    public final int b;
    public final cm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ji3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final sl3 f0;
    public CharSequence g0;
    public final ii3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public mi3 l0;
    public boolean m0;
    public q79 n;
    public boolean n0;
    public float o0;
    public int p0;
    public ni3 q0;
    public final ii3 r;
    public a r0;
    public final xbb s;
    public nw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final c23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public oi3(Context context, sl3 sl3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new dn0(1, this, k63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        hk3 hk3Var = (hk3) this;
        ki3 ki3Var = new ki3(hk3Var, false);
        this.F = ki3Var;
        ki3 ki3Var2 = new ki3(hk3Var, true);
        this.G = ki3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        ac1 ac1Var = new ac1(this);
        this.J = ac1Var;
        this.O = -1.0f;
        this.P = -1;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = -1.0f;
        this.m0 = true;
        this.u0 = 1.0f;
        this.v0 = 0.95f;
        this.w0 = 0.9f;
        this.x0 = new c23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        qk4 qk4Var = new qk4(this);
        this.M0 = qk4Var;
        this.b = i2;
        this.f = i;
        this.f0 = sl3Var;
        this.t0 = pl.M(68.0f);
        this.s = ah7.s1(i).O1();
        ii3 ii3Var = new ii3(hk3Var, context, (byte) 0);
        this.h = ii3Var;
        ii3Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        ii3Var.setClipToPadding(false);
        ii3Var.setClipChildren(false);
        ac1Var.h = new fi3(hk3Var, (byte) 0);
        sc scVar = new sc(hk3Var, (byte) 27);
        ac1Var.l = true;
        ac1Var.j = scVar;
        ii3Var.j(new hq2(hk3Var, (byte) 6));
        zd3 zd3Var = new zd3();
        this.S = zd3Var;
        zd3Var.C = false;
        zd3Var.n(150L);
        zd3Var.m = false;
        ii3Var.setItemAnimator(zd3Var);
        w86 w86Var = new w86(0, false);
        this.T = w86Var;
        ii3Var.setLayoutManager(w86Var);
        ii3Var.setOnItemClickListener(new u(hk3Var, (byte) 20));
        ii3Var.setOnItemLongClickListener(new ev2(hk3Var, (byte) 22));
        ii3Var.setAdapter(ki3Var);
        addView(ii3Var, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), true, true, false);
        this.U = vnVar;
        vnVar.setGravity(3);
        vnVar.setTextColor(getTextLogoColor());
        vnVar.setTypeface(pl.o());
        vnVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        if (!pl.Q1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        vnVar.setTextSize(pl.M(f));
        vnVar.setImportantForAccessibility(1);
        vnVar.setFocusableInTouchMode(true);
        addView(vnVar, sye.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(qf6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232803);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, sye.c(22.0f, 90));
        cm cmVar = new cm(pl.M(26.0f), null);
        this.b0 = cmVar;
        cmVar.a = true;
        cmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cmVar);
        addView(imageView2, sye.c(40.0f, 40));
        c6 c6Var = new c6(hk3Var, context, qk4Var);
        this.V = c6Var;
        addView(c6Var, sye.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        ii3 ii3Var2 = new ii3(hk3Var, getContext(), (byte) 1);
        this.r = ii3Var2;
        getContext();
        ii3Var2.setLayoutManager(new w86(0, false));
        ii3Var2.i(new cs1((byte) 1));
        ?? zd3Var2 = new zd3();
        this.d = zd3Var2;
        zd3Var2.C = false;
        zd3Var2.m = false;
        ii3Var2.setItemAnimator(zd3Var2);
        ii3Var2.setAdapter(ki3Var2);
        ii3Var2.setClipChildren(false);
        addView(ii3Var2, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(wtb.A8);
        }
        return f(wtb.P8);
    }

    private int getTextLogoColor() {
        return f(wtb.Xl);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.O = 1.0f - pl.T1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        if (f == 1.0f) {
            i = 2;
        } else if (f != 0.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                pl.e3(new di3(this, (byte) 0));
            }
            int i2 = this.P;
            ii3 ii3Var = this.r;
            ii3 ii3Var2 = this.h;
            if (i2 == 0) {
                pl.e0(ii3Var2, new zm0((byte) 7));
                ii3Var.setVisibility(4);
                ii3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.N0) {
                    this.N0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.R;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((li3) arrayList2.get(i4)).c != ygc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((li3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ii3Var.setVisibility(4);
                    ii3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ii3Var.setVisibility(0);
                    ii3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    oi7 oi7Var = ah7.s1(i3).O1().K;
                    pl.r(oi7Var);
                    oi7Var.run();
                    nw0 nw0Var = this.s0;
                    if (nw0Var != null) {
                        nw0Var.a();
                        this.s0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        w86 w86Var = this.T;
        int M02 = w86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        xbb xbbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = w86Var.M0() + 9) < arrayList.size() && xbbVar.D(0, ((li3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!xbbVar.z) {
                    return;
                }
            } else if (!xbbVar.p) {
                return;
            }
            xbbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = yze.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        vn vnVar = this.U;
        if (vnVar != null) {
            vnVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            vnVar.setVisibility(i3);
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            if (f4 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        c6 c6Var = this.V;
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
        if (i == es7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            pl.e3(new di3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final ni3 e(long j) {
        ii3 ii3Var;
        if (this.P == 2) {
            ii3Var = this.r;
        } else {
            ii3Var = this.h;
        }
        for (int i = 0; i < ii3Var.getChildCount(); i++) {
            View childAt = ii3Var.getChildAt(i);
            if (childAt instanceof ni3) {
                ni3 ni3Var = (ni3) childAt;
                if (ni3Var.F == j) {
                    return ni3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        sl3 sl3Var = this.f0;
        if (sl3Var != null && sl3Var.getResourceProvider() != null) {
            return sl3Var.getThemedColor(i);
        }
        return wtb.w0(null, i, false);
    }

    public final boolean g() {
        int i = this.P;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public float getCollapsedProgress() {
        return this.O;
    }

    public float getOverScrollCoef() {
        return this.u0;
    }

    public gk5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(ygc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, fcb.a(this.r), false);
    }

    public final void i(ni3 ni3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && ni3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = ni3Var.G;
            xbb xbbVar = this.s;
            if (z2 && !xbbVar.I()) {
                if (!ah7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (xbbVar.J(ni3Var.F) || xbbVar.L(ni3Var.F)) {
                TL_stories.PeerStories x = xbbVar.x(ni3Var.F);
                long j = ni3Var.F;
                nw0 nw0Var = this.s0;
                if (nw0Var != null) {
                    nw0Var.a();
                    this.s0 = null;
                }
                lg2 lg2Var = new lg2(this, ni3Var, j, (byte) 20);
                if (z) {
                    lg2Var.run();
                    return;
                }
                nw0 n = ocb.n(x, lg2Var);
                ni3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    xbbVar.g0(ni3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        stb stbVar;
        ni3 ni3Var;
        ky n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        sl3 sl3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = ah7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            sl3Var.showDialog(new k86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            ii3 ii3Var = this.h;
            stbVar = null;
            if (i3 < ii3Var.getChildCount()) {
                ni3Var = (ni3) ii3Var.getChildAt(i3);
                if (i == 0) {
                    if (ni3Var.G) {
                        break;
                    }
                    i3++;
                } else if (ni3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                ni3Var = null;
                break;
            }
        }
        if (ni3Var == null) {
            return;
        }
        if (i != 0) {
            if (sl3Var != null) {
                stbVar = sl3Var.getResourceProvider();
            }
            stb stbVar2 = stbVar;
            qd qdVar = new qd(3, stbVar2, getContext());
            qdVar.q(500L);
            ah7.s1(i2).O1().j(j, new qac(this, qdVar, j, ni3Var, (byte) 2), true, stbVar2);
            return;
        }
        ohb.D(sl3Var.getParentActivity(), i2).R(jhb.c(ni3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((li3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            w86 w86Var = this.T;
            if (i < w86Var.H0()) {
                w86Var.g1(i, 0);
                return true;
            } else if (i > w86Var.L0()) {
                w86Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        boolean z2;
        float f2;
        float f3;
        if (this.d0 != f) {
            this.d0 = f;
            b();
            if (f > this.C0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != this.B0) {
                this.B0 = z2;
                AnimatorSet animatorSet = this.L0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.L0.cancel();
                    this.L0 = null;
                }
                float f4 = 1.0f;
                if (z) {
                    float f5 = this.e0;
                    if (z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f2);
                    this.D0 = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final oi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            oi3 oi3Var = this.b;
                            switch (b) {
                                case 0:
                                    oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.b();
                                    return;
                                case 1:
                                    oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(k63.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final oi3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            oi3 oi3Var = this.b;
                            switch (b) {
                                case 0:
                                    oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.b();
                                    return;
                                case 1:
                                    oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.L0 = animatorSet2;
                    animatorSet2.addListener(new y7((byte) 28, this, z2));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.D0);
                    arrayList.add(this.G0);
                    if (this.B0) {
                        this.L0.setDuration(1000L);
                        float f7 = this.e0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f7, f4);
                        this.E0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final oi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                oi3 oi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        oi3Var.b();
                                        return;
                                    case 1:
                                        oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        oi3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.v0);
                        this.K0 = overshootInterpolator;
                        this.E0.setInterpolator(overshootInterpolator);
                        this.E0.setDuration(750L);
                        arrayList.add(this.E0);
                    } else {
                        float f8 = this.e0;
                        if (!z2) {
                            f4 = 0.0f;
                        }
                        this.I0 = ValueAnimator.ofFloat(f8, f4);
                        this.I0.setInterpolator(new OvershootInterpolator(this.w0));
                        this.I0.setDuration(350L);
                        this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final oi3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                oi3 oi3Var = this.b;
                                switch (b) {
                                    case 0:
                                        oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        oi3Var.b();
                                        return;
                                    case 1:
                                        oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        oi3Var.invalidate();
                                        return;
                                }
                            }
                        });
                        arrayList.add(this.I0);
                    }
                    this.L0.playTogether(arrayList);
                    this.L0.start();
                    return;
                }
                if (!z2) {
                    f4 = 0.0f;
                }
                this.e0 = f4;
                b();
                pl.e0(this.h, new zm0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = ygc.h(this.f).n;
        xbb xbbVar = this.s;
        if (!xbbVar.K(j)) {
            if (!xbbVar.I() || xbbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        gk5 gk5Var = this.K;
        if (gk5Var == null) {
            gk5 gk5Var2 = new gk5(getContext(), 1);
            gk5Var2.i(f(wtb.wj));
            gk5Var2.q(true);
            gk5Var2.L = Layout.Alignment.ALIGN_CENTER;
            gk5Var2.o(0.0f, 29.0f);
            this.K = gk5Var2;
            SpannableStringBuilder P2 = pl.P2(qf6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new di3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) P2.getSpans(0, P2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                P2.setSpan(new zdc(pl.o()), P2.getSpanStart(clickableSpanArr[0]), P2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            gk5 gk5Var3 = this.K;
            gk5Var3.h = gk5.a(P2, gk5Var3.getTextPaint());
            this.K.u(P2);
            this.K.setPadding(pl.M(8.0f), pl.M(24.0f), pl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, sye.e(-1, 150, 51));
            }
            gk5Var = this.K;
        }
        if (gk5Var != null) {
            if (gk5Var.W) {
                wx0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        z45 z45Var = ocb.b;
        if (z45Var != null) {
            z45Var.d(wtb.w0(null, wtb.cl, false), wtb.w0(null, wtb.dl, false), 0, 0);
        }
        z45 z45Var2 = ocb.c;
        if (z45Var2 != null) {
            z45Var2.d(wtb.w0(null, wtb.el, false), wtb.w0(null, wtb.fl, false), 0, 0);
        }
        z45[] z45VarArr = ocb.a;
        z45 z45Var3 = z45VarArr[0];
        if (z45Var3 != null) {
            z45Var3.d(wtb.w0(null, wtb.al, false), wtb.w0(null, wtb.bl, false), 0, 0);
        }
        z45 z45Var4 = z45VarArr[1];
        if (z45Var4 != null) {
            z45Var4.d(wtb.w0(null, wtb.Yk, false), wtb.w0(null, wtb.Zk, false), 0, 0);
        }
        if (ocb.d != null) {
            int w0 = wtb.w0(null, wtb.ok, false);
            int w02 = wtb.w0(null, wtb.q7, false);
            ocb.d.d(mo2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pl.e0(this.h, new ei3(textColor, (byte) 0));
        pl.e0(this.r, new zm0((byte) 9));
        try {
            cm cmVar = this.b0;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(f(wtb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        es7.f(this.f).b(this, es7.y5);
        qk4 qk4Var = this.M0;
        qk4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) qk4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.f).n(this, es7.y5);
        qk4 qk4Var = this.M0;
        qk4Var.a = false;
        ((AnimatorSet) qk4Var.d).cancel();
        nw0 nw0Var = this.s0;
        if (nw0Var != null) {
            nw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!pl.Q1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(pl.M(f));
        this.N = pl.M(70.0f);
        pl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = pl.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            ii3 ii3Var = this.r;
            int x = (int) (ii3Var.getX() + M);
            int y = (int) (ii3Var.getY() + ii3Var.getHeight());
            ac1 ac1Var = this.J;
            ac1Var.getClass();
            RectF rectF = pl.P;
            rectF.set((int) ii3Var.getX(), (int) ii3Var.getY(), x, y);
            ac1Var.i = false;
            ac1Var.c = 0;
            ac1Var.a(rectF);
            if (ac1Var.b(motionEvent)) {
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
        if ((this.P == 1 || this.o0 != 0.0f) && !z2) {
            this.L = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.E;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        xbb xbbVar = this.s;
        if (i != 1) {
            arrayList4.add(new li3(ygc.h(i2).e()));
            arrayList = xbbVar.g;
        } else {
            arrayList = xbbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != ygc.h(i2).e()) {
                arrayList4.add(new li3(n));
            }
        }
        int size = arrayList4.size();
        if (!xbbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(xbbVar.C(z3), size));
        this.g0 = null;
        boolean H = xbbVar.H();
        vn vnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (xbbVar.L(ygc.h(i2).e())) {
                String M02 = qf6.M0(2131743439, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        qgc qgcVar = new qgc();
                        spannableStringBuilder.setSpan(qgcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qgcVar.a = vnVar;
                        qgcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < pl.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = qf6.M0(2131748044, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < pl.M(50.0f)) {
                G = null;
            } else {
                G = qf6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !qf6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            vnVar.c(charSequence, z6, true);
        } else {
            z4 = true;
        }
        if (TextUtils.isEmpty(this.g0) && !this.h0) {
            z5 = false;
        } else {
            z5 = z4;
        }
        this.a.a(z5, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((li3) arrayList2.get(i4)).c != ygc.h(i2).n || m()) {
                arrayList6.add((li3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ii3 ii3Var = this.h;
        ii3 ii3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                ii3Var2.setItemAnimator(this.d);
                ii3Var.setItemAnimator(null);
            } else {
                ii3Var.setItemAnimator(this.S);
                ii3Var2.setItemAnimator(null);
            }
        } else {
            ii3Var.setItemAnimator(null);
            ii3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.r0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.M != i) {
            this.M = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.t0 = f;
    }

    public void setOverscroll(float f) {
        this.o0 = f / pl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        gk5 gk5Var = this.K;
        if (gk5Var != null) {
            gk5Var.setTranslationY(f);
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
