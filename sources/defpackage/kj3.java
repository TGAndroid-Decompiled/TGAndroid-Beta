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
public abstract class kj3 extends FrameLayout implements tw7, nb4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final gj3 F;
    public float F0;
    public final gj3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final kc1 J;
    public float J0;
    public in5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final sl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final qe3 S;
    public final cc6 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final mn0 a;
    public final ImageView a0;
    public final int b;
    public final om b0;
    public final Drawable c;
    public final ArrayList c0;
    public final fj3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final om3 f0;
    public CharSequence g0;
    public final dj3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public ij3 l0;
    public boolean m0;
    public hd9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public jj3 q0;
    public final dj3 r;
    public a r0;
    public final yhb s;
    public sw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final t23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public kj3(Context context, om3 om3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new mn0(1, this, a73.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        cl3 cl3Var = (cl3) this;
        gj3 gj3Var = new gj3(cl3Var, false);
        this.F = gj3Var;
        gj3 gj3Var2 = new gj3(cl3Var, true);
        this.G = gj3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        kc1 kc1Var = new kc1(this);
        this.J = kc1Var;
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
        this.x0 = new t23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        sl4 sl4Var = new sl4(this);
        this.M0 = sl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = om3Var;
        this.t0 = bm.M(68.0f);
        this.s = pk7.u1(i).Q1();
        dj3 dj3Var = new dj3(cl3Var, context, (byte) 0);
        this.h = dj3Var;
        dj3Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        dj3Var.setClipToPadding(false);
        dj3Var.setClipChildren(false);
        kc1Var.h = new aj3(cl3Var, (byte) 0);
        vc vcVar = new vc(cl3Var, (byte) 27);
        kc1Var.l = true;
        kc1Var.j = vcVar;
        dj3Var.l(new zq2(cl3Var, (byte) 6));
        qe3 qe3Var = new qe3();
        this.S = qe3Var;
        qe3Var.C = false;
        qe3Var.n(150L);
        qe3Var.m = false;
        dj3Var.setItemAnimator(qe3Var);
        cc6 cc6Var = new cc6(0, false);
        this.T = cc6Var;
        dj3Var.setLayoutManager(cc6Var);
        dj3Var.setOnItemClickListener(new u(cl3Var, (byte) 20));
        dj3Var.setOnItemLongClickListener(new uv2(cl3Var, (byte) 22));
        dj3Var.setAdapter(gj3Var);
        addView(dj3Var, o6f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(bm.o());
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        if (!bm.S1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        joVar.setTextSize(bm.M(f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, o6f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(wi6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232814);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, o6f.c(22.0f, 90));
        om omVar = new om(bm.M(26.0f), null);
        this.b0 = omVar;
        omVar.a = true;
        omVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(omVar);
        addView(imageView2, o6f.c(40.0f, 40));
        c6 c6Var = new c6(cl3Var, context, sl4Var);
        this.V = c6Var;
        addView(c6Var, o6f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.c = getContext().getDrawable(2131232241);
        dj3 dj3Var2 = new dj3(cl3Var, getContext(), (byte) 1);
        this.r = dj3Var2;
        getContext();
        dj3Var2.setLayoutManager(new cc6(0, false));
        dj3Var2.i(new ej3((byte) 0));
        ?? qe3Var2 = new qe3();
        this.d = qe3Var2;
        qe3Var2.C = false;
        qe3Var2.m = false;
        dj3Var2.setItemAnimator(qe3Var2);
        dj3Var2.setAdapter(gj3Var2);
        dj3Var2.setClipChildren(false);
        addView(dj3Var2, o6f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(p0c.u8);
        }
        return f(p0c.J8);
    }

    private int getTextLogoColor() {
        return f(p0c.Pl);
    }

    public final void b() {
        int i;
        this.O = 1.0f - bm.V1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                bm.g3(new yi3(this, (byte) 0));
            }
            int i2 = this.P;
            dj3 dj3Var = this.r;
            dj3 dj3Var2 = this.h;
            if (i2 == 0) {
                bm.e0(dj3Var2, new hn0((byte) 7));
                dj3Var.setVisibility(4);
                dj3Var2.setVisibility(0);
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
                        if (((hj3) arrayList2.get(i4)).c != znc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((hj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    dj3Var.setVisibility(4);
                    dj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    dj3Var.setVisibility(0);
                    dj3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    cm7 cm7Var = pk7.u1(i3).Q1().K;
                    bm.r(cm7Var);
                    cm7Var.run();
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
        cc6 cc6Var = this.T;
        int M02 = cc6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        yhb yhbVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = cc6Var.M0() + 9) < arrayList.size() && yhbVar.D(0, ((hj3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!yhbVar.z) {
                    return;
                }
            } else if (!yhbVar.p) {
                return;
            }
            yhbVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = u7f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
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
        if (i == xw7.D5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            bm.g3(new yi3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final jj3 e(long j) {
        dj3 dj3Var;
        if (this.P == 2) {
            dj3Var = this.r;
        } else {
            dj3Var = this.h;
        }
        for (int i = 0; i < dj3Var.getChildCount(); i++) {
            View childAt = dj3Var.getChildAt(i);
            if (childAt instanceof jj3) {
                jj3 jj3Var = (jj3) childAt;
                if (jj3Var.F == j) {
                    return jj3Var;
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
        return p0c.v0(null, i, false);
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

    public in5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(znc.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, gib.a(this.r), false);
    }

    public final void i(jj3 jj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && jj3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = jj3Var.G;
            yhb yhbVar = this.s;
            if (z2 && !yhbVar.I()) {
                if (!pk7.u1(this.f).n5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (yhbVar.J(jj3Var.F) || yhbVar.L(jj3Var.F)) {
                TL_stories.PeerStories x = yhbVar.x(jj3Var.F);
                long j = jj3Var.F;
                sw0 sw0Var = this.s0;
                if (sw0Var != null) {
                    sw0Var.a();
                    this.s0 = null;
                }
                bh2 bh2Var = new bh2(this, jj3Var, j, (byte) 20);
                if (z) {
                    bh2Var.run();
                    return;
                }
                sw0 n = oib.n(x, bh2Var);
                jj3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    yhbVar.g0(jj3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        k0c k0cVar;
        jj3 jj3Var;
        uy n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om3 om3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = pk7.u1(i2).Q1().n()) != null && n.a(i2, 1)) {
            om3Var.showDialog(new qb6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            dj3 dj3Var = this.h;
            k0cVar = null;
            if (i3 < dj3Var.getChildCount()) {
                jj3Var = (jj3) dj3Var.getChildAt(i3);
                if (i == 0) {
                    if (jj3Var.G) {
                        break;
                    }
                    i3++;
                } else if (jj3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                jj3Var = null;
                break;
            }
        }
        if (jj3Var == null) {
            return;
        }
        if (i != 0) {
            if (om3Var != null) {
                k0cVar = om3Var.getResourceProvider();
            }
            k0c k0cVar2 = k0cVar;
            de deVar = new de(3, k0cVar2, getContext());
            deVar.r(500L);
            pk7.u1(i2).Q1().j(j, new qhc(this, deVar, j, jj3Var, (byte) 2), true, k0cVar2);
            return;
        }
        xnb.D(om3Var.getParentActivity(), i2).R(tnb.c(jj3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((hj3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            cc6 cc6Var = this.T;
            if (i < cc6Var.H0()) {
                cc6Var.g1(i, 0);
                return true;
            } else if (i > cc6Var.L0()) {
                cc6Var.h1(i, 0, true);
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
                        public final kj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kj3 kj3Var = this.b;
                            switch (b) {
                                case 0:
                                    kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.b();
                                    return;
                                case 1:
                                    kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(a73.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final kj3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kj3 kj3Var = this.b;
                            switch (b) {
                                case 0:
                                    kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.b();
                                    return;
                                case 1:
                                    kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.G0.setDuration(100L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.L0 = animatorSet2;
                    animatorSet2.addListener(new a8((byte) 27, this, z2));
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
                            public final kj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                kj3 kj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kj3Var.b();
                                        return;
                                    case 1:
                                        kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kj3Var.invalidate();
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
                            public final kj3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                kj3 kj3Var = this.b;
                                switch (b) {
                                    case 0:
                                        kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kj3Var.b();
                                        return;
                                    case 1:
                                        kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kj3Var.invalidate();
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
                bm.e0(this.h, new hn0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = znc.h(this.f).n;
        yhb yhbVar = this.s;
        if (!yhbVar.K(j)) {
            if (!yhbVar.I() || yhbVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        in5 in5Var = this.K;
        if (in5Var == null) {
            in5 in5Var2 = new in5(getContext(), 1);
            in5Var2.i(f(p0c.oj));
            in5Var2.q(true);
            in5Var2.L = Layout.Alignment.ALIGN_CENTER;
            in5Var2.o(0.0f, 29.0f);
            this.K = in5Var2;
            SpannableStringBuilder R2 = bm.R2(wi6.N0("StoriesPremiumHint2").replace('\n', ' '), p0c.pj, 0, new yi3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new vkc(bm.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            in5 in5Var3 = this.K;
            in5Var3.h = in5.a(R2, in5Var3.getTextPaint());
            this.K.u(R2);
            this.K.setPadding(bm.M(8.0f), bm.M(24.0f), bm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, o6f.e(-1, 150, 51));
            }
            in5Var = this.K;
        }
        if (in5Var != null) {
            if (in5Var.W) {
                cy0.APP_ERROR.a();
            }
            this.K.x();
        }
    }

    public final void o() {
        u75 u75Var = oib.b;
        if (u75Var != null) {
            u75Var.d(p0c.v0(null, p0c.Uk, false), p0c.v0(null, p0c.Vk, false), 0, 0);
        }
        u75 u75Var2 = oib.c;
        if (u75Var2 != null) {
            u75Var2.d(p0c.v0(null, p0c.Wk, false), p0c.v0(null, p0c.Xk, false), 0, 0);
        }
        u75[] u75VarArr = oib.a;
        u75 u75Var3 = u75VarArr[0];
        if (u75Var3 != null) {
            u75Var3.d(p0c.v0(null, p0c.Sk, false), p0c.v0(null, p0c.Tk, false), 0, 0);
        }
        u75 u75Var4 = u75VarArr[1];
        if (u75Var4 != null) {
            u75Var4.d(p0c.v0(null, p0c.Qk, false), p0c.v0(null, p0c.Rk, false), 0, 0);
        }
        if (oib.d != null) {
            int v0 = p0c.v0(null, p0c.gk, false);
            int v02 = p0c.v0(null, p0c.k7, false);
            oib.d.d(fp2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        bm.e0(this.h, new zi3(textColor, (byte) 0));
        bm.e0(this.r, new hn0((byte) 9));
        try {
            om omVar = this.b0;
            if (omVar != null) {
                omVar.k(Integer.valueOf(f(p0c.ii)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        xw7.f(this.f).b(this, xw7.D5);
        sl4 sl4Var = this.M0;
        sl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) sl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.f).n(this, xw7.D5);
        sl4 sl4Var = this.M0;
        sl4Var.a = false;
        ((AnimatorSet) sl4Var.d).cancel();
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
        if (!bm.S1() && getResources().getConfiguration().orientation == 2) {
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
            dj3 dj3Var = this.r;
            int x = (int) (dj3Var.getX() + M);
            int y = (int) (dj3Var.getY() + dj3Var.getHeight());
            kc1 kc1Var = this.J;
            kc1Var.getClass();
            RectF rectF = bm.P;
            rectF.set((int) dj3Var.getX(), (int) dj3Var.getY(), x, y);
            kc1Var.i = false;
            kc1Var.c = 0;
            kc1Var.a(rectF);
            if (kc1Var.b(motionEvent)) {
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
        yhb yhbVar = this.s;
        if (i != 1) {
            arrayList4.add(new hj3(znc.h(i2).e()));
            arrayList = yhbVar.g;
        } else {
            arrayList = yhbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = qi3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != znc.h(i2).e()) {
                arrayList4.add(new hj3(n));
            }
        }
        int size = arrayList4.size();
        if (!yhbVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(yhbVar.C(z3), size));
        this.g0 = null;
        boolean H = yhbVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (yhbVar.L(znc.h(i2).e())) {
                String M02 = wi6.M0(2131743277, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        rnc rncVar = new rnc();
                        spannableStringBuilder.setSpan(rncVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        rncVar.a = joVar;
                        rncVar.n = true;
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
                    M0 = wi6.M0(2131747963, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < bm.M(50.0f)) {
                G = null;
            } else {
                G = wi6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !wi6.a0) {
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
            if (((hj3) arrayList2.get(i4)).c != znc.h(i2).n || m()) {
                arrayList6.add((hj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        dj3 dj3Var = this.h;
        dj3 dj3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                dj3Var2.setItemAnimator(this.d);
                dj3Var.setItemAnimator(null);
            } else {
                dj3Var.setItemAnimator(this.S);
                dj3Var2.setItemAnimator(null);
            }
        } else {
            dj3Var.setItemAnimator(null);
            dj3Var2.setItemAnimator(null);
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
        in5 in5Var = this.K;
        if (in5Var != null) {
            in5Var.setTranslationY(f);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}
