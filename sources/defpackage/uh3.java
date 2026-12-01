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
public abstract class uh3 extends FrameLayout implements jr7, z94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final qh3 F;
    public float F0;
    public final qh3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final nb1 J;
    public float J0;
    public lj5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final wj4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final fd3 S;
    public final b86 T;
    public final hn U;
    public final c6 V;
    public final ImageView W;
    public final qm0 a;
    public final ImageView a0;
    public final int b;
    public final tl b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ph3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final yk3 f0;
    public CharSequence g0;
    public final oh3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public sh3 l0;
    public boolean m0;
    public w69 n;
    public boolean n0;
    public float o0;
    public int p0;
    public th3 q0;
    public final oh3 r;
    public a r0;
    public final dbb s;
    public aw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final i13 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public uh3(Context context, yk3 yk3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new qm0(1, this, q53.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        nj3 nj3Var = (nj3) this;
        qh3 qh3Var = new qh3(nj3Var, false);
        this.F = qh3Var;
        qh3 qh3Var2 = new qh3(nj3Var, true);
        this.G = qh3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        nb1 nb1Var = new nb1(this);
        this.J = nb1Var;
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
        this.x0 = new i13((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        wj4 wj4Var = new wj4(this);
        this.M0 = wj4Var;
        this.b = i2;
        this.f = i;
        this.f0 = yk3Var;
        this.t0 = gl.M(68.0f);
        this.s = fg7.s1(i).O1();
        oh3 oh3Var = new oh3(nj3Var, context, (byte) 0);
        this.h = oh3Var;
        oh3Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        oh3Var.setClipToPadding(false);
        oh3Var.setClipChildren(false);
        nb1Var.h = new lh3(nj3Var, (byte) 0);
        jc jcVar = new jc(nj3Var, (byte) 27);
        nb1Var.l = true;
        nb1Var.j = jcVar;
        oh3Var.j(new tp2(nj3Var, (byte) 6));
        fd3 fd3Var = new fd3();
        this.S = fd3Var;
        fd3Var.C = false;
        fd3Var.n(150L);
        fd3Var.m = false;
        oh3Var.setItemAnimator(fd3Var);
        b86 b86Var = new b86(0, false);
        this.T = b86Var;
        oh3Var.setLayoutManager(b86Var);
        oh3Var.setOnItemClickListener(new u(nj3Var, (byte) 20));
        oh3Var.setOnItemLongClickListener(new ku2(nj3Var, (byte) 22));
        oh3Var.setAdapter(qh3Var);
        addView(oh3Var, uxe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), true, true, false);
        this.U = hnVar;
        hnVar.setGravity(3);
        hnVar.setTextColor(getTextLogoColor());
        hnVar.setTypeface(gl.o());
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        if (!gl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        hnVar.setTextSize(gl.M(f));
        hnVar.setImportantForAccessibility(1);
        hnVar.setFocusableInTouchMode(true);
        addView(hnVar, uxe.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(ve6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232802);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, uxe.c(22.0f, 90));
        tl tlVar = new tl(gl.M(26.0f), null);
        this.b0 = tlVar;
        tlVar.a = true;
        tlVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(tlVar);
        addView(imageView2, uxe.c(40.0f, 40));
        c6 c6Var = new c6(nj3Var, context, wj4Var);
        this.V = c6Var;
        addView(c6Var, uxe.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        oh3 oh3Var2 = new oh3(nj3Var, getContext(), (byte) 1);
        this.r = oh3Var2;
        getContext();
        oh3Var2.setLayoutManager(new b86(0, false));
        oh3Var2.i(new or1((byte) 1));
        ?? fd3Var2 = new fd3();
        this.d = fd3Var2;
        fd3Var2.C = false;
        fd3Var2.m = false;
        oh3Var2.setItemAnimator(fd3Var2);
        oh3Var2.setAdapter(qh3Var2);
        oh3Var2.setClipChildren(false);
        addView(oh3Var2, uxe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(ctb.A8);
        }
        return f(ctb.P8);
    }

    private int getTextLogoColor() {
        return f(ctb.Xl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - gl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                gl.d3(new jh3(this, (byte) 0));
            }
            int i2 = this.P;
            oh3 oh3Var = this.r;
            oh3 oh3Var2 = this.h;
            if (i2 == 0) {
                gl.e0(oh3Var2, new mm0((byte) 7));
                oh3Var.setVisibility(4);
                oh3Var2.setVisibility(0);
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
                        if (((rh3) arrayList2.get(i4)).c != bgc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((rh3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    oh3Var.setVisibility(4);
                    oh3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    oh3Var.setVisibility(0);
                    oh3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    zh7 zh7Var = fg7.s1(i3).O1().K;
                    gl.r(zh7Var);
                    zh7Var.run();
                    aw0 aw0Var = this.s0;
                    if (aw0Var != null) {
                        aw0Var.a();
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
        b86 b86Var = this.T;
        int M02 = b86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        dbb dbbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = b86Var.M0() + 9) < arrayList.size() && dbbVar.D(0, ((rh3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!dbbVar.z) {
                    return;
                }
            } else if (!dbbVar.p) {
                return;
            }
            dbbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = aze.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        hn hnVar = this.U;
        if (hnVar != null) {
            hnVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            hnVar.setVisibility(i3);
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
        if (i == nr7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            gl.d3(new jh3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final th3 e(long j) {
        oh3 oh3Var;
        if (this.P == 2) {
            oh3Var = this.r;
        } else {
            oh3Var = this.h;
        }
        for (int i = 0; i < oh3Var.getChildCount(); i++) {
            View childAt = oh3Var.getChildAt(i);
            if (childAt instanceof th3) {
                th3 th3Var = (th3) childAt;
                if (th3Var.F == j) {
                    return th3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        yk3 yk3Var = this.f0;
        if (yk3Var != null && yk3Var.getResourceProvider() != null) {
            return yk3Var.getThemedColor(i);
        }
        return ctb.w0(null, i, false);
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

    public lj5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(bgc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, lbb.a(this.r), false);
    }

    public final void i(th3 th3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && th3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = th3Var.G;
            dbb dbbVar = this.s;
            if (z2 && !dbbVar.I()) {
                if (!fg7.s1(this.f).k5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (dbbVar.J(th3Var.F) || dbbVar.L(th3Var.F)) {
                TL_stories.PeerStories x = dbbVar.x(th3Var.F);
                long j = th3Var.F;
                aw0 aw0Var = this.s0;
                if (aw0Var != null) {
                    aw0Var.a();
                    this.s0 = null;
                }
                xf2 xf2Var = new xf2(this, th3Var, j, (byte) 20);
                if (z) {
                    xf2Var.run();
                    return;
                }
                aw0 n = tbb.n(x, xf2Var);
                th3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    dbbVar.g0(th3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        ysb ysbVar;
        th3 th3Var;
        vx n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        yk3 yk3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = fg7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            yk3Var.showDialog(new p76(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            oh3 oh3Var = this.h;
            ysbVar = null;
            if (i3 < oh3Var.getChildCount()) {
                th3Var = (th3) oh3Var.getChildAt(i3);
                if (i == 0) {
                    if (th3Var.G) {
                        break;
                    }
                    i3++;
                } else if (th3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                th3Var = null;
                break;
            }
        }
        if (th3Var == null) {
            return;
        }
        if (i != 0) {
            if (yk3Var != null) {
                ysbVar = yk3Var.getResourceProvider();
            }
            ysb ysbVar2 = ysbVar;
            hd hdVar = new hd(3, ysbVar2, getContext());
            hdVar.q(500L);
            fg7.s1(i2).O1().j(j, new u9c(this, hdVar, j, th3Var, (byte) 2), true, ysbVar2);
            return;
        }
        ugb.D(yk3Var.getParentActivity(), i2).R(pgb.c(th3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((rh3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            b86 b86Var = this.T;
            if (i < b86Var.H0()) {
                b86Var.g1(i, 0);
                return true;
            } else if (i > b86Var.L0()) {
                b86Var.h1(i, 0, true);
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
                        public final uh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            uh3 uh3Var = this.b;
                            switch (b) {
                                case 0:
                                    uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.b();
                                    return;
                                case 1:
                                    uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(q53.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final uh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            uh3 uh3Var = this.b;
                            switch (b) {
                                case 0:
                                    uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.b();
                                    return;
                                case 1:
                                    uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.invalidate();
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
                            public final uh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                uh3 uh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        uh3Var.b();
                                        return;
                                    case 1:
                                        uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        uh3Var.invalidate();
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
                            public final uh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                uh3 uh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        uh3Var.b();
                                        return;
                                    case 1:
                                        uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        uh3Var.invalidate();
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
                gl.e0(this.h, new mm0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = bgc.h(this.f).n;
        dbb dbbVar = this.s;
        if (!dbbVar.K(j)) {
            if (!dbbVar.I() || dbbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        lj5 lj5Var = this.K;
        if (lj5Var == null) {
            lj5 lj5Var2 = new lj5(getContext(), 1);
            lj5Var2.i(f(ctb.wj));
            lj5Var2.q(true);
            lj5Var2.L = Layout.Alignment.ALIGN_CENTER;
            lj5Var2.o(0.0f, 29.0f);
            this.K = lj5Var2;
            SpannableStringBuilder O2 = gl.O2(ve6.N0("StoriesPremiumHint2").replace('\n', ' '), ctb.xj, 0, new jh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new cdc(gl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            lj5 lj5Var3 = this.K;
            lj5Var3.h = lj5.a(O2, lj5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(gl.M(8.0f), gl.M(24.0f), gl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, uxe.e(-1, 150, 51));
            }
            lj5Var = this.K;
        }
        if (lj5Var != null) {
            if (lj5Var.W) {
                jx0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        e45 e45Var = tbb.b;
        if (e45Var != null) {
            e45Var.d(ctb.w0(null, ctb.cl, false), ctb.w0(null, ctb.dl, false), 0, 0);
        }
        e45 e45Var2 = tbb.c;
        if (e45Var2 != null) {
            e45Var2.d(ctb.w0(null, ctb.el, false), ctb.w0(null, ctb.fl, false), 0, 0);
        }
        e45[] e45VarArr = tbb.a;
        e45 e45Var3 = e45VarArr[0];
        if (e45Var3 != null) {
            e45Var3.d(ctb.w0(null, ctb.al, false), ctb.w0(null, ctb.bl, false), 0, 0);
        }
        e45 e45Var4 = e45VarArr[1];
        if (e45Var4 != null) {
            e45Var4.d(ctb.w0(null, ctb.Yk, false), ctb.w0(null, ctb.Zk, false), 0, 0);
        }
        if (tbb.d != null) {
            int w0 = ctb.w0(null, ctb.ok, false);
            int w02 = ctb.w0(null, ctb.q7, false);
            tbb.d.d(yn2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        gl.e0(this.h, new kh3(textColor, (byte) 0));
        gl.e0(this.r, new mm0((byte) 9));
        try {
            tl tlVar = this.b0;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(f(ctb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        nr7.f(this.f).b(this, nr7.y5);
        wj4 wj4Var = this.M0;
        wj4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) wj4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.f).n(this, nr7.y5);
        wj4 wj4Var = this.M0;
        wj4Var.a = false;
        ((AnimatorSet) wj4Var.d).cancel();
        aw0 aw0Var = this.s0;
        if (aw0Var != null) {
            aw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!gl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(gl.M(f));
        this.N = gl.M(70.0f);
        gl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = gl.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            oh3 oh3Var = this.r;
            int x = (int) (oh3Var.getX() + M);
            int y = (int) (oh3Var.getY() + oh3Var.getHeight());
            nb1 nb1Var = this.J;
            nb1Var.getClass();
            RectF rectF = gl.P;
            rectF.set((int) oh3Var.getX(), (int) oh3Var.getY(), x, y);
            nb1Var.i = false;
            nb1Var.c = 0;
            nb1Var.a(rectF);
            if (nb1Var.b(motionEvent)) {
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
        dbb dbbVar = this.s;
        if (i != 1) {
            arrayList4.add(new rh3(bgc.h(i2).e()));
            arrayList = dbbVar.g;
        } else {
            arrayList = dbbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != bgc.h(i2).e()) {
                arrayList4.add(new rh3(n));
            }
        }
        int size = arrayList4.size();
        if (!dbbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(dbbVar.C(z3), size));
        this.g0 = null;
        boolean H = dbbVar.H();
        hn hnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (dbbVar.L(bgc.h(i2).e())) {
                String M02 = ve6.M0(2131743447, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        tfc tfcVar = new tfc();
                        spannableStringBuilder.setSpan(tfcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        tfcVar.a = hnVar;
                        tfcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < gl.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = ve6.M0(2131748047, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < gl.M(50.0f)) {
                G = null;
            } else {
                G = ve6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !ve6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            hnVar.c(charSequence, z6, true);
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
            if (((rh3) arrayList2.get(i4)).c != bgc.h(i2).n || m()) {
                arrayList6.add((rh3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        oh3 oh3Var = this.h;
        oh3 oh3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                oh3Var2.setItemAnimator(this.d);
                oh3Var.setItemAnimator(null);
            } else {
                oh3Var.setItemAnimator(this.S);
                oh3Var2.setItemAnimator(null);
            }
        } else {
            oh3Var.setItemAnimator(null);
            oh3Var2.setItemAnimator(null);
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
        this.o0 = f / gl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        lj5 lj5Var = this.K;
        if (lj5Var != null) {
            lj5Var.setTranslationY(f);
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
