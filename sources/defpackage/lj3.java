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
public abstract class lj3 extends FrameLayout implements qv7, qb4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final hj3 F;
    public float F0;
    public final hj3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final nc1 J;
    public float J0;
    public xm5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final wl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ve3 S;
    public final qb6 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final on0 a;
    public final ImageView a0;
    public final int b;
    public final om b0;
    public final Drawable c;
    public final ArrayList c0;
    public final gj3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final om3 f0;
    public CharSequence g0;
    public final fj3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public jj3 l0;
    public boolean m0;
    public lb9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public kj3 q0;
    public final fj3 r;
    public a r0;
    public final egb s;
    public ww0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final v23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public lj3(Context context, om3 om3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new on0(1, this, f73.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        dl3 dl3Var = (dl3) this;
        hj3 hj3Var = new hj3(dl3Var, false);
        this.F = hj3Var;
        hj3 hj3Var2 = new hj3(dl3Var, true);
        this.G = hj3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        nc1 nc1Var = new nc1(this);
        this.J = nc1Var;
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
        this.x0 = new v23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        wl4 wl4Var = new wl4(this);
        this.M0 = wl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = om3Var;
        this.t0 = bm.M(68.0f);
        this.s = oj7.s1(i).O1();
        fj3 fj3Var = new fj3(dl3Var, context, (byte) 0);
        this.h = fj3Var;
        fj3Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        fj3Var.setClipToPadding(false);
        fj3Var.setClipChildren(false);
        nc1Var.h = new cj3(dl3Var, (byte) 0);
        vc vcVar = new vc(dl3Var, (byte) 27);
        nc1Var.l = true;
        nc1Var.j = vcVar;
        fj3Var.k(new br2(dl3Var, (byte) 6));
        ve3 ve3Var = new ve3();
        this.S = ve3Var;
        ve3Var.C = false;
        ve3Var.n(150L);
        ve3Var.m = false;
        fj3Var.setItemAnimator(ve3Var);
        qb6 qb6Var = new qb6(0, false);
        this.T = qb6Var;
        fj3Var.setLayoutManager(qb6Var);
        fj3Var.setOnItemClickListener(new u(dl3Var, (byte) 20));
        fj3Var.setOnItemLongClickListener(new ow2(dl3Var, (byte) 21));
        fj3Var.setAdapter(hj3Var);
        addView(fj3Var, l3f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(bm.o());
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        if (!bm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        joVar.setTextSize(bm.M(f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, l3f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(ki6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232810);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, l3f.c(22.0f, 90));
        om omVar = new om(bm.M(26.0f), null);
        this.b0 = omVar;
        omVar.a = true;
        omVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(omVar);
        addView(imageView2, l3f.c(40.0f, 40));
        c6 c6Var = new c6(dl3Var, context, wl4Var);
        this.V = c6Var;
        addView(c6Var, l3f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.c = getContext().getDrawable(2131232237);
        fj3 fj3Var2 = new fj3(dl3Var, getContext(), (byte) 1);
        this.r = fj3Var2;
        getContext();
        fj3Var2.setLayoutManager(new qb6(0, false));
        fj3Var2.i(new js1((byte) 1));
        ?? ve3Var2 = new ve3();
        this.d = ve3Var2;
        ve3Var2.C = false;
        ve3Var2.m = false;
        fj3Var2.setItemAnimator(ve3Var2);
        fj3Var2.setAdapter(hj3Var2);
        fj3Var2.setClipChildren(false);
        addView(fj3Var2, l3f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(gyb.u8);
        }
        return f(gyb.J8);
    }

    private int getTextLogoColor() {
        return f(gyb.Pl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - bm.U1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                bm.f3(new aj3(this, (byte) 0));
            }
            int i2 = this.P;
            fj3 fj3Var = this.r;
            fj3 fj3Var2 = this.h;
            if (i2 == 0) {
                bm.e0(fj3Var2, new jn0((byte) 7));
                fj3Var.setVisibility(4);
                fj3Var2.setVisibility(0);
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
                        if (((ij3) arrayList2.get(i4)).c != ilc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((ij3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    fj3Var.setVisibility(4);
                    fj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    fj3Var.setVisibility(0);
                    fj3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    mi7 mi7Var = oj7.s1(i3).O1().K;
                    bm.r(mi7Var);
                    mi7Var.run();
                    ww0 ww0Var = this.s0;
                    if (ww0Var != null) {
                        ww0Var.a();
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
        qb6 qb6Var = this.T;
        int M02 = qb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        egb egbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = qb6Var.M0() + 9) < arrayList.size() && egbVar.D(0, ((ij3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!egbVar.z) {
                    return;
                }
            } else if (!egbVar.p) {
                return;
            }
            egbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = q4f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        jo joVar = this.U;
        if (joVar != null) {
            joVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            joVar.setVisibility(i3);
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
        if (i == uv7.A5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            bm.f3(new aj3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final kj3 e(long j) {
        fj3 fj3Var;
        if (this.P == 2) {
            fj3Var = this.r;
        } else {
            fj3Var = this.h;
        }
        for (int i = 0; i < fj3Var.getChildCount(); i++) {
            View childAt = fj3Var.getChildAt(i);
            if (childAt instanceof kj3) {
                kj3 kj3Var = (kj3) childAt;
                if (kj3Var.F == j) {
                    return kj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        om3 om3Var = this.f0;
        if (om3Var != null && om3Var.getResourceProvider() != null) {
            return om3Var.getThemedColor(i);
        }
        return gyb.v0(null, i, false);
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

    public xm5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(ilc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, mgb.a(this.r), false);
    }

    public final void i(kj3 kj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && kj3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = kj3Var.G;
            egb egbVar = this.s;
            if (z2 && !egbVar.I()) {
                if (!oj7.s1(this.f).l5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (egbVar.J(kj3Var.F) || egbVar.L(kj3Var.F)) {
                TL_stories.PeerStories x = egbVar.x(kj3Var.F);
                long j = kj3Var.F;
                ww0 ww0Var = this.s0;
                if (ww0Var != null) {
                    ww0Var.a();
                    this.s0 = null;
                }
                bh2 bh2Var = new bh2(this, kj3Var, j, (byte) 20);
                if (z) {
                    bh2Var.run();
                    return;
                }
                ww0 n = ugb.n(x, bh2Var);
                kj3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    egbVar.g0(kj3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        cyb cybVar;
        kj3 kj3Var;
        uy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om3 om3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = oj7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            om3Var.showDialog(new eb6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            fj3 fj3Var = this.h;
            cybVar = null;
            if (i3 < fj3Var.getChildCount()) {
                kj3Var = (kj3) fj3Var.getChildAt(i3);
                if (i == 0) {
                    if (kj3Var.G) {
                        break;
                    }
                    i3++;
                } else if (kj3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                kj3Var = null;
                break;
            }
        }
        if (kj3Var == null) {
            return;
        }
        if (i != 0) {
            if (om3Var != null) {
                cybVar = om3Var.getResourceProvider();
            }
            cyb cybVar2 = cybVar;
            de deVar = new de(3, cybVar2, getContext());
            deVar.r(500L);
            oj7.s1(i2).O1().j(j, new bfc(this, deVar, j, kj3Var, (byte) 2), true, cybVar2);
            return;
        }
        zlb.D(om3Var.getParentActivity(), i2).R(ulb.c(kj3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((ij3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            qb6 qb6Var = this.T;
            if (i < qb6Var.H0()) {
                qb6Var.g1(i, 0);
                return true;
            } else if (i > qb6Var.L0()) {
                qb6Var.h1(i, 0, true);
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
                        public final lj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            lj3 lj3Var = this.b;
                            switch (b) {
                                case 0:
                                    lj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lj3Var.b();
                                    return;
                                case 1:
                                    lj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    lj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    lj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lj3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(f73.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final lj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            lj3 lj3Var = this.b;
                            switch (b) {
                                case 0:
                                    lj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lj3Var.b();
                                    return;
                                case 1:
                                    lj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    lj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    lj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lj3Var.invalidate();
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
                            public final lj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                lj3 lj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        lj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        lj3Var.b();
                                        return;
                                    case 1:
                                        lj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        lj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        lj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        lj3Var.invalidate();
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
                            public final lj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                lj3 lj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        lj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        lj3Var.b();
                                        return;
                                    case 1:
                                        lj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        lj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        lj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        lj3Var.invalidate();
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
                bm.e0(this.h, new jn0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = ilc.h(this.f).n;
        egb egbVar = this.s;
        if (!egbVar.K(j)) {
            if (!egbVar.I() || egbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        xm5 xm5Var = this.K;
        if (xm5Var == null) {
            xm5 xm5Var2 = new xm5(getContext(), 1);
            xm5Var2.i(f(gyb.oj));
            xm5Var2.q(true);
            xm5Var2.L = Layout.Alignment.ALIGN_CENTER;
            xm5Var2.o(0.0f, 29.0f);
            this.K = xm5Var2;
            SpannableStringBuilder Q2 = bm.Q2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), gyb.pj, 0, new aj3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new hic(bm.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            xm5 xm5Var3 = this.K;
            xm5Var3.h = xm5.a(Q2, xm5Var3.getTextPaint());
            this.K.u(Q2);
            this.K.setPadding(bm.M(8.0f), bm.M(24.0f), bm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, l3f.e(-1, 150, 51));
            }
            xm5Var = this.K;
        }
        if (xm5Var != null) {
            if (xm5Var.W) {
                gy0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        m75 m75Var = ugb.b;
        if (m75Var != null) {
            m75Var.d(gyb.v0(null, gyb.Uk, false), gyb.v0(null, gyb.Vk, false), 0, 0);
        }
        m75 m75Var2 = ugb.c;
        if (m75Var2 != null) {
            m75Var2.d(gyb.v0(null, gyb.Wk, false), gyb.v0(null, gyb.Xk, false), 0, 0);
        }
        m75[] m75VarArr = ugb.a;
        m75 m75Var3 = m75VarArr[0];
        if (m75Var3 != null) {
            m75Var3.d(gyb.v0(null, gyb.Sk, false), gyb.v0(null, gyb.Tk, false), 0, 0);
        }
        m75 m75Var4 = m75VarArr[1];
        if (m75Var4 != null) {
            m75Var4.d(gyb.v0(null, gyb.Qk, false), gyb.v0(null, gyb.Rk, false), 0, 0);
        }
        if (ugb.d != null) {
            int v0 = gyb.v0(null, gyb.gk, false);
            int v02 = gyb.v0(null, gyb.k7, false);
            ugb.d.d(hp2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        bm.e0(this.h, new bj3(textColor, (byte) 0));
        bm.e0(this.r, new jn0((byte) 9));
        try {
            om omVar = this.b0;
            if (omVar != null) {
                omVar.k(Integer.valueOf(f(gyb.ii)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        uv7.f(this.f).b(this, uv7.A5);
        wl4 wl4Var = this.M0;
        wl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) wl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.f).n(this, uv7.A5);
        wl4 wl4Var = this.M0;
        wl4Var.a = false;
        ((AnimatorSet) wl4Var.d).cancel();
        ww0 ww0Var = this.s0;
        if (ww0Var != null) {
            ww0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!bm.R1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(bm.M(f));
        this.N = bm.M(70.0f);
        bm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = bm.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            fj3 fj3Var = this.r;
            int x = (int) (fj3Var.getX() + M);
            int y = (int) (fj3Var.getY() + fj3Var.getHeight());
            nc1 nc1Var = this.J;
            nc1Var.getClass();
            RectF rectF = bm.P;
            rectF.set((int) fj3Var.getX(), (int) fj3Var.getY(), x, y);
            nc1Var.i = false;
            nc1Var.c = 0;
            nc1Var.a(rectF);
            if (nc1Var.b(motionEvent)) {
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
        egb egbVar = this.s;
        if (i != 1) {
            arrayList4.add(new ij3(ilc.h(i2).e()));
            arrayList = egbVar.g;
        } else {
            arrayList = egbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = si3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != ilc.h(i2).e()) {
                arrayList4.add(new ij3(n));
            }
        }
        int size = arrayList4.size();
        if (!egbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(egbVar.C(z3), size));
        this.g0 = null;
        boolean H = egbVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (egbVar.L(ilc.h(i2).e())) {
                String M02 = ki6.M0(2131743358, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        zkc zkcVar = new zkc();
                        spannableStringBuilder.setSpan(zkcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        zkcVar.a = joVar;
                        zkcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < bm.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = ki6.M0(2131748012, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < bm.M(50.0f)) {
                G = null;
            } else {
                G = ki6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !ki6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            joVar.c(charSequence, z6, true);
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
            if (((ij3) arrayList2.get(i4)).c != ilc.h(i2).n || m()) {
                arrayList6.add((ij3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        fj3 fj3Var = this.h;
        fj3 fj3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                fj3Var2.setItemAnimator(this.d);
                fj3Var.setItemAnimator(null);
            } else {
                fj3Var.setItemAnimator(this.S);
                fj3Var2.setItemAnimator(null);
            }
        } else {
            fj3Var.setItemAnimator(null);
            fj3Var2.setItemAnimator(null);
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
        this.o0 = f / bm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        xm5 xm5Var = this.K;
        if (xm5Var != null) {
            xm5Var.setTranslationY(f);
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
