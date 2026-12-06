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
public abstract class ti3 extends FrameLayout implements ut7, wa4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final pi3 F;
    public float F0;
    public final pi3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final fc1 J;
    public float J0;
    public uk5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final dl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ee3 S;
    public final l96 T;
    public final ao U;
    public final c6 V;
    public final ImageView W;
    public final in0 a;
    public final ImageView a0;
    public final int b;
    public final hm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final oi3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final xl3 f0;
    public CharSequence g0;
    public final ni3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public ri3 l0;
    public boolean m0;
    public i99 n;
    public boolean n0;
    public float o0;
    public int p0;
    public si3 q0;
    public final ni3 r;
    public a r0;
    public final vdb s;
    public sw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final g23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public ti3(Context context, xl3 xl3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new in0(1, this, n63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        mk3 mk3Var = (mk3) this;
        pi3 pi3Var = new pi3(mk3Var, false);
        this.F = pi3Var;
        pi3 pi3Var2 = new pi3(mk3Var, true);
        this.G = pi3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        fc1 fc1Var = new fc1(this);
        this.J = fc1Var;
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
        this.x0 = new g23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        dl4 dl4Var = new dl4(this);
        this.M0 = dl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = xl3Var;
        this.t0 = ul.M(68.0f);
        this.s = qh7.s1(i).O1();
        ni3 ni3Var = new ni3(mk3Var, context, (byte) 0);
        this.h = ni3Var;
        ni3Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        ni3Var.setClipToPadding(false);
        ni3Var.setClipChildren(false);
        fc1Var.h = new ki3(mk3Var, (byte) 0);
        uc ucVar = new uc(mk3Var, (byte) 27);
        fc1Var.l = true;
        fc1Var.j = ucVar;
        ni3Var.j(new lq2(mk3Var, (byte) 6));
        ee3 ee3Var = new ee3();
        this.S = ee3Var;
        ee3Var.C = false;
        ee3Var.n(150L);
        ee3Var.m = false;
        ni3Var.setItemAnimator(ee3Var);
        l96 l96Var = new l96(0, false);
        this.T = l96Var;
        ni3Var.setLayoutManager(l96Var);
        ni3Var.setOnItemClickListener(new u(mk3Var, (byte) 20));
        ni3Var.setOnItemLongClickListener(new yv2(mk3Var, (byte) 21));
        ni3Var.setAdapter(pi3Var);
        addView(ni3Var, n0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ao aoVar = new ao(getContext(), true, true, false);
        this.U = aoVar;
        aoVar.setGravity(3);
        aoVar.setTextColor(getTextLogoColor());
        aoVar.setTypeface(ul.o());
        aoVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        if (!ul.Q1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        aoVar.setTextSize(ul.M(f));
        aoVar.setImportantForAccessibility(1);
        aoVar.setFocusableInTouchMode(true);
        addView(aoVar, n0f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(fg6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232807);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, n0f.c(22.0f, 90));
        hm hmVar = new hm(ul.M(26.0f), null);
        this.b0 = hmVar;
        hmVar.a = true;
        hmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(hmVar);
        addView(imageView2, n0f.c(40.0f, 40));
        c6 c6Var = new c6(mk3Var, context, dl4Var);
        this.V = c6Var;
        addView(c6Var, n0f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        ni3 ni3Var2 = new ni3(mk3Var, getContext(), (byte) 1);
        this.r = ni3Var2;
        getContext();
        ni3Var2.setLayoutManager(new l96(0, false));
        ni3Var2.i(new hs1((byte) 1));
        ?? ee3Var2 = new ee3();
        this.d = ee3Var2;
        ee3Var2.C = false;
        ee3Var2.m = false;
        ni3Var2.setItemAnimator(ee3Var2);
        ni3Var2.setAdapter(pi3Var2);
        ni3Var2.setClipChildren(false);
        addView(ni3Var2, n0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(svb.A8);
        }
        return f(svb.P8);
    }

    private int getTextLogoColor() {
        return f(svb.Vl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - ul.T1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                ul.e3(new ii3(this, (byte) 0));
            }
            int i2 = this.P;
            ni3 ni3Var = this.r;
            ni3 ni3Var2 = this.h;
            if (i2 == 0) {
                ul.e0(ni3Var2, new en0((byte) 7));
                ni3Var.setVisibility(4);
                ni3Var2.setVisibility(0);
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
                        if (((qi3) arrayList2.get(i4)).c != uic.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((qi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ni3Var.setVisibility(4);
                    ni3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ni3Var.setVisibility(0);
                    ni3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    ej7 ej7Var = qh7.s1(i3).O1().K;
                    ul.r(ej7Var);
                    ej7Var.run();
                    sw0 sw0Var = this.s0;
                    if (sw0Var != null) {
                        sw0Var.a();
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
        l96 l96Var = this.T;
        int M02 = l96Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        vdb vdbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = l96Var.M0() + 9) < arrayList.size() && vdbVar.D(0, ((qi3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!vdbVar.z) {
                    return;
                }
            } else if (!vdbVar.p) {
                return;
            }
            vdbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = t1f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        ao aoVar = this.U;
        if (aoVar != null) {
            aoVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            aoVar.setVisibility(i3);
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
        if (i == yt7.A5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            ul.e3(new ii3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final si3 e(long j) {
        ni3 ni3Var;
        if (this.P == 2) {
            ni3Var = this.r;
        } else {
            ni3Var = this.h;
        }
        for (int i = 0; i < ni3Var.getChildCount(); i++) {
            View childAt = ni3Var.getChildAt(i);
            if (childAt instanceof si3) {
                si3 si3Var = (si3) childAt;
                if (si3Var.F == j) {
                    return si3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        xl3 xl3Var = this.f0;
        if (xl3Var != null && xl3Var.getResourceProvider() != null) {
            return xl3Var.getThemedColor(i);
        }
        return svb.x0(null, i, false);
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

    public uk5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(uic.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, deb.a(this.r), false);
    }

    public final void i(si3 si3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && si3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = si3Var.G;
            vdb vdbVar = this.s;
            if (z2 && !vdbVar.I()) {
                if (!qh7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (vdbVar.J(si3Var.F) || vdbVar.L(si3Var.F)) {
                TL_stories.PeerStories x = vdbVar.x(si3Var.F);
                long j = si3Var.F;
                sw0 sw0Var = this.s0;
                if (sw0Var != null) {
                    sw0Var.a();
                    this.s0 = null;
                }
                pg2 pg2Var = new pg2(this, si3Var, j, (byte) 20);
                if (z) {
                    pg2Var.run();
                    return;
                }
                sw0 n = meb.n(x, pg2Var);
                si3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    vdbVar.g0(si3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        nvb nvbVar;
        si3 si3Var;
        py n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        xl3 xl3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = qh7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            xl3Var.showDialog(new z86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            ni3 ni3Var = this.h;
            nvbVar = null;
            if (i3 < ni3Var.getChildCount()) {
                si3Var = (si3) ni3Var.getChildAt(i3);
                if (i == 0) {
                    if (si3Var.G) {
                        break;
                    }
                    i3++;
                } else if (si3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                si3Var = null;
                break;
            }
        }
        if (si3Var == null) {
            return;
        }
        if (i != 0) {
            if (xl3Var != null) {
                nvbVar = xl3Var.getResourceProvider();
            }
            nvb nvbVar2 = nvbVar;
            wd wdVar = new wd(3, nvbVar2, getContext());
            wdVar.t(500L);
            qh7.s1(i2).O1().j(j, new jcc(this, wdVar, j, si3Var, (byte) 2), true, nvbVar2);
            return;
        }
        kjb.D(xl3Var.getParentActivity(), i2).R(fjb.c(si3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((qi3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            l96 l96Var = this.T;
            if (i < l96Var.H0()) {
                l96Var.g1(i, 0);
                return true;
            } else if (i > l96Var.L0()) {
                l96Var.h1(i, 0, true);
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
                        public final ti3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ti3 ti3Var = this.b;
                            switch (b) {
                                case 0:
                                    ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.b();
                                    return;
                                case 1:
                                    ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(n63.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final ti3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ti3 ti3Var = this.b;
                            switch (b) {
                                case 0:
                                    ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.b();
                                    return;
                                case 1:
                                    ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.L0 = animatorSet2;
                    animatorSet2.addListener(new a8((byte) 28, this, z2));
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
                            public final ti3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ti3 ti3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ti3Var.b();
                                        return;
                                    case 1:
                                        ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ti3Var.invalidate();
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
                            public final ti3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                ti3 ti3Var = this.b;
                                switch (b) {
                                    case 0:
                                        ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ti3Var.b();
                                        return;
                                    case 1:
                                        ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ti3Var.invalidate();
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
                ul.e0(this.h, new en0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = uic.h(this.f).n;
        vdb vdbVar = this.s;
        if (!vdbVar.K(j)) {
            if (!vdbVar.I() || vdbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        uk5 uk5Var = this.K;
        if (uk5Var == null) {
            uk5 uk5Var2 = new uk5(getContext(), 1);
            uk5Var2.i(f(svb.uj));
            uk5Var2.q(true);
            uk5Var2.L = Layout.Alignment.ALIGN_CENTER;
            uk5Var2.o(0.0f, 29.0f);
            this.K = uk5Var2;
            SpannableStringBuilder P2 = ul.P2(fg6.N0("StoriesPremiumHint2").replace('\n', ' '), svb.vj, 0, new ii3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) P2.getSpans(0, P2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                P2.setSpan(new vfc(ul.o()), P2.getSpanStart(clickableSpanArr[0]), P2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            uk5 uk5Var3 = this.K;
            uk5Var3.h = uk5.a(P2, uk5Var3.getTextPaint());
            this.K.u(P2);
            this.K.setPadding(ul.M(8.0f), ul.M(24.0f), ul.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, n0f.e(-1, 150, 51));
            }
            uk5Var = this.K;
        }
        if (uk5Var != null) {
            if (uk5Var.W) {
                by0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        n55 n55Var = meb.b;
        if (n55Var != null) {
            n55Var.d(svb.x0(null, svb.al, false), svb.x0(null, svb.bl, false), 0, 0);
        }
        n55 n55Var2 = meb.c;
        if (n55Var2 != null) {
            n55Var2.d(svb.x0(null, svb.cl, false), svb.x0(null, svb.dl, false), 0, 0);
        }
        n55[] n55VarArr = meb.a;
        n55 n55Var3 = n55VarArr[0];
        if (n55Var3 != null) {
            n55Var3.d(svb.x0(null, svb.Yk, false), svb.x0(null, svb.Zk, false), 0, 0);
        }
        n55 n55Var4 = n55VarArr[1];
        if (n55Var4 != null) {
            n55Var4.d(svb.x0(null, svb.Wk, false), svb.x0(null, svb.Xk, false), 0, 0);
        }
        if (meb.d != null) {
            int x0 = svb.x0(null, svb.mk, false);
            int x02 = svb.x0(null, svb.q7, false);
            meb.d.d(qo2.f(0.25f, x0, x02), x02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        ul.e0(this.h, new ji3(textColor, (byte) 0));
        ul.e0(this.r, new en0((byte) 9));
        try {
            hm hmVar = this.b0;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(f(svb.oi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        yt7.f(this.f).b(this, yt7.A5);
        dl4 dl4Var = this.M0;
        dl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) dl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.f).n(this, yt7.A5);
        dl4 dl4Var = this.M0;
        dl4Var.a = false;
        ((AnimatorSet) dl4Var.d).cancel();
        sw0 sw0Var = this.s0;
        if (sw0Var != null) {
            sw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!ul.Q1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(ul.M(f));
        this.N = ul.M(70.0f);
        ul.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = ul.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            ni3 ni3Var = this.r;
            int x = (int) (ni3Var.getX() + M);
            int y = (int) (ni3Var.getY() + ni3Var.getHeight());
            fc1 fc1Var = this.J;
            fc1Var.getClass();
            RectF rectF = ul.P;
            rectF.set((int) ni3Var.getX(), (int) ni3Var.getY(), x, y);
            fc1Var.i = false;
            fc1Var.c = 0;
            fc1Var.a(rectF);
            if (fc1Var.b(motionEvent)) {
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
        vdb vdbVar = this.s;
        if (i != 1) {
            arrayList4.add(new qi3(uic.h(i2).e()));
            arrayList = vdbVar.g;
        } else {
            arrayList = vdbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != uic.h(i2).e()) {
                arrayList4.add(new qi3(n));
            }
        }
        int size = arrayList4.size();
        if (!vdbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(vdbVar.C(z3), size));
        this.g0 = null;
        boolean H = vdbVar.H();
        ao aoVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (vdbVar.L(uic.h(i2).e())) {
                String M02 = fg6.M0(2131743397, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        mic micVar = new mic();
                        spannableStringBuilder.setSpan(micVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        micVar.a = aoVar;
                        micVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < ul.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = fg6.M0(2131748045, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < ul.M(50.0f)) {
                G = null;
            } else {
                G = fg6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !fg6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            aoVar.c(charSequence, z6, true);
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
            if (((qi3) arrayList2.get(i4)).c != uic.h(i2).n || m()) {
                arrayList6.add((qi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ni3 ni3Var = this.h;
        ni3 ni3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                ni3Var2.setItemAnimator(this.d);
                ni3Var.setItemAnimator(null);
            } else {
                ni3Var.setItemAnimator(this.S);
                ni3Var2.setItemAnimator(null);
            }
        } else {
            ni3Var.setItemAnimator(null);
            ni3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 1) {
            d();
        }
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
        this.o0 = f / ul.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        uk5 uk5Var = this.K;
        if (uk5Var != null) {
            uk5Var.setTranslationY(f);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
