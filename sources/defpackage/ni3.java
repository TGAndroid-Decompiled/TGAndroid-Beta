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
public abstract class ni3 extends FrameLayout implements zr7, sa4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ji3 F;
    public float F0;
    public final ji3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final zb1 J;
    public float J0;
    public ek5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final pk4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final yd3 S;
    public final u86 T;
    public final un U;
    public final c6 V;
    public final ImageView W;
    public final cn0 a;
    public final ImageView a0;
    public final int b;
    public final bm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ii3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final rl3 f0;
    public CharSequence g0;
    public final hi3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public li3 l0;
    public boolean m0;
    public p79 n;
    public boolean n0;
    public float o0;
    public int p0;
    public mi3 q0;
    public final hi3 r;
    public a r0;
    public final wbb s;
    public mw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final b23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public ni3(Context context, rl3 rl3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new cn0(1, this, j63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        gk3 gk3Var = (gk3) this;
        ji3 ji3Var = new ji3(gk3Var, false);
        this.F = ji3Var;
        ji3 ji3Var2 = new ji3(gk3Var, true);
        this.G = ji3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        zb1 zb1Var = new zb1(this);
        this.J = zb1Var;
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
        this.x0 = new b23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        pk4 pk4Var = new pk4(this);
        this.M0 = pk4Var;
        this.b = i2;
        this.f = i;
        this.f0 = rl3Var;
        this.t0 = ol.M(68.0f);
        this.s = yg7.s1(i).O1();
        hi3 hi3Var = new hi3(gk3Var, context, (byte) 0);
        this.h = hi3Var;
        hi3Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        hi3Var.setClipToPadding(false);
        hi3Var.setClipChildren(false);
        zb1Var.h = new ei3(gk3Var, (byte) 0);
        rc rcVar = new rc(gk3Var, (byte) 27);
        zb1Var.l = true;
        zb1Var.j = rcVar;
        hi3Var.j(new gq2(gk3Var, (byte) 6));
        yd3 yd3Var = new yd3();
        this.S = yd3Var;
        yd3Var.C = false;
        yd3Var.n(150L);
        yd3Var.m = false;
        hi3Var.setItemAnimator(yd3Var);
        u86 u86Var = new u86(0, false);
        this.T = u86Var;
        hi3Var.setLayoutManager(u86Var);
        hi3Var.setOnItemClickListener(new u(gk3Var, (byte) 20));
        hi3Var.setOnItemLongClickListener(new dv2(gk3Var, (byte) 22));
        hi3Var.setAdapter(ji3Var);
        addView(hi3Var, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        un unVar = new un(getContext(), true, true, false);
        this.U = unVar;
        unVar.setGravity(3);
        unVar.setTextColor(getTextLogoColor());
        unVar.setTypeface(ol.o());
        unVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        if (!ol.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        unVar.setTextSize(ol.M(f));
        unVar.setImportantForAccessibility(1);
        unVar.setFocusableInTouchMode(true);
        addView(unVar, sye.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(of6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232803);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, sye.c(22.0f, 90));
        bm bmVar = new bm(ol.M(26.0f), null);
        this.b0 = bmVar;
        bmVar.a = true;
        bmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(bmVar);
        addView(imageView2, sye.c(40.0f, 40));
        c6 c6Var = new c6(gk3Var, context, pk4Var);
        this.V = c6Var;
        addView(c6Var, sye.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        hi3 hi3Var2 = new hi3(gk3Var, getContext(), (byte) 1);
        this.r = hi3Var2;
        getContext();
        hi3Var2.setLayoutManager(new u86(0, false));
        hi3Var2.i(new bs1((byte) 1));
        ?? yd3Var2 = new yd3();
        this.d = yd3Var2;
        yd3Var2.C = false;
        yd3Var2.m = false;
        hi3Var2.setItemAnimator(yd3Var2);
        hi3Var2.setAdapter(ji3Var2);
        hi3Var2.setClipChildren(false);
        addView(hi3Var2, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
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
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.O = 1.0f - ol.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                ol.d3(new ci3(this, (byte) 0));
            }
            int i2 = this.P;
            hi3 hi3Var = this.r;
            hi3 hi3Var2 = this.h;
            if (i2 == 0) {
                ol.e0(hi3Var2, new ym0((byte) 7));
                hi3Var.setVisibility(4);
                hi3Var2.setVisibility(0);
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
                        if (((ki3) arrayList2.get(i4)).c != xgc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((ki3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    hi3Var.setVisibility(4);
                    hi3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    hi3Var.setVisibility(0);
                    hi3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    mi7 mi7Var = yg7.s1(i3).O1().K;
                    ol.r(mi7Var);
                    mi7Var.run();
                    mw0 mw0Var = this.s0;
                    if (mw0Var != null) {
                        mw0Var.a();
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
        u86 u86Var = this.T;
        int M02 = u86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        wbb wbbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = u86Var.M0() + 9) < arrayList.size() && wbbVar.D(0, ((ki3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!wbbVar.z) {
                    return;
                }
            } else if (!wbbVar.p) {
                return;
            }
            wbbVar.S(z);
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
        un unVar = this.U;
        if (unVar != null) {
            unVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            unVar.setVisibility(i3);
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
        if (i == ds7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            ol.d3(new ci3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final mi3 e(long j) {
        hi3 hi3Var;
        if (this.P == 2) {
            hi3Var = this.r;
        } else {
            hi3Var = this.h;
        }
        for (int i = 0; i < hi3Var.getChildCount(); i++) {
            View childAt = hi3Var.getChildAt(i);
            if (childAt instanceof mi3) {
                mi3 mi3Var = (mi3) childAt;
                if (mi3Var.F == j) {
                    return mi3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        rl3 rl3Var = this.f0;
        if (rl3Var != null && rl3Var.getResourceProvider() != null) {
            return rl3Var.getThemedColor(i);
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

    public ek5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(xgc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, ecb.a(this.r), false);
    }

    public final void i(mi3 mi3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && mi3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = mi3Var.G;
            wbb wbbVar = this.s;
            if (z2 && !wbbVar.I()) {
                if (!yg7.s1(this.f).j5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (wbbVar.J(mi3Var.F) || wbbVar.L(mi3Var.F)) {
                TL_stories.PeerStories x = wbbVar.x(mi3Var.F);
                long j = mi3Var.F;
                mw0 mw0Var = this.s0;
                if (mw0Var != null) {
                    mw0Var.a();
                    this.s0 = null;
                }
                kg2 kg2Var = new kg2(this, mi3Var, j, (byte) 20);
                if (z) {
                    kg2Var.run();
                    return;
                }
                mw0 n = mcb.n(x, kg2Var);
                mi3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    wbbVar.g0(mi3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        rtb rtbVar;
        mi3 mi3Var;
        jy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        rl3 rl3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = yg7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            rl3Var.showDialog(new i86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            hi3 hi3Var = this.h;
            rtbVar = null;
            if (i3 < hi3Var.getChildCount()) {
                mi3Var = (mi3) hi3Var.getChildAt(i3);
                if (i == 0) {
                    if (mi3Var.G) {
                        break;
                    }
                    i3++;
                } else if (mi3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                mi3Var = null;
                break;
            }
        }
        if (mi3Var == null) {
            return;
        }
        if (i != 0) {
            if (rl3Var != null) {
                rtbVar = rl3Var.getResourceProvider();
            }
            rtb rtbVar2 = rtbVar;
            pd pdVar = new pd(3, rtbVar2, getContext());
            pdVar.q(500L);
            yg7.s1(i2).O1().j(j, new pac(this, pdVar, j, mi3Var, (byte) 2), true, rtbVar2);
            return;
        }
        nhb.D(rl3Var.getParentActivity(), i2).R(ihb.c(mi3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((ki3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            u86 u86Var = this.T;
            if (i < u86Var.H0()) {
                u86Var.g1(i, 0);
                return true;
            } else if (i > u86Var.L0()) {
                u86Var.h1(i, 0, true);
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
                        public final ni3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ni3 ni3Var = this.b;
                            switch (b) {
                                case 0:
                                    ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.b();
                                    return;
                                case 1:
                                    ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(j63.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ni3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ni3 ni3Var = this.b;
                            switch (b) {
                                case 0:
                                    ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.b();
                                    return;
                                case 1:
                                    ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.invalidate();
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
                            public final ni3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ni3 ni3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ni3Var.b();
                                        return;
                                    case 1:
                                        ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ni3Var.invalidate();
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
                            public final ni3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ni3 ni3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ni3Var.b();
                                        return;
                                    case 1:
                                        ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ni3Var.invalidate();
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
                ol.e0(this.h, new ym0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = xgc.h(this.f).n;
        wbb wbbVar = this.s;
        if (!wbbVar.K(j)) {
            if (!wbbVar.I() || wbbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ek5 ek5Var = this.K;
        if (ek5Var == null) {
            ek5 ek5Var2 = new ek5(getContext(), 1);
            ek5Var2.i(f(wtb.wj));
            ek5Var2.q(true);
            ek5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ek5Var2.o(0.0f, 29.0f);
            this.K = ek5Var2;
            SpannableStringBuilder O2 = ol.O2(of6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new ci3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new ydc(ol.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ek5 ek5Var3 = this.K;
            ek5Var3.h = ek5.a(O2, ek5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(ol.M(8.0f), ol.M(24.0f), ol.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, sye.e(-1, 150, 51));
            }
            ek5Var = this.K;
        }
        if (ek5Var != null) {
            if (ek5Var.W) {
                vx0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        x45 x45Var = mcb.b;
        if (x45Var != null) {
            x45Var.d(wtb.w0(null, wtb.cl, false), wtb.w0(null, wtb.dl, false), 0, 0);
        }
        x45 x45Var2 = mcb.c;
        if (x45Var2 != null) {
            x45Var2.d(wtb.w0(null, wtb.el, false), wtb.w0(null, wtb.fl, false), 0, 0);
        }
        x45[] x45VarArr = mcb.a;
        x45 x45Var3 = x45VarArr[0];
        if (x45Var3 != null) {
            x45Var3.d(wtb.w0(null, wtb.al, false), wtb.w0(null, wtb.bl, false), 0, 0);
        }
        x45 x45Var4 = x45VarArr[1];
        if (x45Var4 != null) {
            x45Var4.d(wtb.w0(null, wtb.Yk, false), wtb.w0(null, wtb.Zk, false), 0, 0);
        }
        if (mcb.d != null) {
            int w0 = wtb.w0(null, wtb.ok, false);
            int w02 = wtb.w0(null, wtb.q7, false);
            mcb.d.d(lo2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        ol.e0(this.h, new di3(textColor, (byte) 0));
        ol.e0(this.r, new ym0((byte) 9));
        try {
            bm bmVar = this.b0;
            if (bmVar != null) {
                bmVar.k(Integer.valueOf(f(wtb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ds7.f(this.f).b(this, ds7.y5);
        pk4 pk4Var = this.M0;
        pk4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) pk4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.f).n(this, ds7.y5);
        pk4 pk4Var = this.M0;
        pk4Var.a = false;
        ((AnimatorSet) pk4Var.d).cancel();
        mw0 mw0Var = this.s0;
        if (mw0Var != null) {
            mw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!ol.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(ol.M(f));
        this.N = ol.M(70.0f);
        ol.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = ol.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            hi3 hi3Var = this.r;
            int x = (int) (hi3Var.getX() + M);
            int y = (int) (hi3Var.getY() + hi3Var.getHeight());
            zb1 zb1Var = this.J;
            zb1Var.getClass();
            RectF rectF = ol.P;
            rectF.set((int) hi3Var.getX(), (int) hi3Var.getY(), x, y);
            zb1Var.i = false;
            zb1Var.c = 0;
            zb1Var.a(rectF);
            if (zb1Var.b(motionEvent)) {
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
        wbb wbbVar = this.s;
        if (i != 1) {
            arrayList4.add(new ki3(xgc.h(i2).e()));
            arrayList = wbbVar.g;
        } else {
            arrayList = wbbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != xgc.h(i2).e()) {
                arrayList4.add(new ki3(n));
            }
        }
        int size = arrayList4.size();
        if (!wbbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(wbbVar.C(z3), size));
        this.g0 = null;
        boolean H = wbbVar.H();
        un unVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (wbbVar.L(xgc.h(i2).e())) {
                String M02 = of6.M0(2131743441, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        pgc pgcVar = new pgc();
                        spannableStringBuilder.setSpan(pgcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        pgcVar.a = unVar;
                        pgcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < ol.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = of6.M0(2131748044, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < ol.M(50.0f)) {
                G = null;
            } else {
                G = of6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !of6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            unVar.c(charSequence, z6, true);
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
            if (((ki3) arrayList2.get(i4)).c != xgc.h(i2).n || m()) {
                arrayList6.add((ki3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        hi3 hi3Var = this.h;
        hi3 hi3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                hi3Var2.setItemAnimator(this.d);
                hi3Var.setItemAnimator(null);
            } else {
                hi3Var.setItemAnimator(this.S);
                hi3Var2.setItemAnimator(null);
            }
        } else {
            hi3Var.setItemAnimator(null);
            hi3Var2.setItemAnimator(null);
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
        this.o0 = f / ol.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ek5 ek5Var = this.K;
        if (ek5Var != null) {
            ek5Var.setTranslationY(f);
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
