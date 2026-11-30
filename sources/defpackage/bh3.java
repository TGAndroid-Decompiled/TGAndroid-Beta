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
public abstract class bh3 extends FrameLayout implements hq7, d94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final xg3 F;
    public float F0;
    public final xg3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bb1 J;
    public float J0;
    public ni5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final zi4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final lc3 S;
    public final e76 T;
    public final in U;
    public final c6 V;
    public final ImageView W;
    public final fm0 a;
    public final ImageView a0;
    public final int b;
    public final ul b0;
    public final Drawable c;
    public final ArrayList c0;
    public final wg3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final gk3 f0;
    public CharSequence g0;
    public final vg3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public zg3 l0;
    public boolean m0;
    public u59 n;
    public boolean n0;
    public float o0;
    public int p0;
    public ah3 q0;
    public final vg3 r;
    public a r0;
    public final z9b s;
    public pv0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final p03 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public bh3(Context context, gk3 gk3Var, int i, int i2) {
        super(context);
        float f;
        this.a = new fm0(1, this, v43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        ui3 ui3Var = (ui3) this;
        xg3 xg3Var = new xg3(ui3Var, false);
        this.F = xg3Var;
        xg3 xg3Var2 = new xg3(ui3Var, true);
        this.G = xg3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bb1 bb1Var = new bb1(this);
        this.J = bb1Var;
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
        this.x0 = new p03((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        zi4 zi4Var = new zi4(this);
        this.M0 = zi4Var;
        this.b = i2;
        this.f = i;
        this.f0 = gk3Var;
        this.t0 = hl.M(68.0f);
        this.s = ef7.s1(i).O1();
        vg3 vg3Var = new vg3(ui3Var, context, (byte) 0);
        this.h = vg3Var;
        vg3Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        vg3Var.setClipToPadding(false);
        vg3Var.setClipChildren(false);
        bb1Var.h = new sg3(ui3Var, (byte) 0);
        kc kcVar = new kc(ui3Var, (byte) 27);
        bb1Var.l = true;
        bb1Var.j = kcVar;
        vg3Var.j(new dp2(ui3Var, (byte) 5));
        lc3 lc3Var = new lc3();
        this.S = lc3Var;
        lc3Var.C = false;
        lc3Var.n(150L);
        lc3Var.m = false;
        vg3Var.setItemAnimator(lc3Var);
        e76 e76Var = new e76(0, false);
        this.T = e76Var;
        vg3Var.setLayoutManager(e76Var);
        vg3Var.setOnItemClickListener(new u(ui3Var, (byte) 20));
        vg3Var.setOnItemLongClickListener(new hu2(ui3Var, (byte) 21));
        vg3Var.setAdapter(xg3Var);
        addView(vg3Var, rwe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        in inVar = new in(getContext(), true, true, false);
        this.U = inVar;
        inVar.setGravity(3);
        inVar.setTextColor(getTextLogoColor());
        inVar.setTypeface(hl.o());
        inVar.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        if (!hl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        inVar.setTextSize(hl.M(f));
        inVar.setImportantForAccessibility(1);
        inVar.setFocusableInTouchMode(true);
        addView(inVar, rwe.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(xd6.M0(2131689472, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232802);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, rwe.c(22.0f, 90));
        ul ulVar = new ul(hl.M(26.0f), null);
        this.b0 = ulVar;
        ulVar.a = true;
        ulVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(ulVar);
        addView(imageView2, rwe.c(40.0f, 40));
        c6 c6Var = new c6(ui3Var, context, zi4Var);
        this.V = c6Var;
        addView(c6Var, rwe.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(1.0f));
        this.c = getContext().getDrawable(2131232235);
        vg3 vg3Var2 = new vg3(ui3Var, getContext(), (byte) 1);
        this.r = vg3Var2;
        getContext();
        vg3Var2.setLayoutManager(new e76(0, false));
        vg3Var2.i(new dr1((byte) 1));
        ?? lc3Var2 = new lc3();
        this.d = lc3Var2;
        lc3Var2.C = false;
        lc3Var2.m = false;
        vg3Var2.setItemAnimator(lc3Var2);
        vg3Var2.setAdapter(xg3Var2);
        vg3Var2.setClipChildren(false);
        addView(vg3Var2, rwe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    public int getTextColor() {
        if (this.b == 0) {
            return f(xrb.A8);
        }
        return f(xrb.P8);
    }

    private int getTextLogoColor() {
        return f(xrb.Xl);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        int i;
        this.O = 1.0f - hl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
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
                hl.d3(new qg3(this, (byte) 0));
            }
            int i2 = this.P;
            vg3 vg3Var = this.r;
            vg3 vg3Var2 = this.h;
            if (i2 == 0) {
                hl.e0(vg3Var2, new bm0((byte) 7));
                vg3Var.setVisibility(4);
                vg3Var2.setVisibility(0);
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
                        if (((yg3) arrayList2.get(i4)).c != wec.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((yg3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    vg3Var.setVisibility(4);
                    vg3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    vg3Var.setVisibility(0);
                    vg3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    yg7 yg7Var = ef7.s1(i3).O1().K;
                    hl.r(yg7Var);
                    yg7Var.run();
                    pv0 pv0Var = this.s0;
                    if (pv0Var != null) {
                        pv0Var.a();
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
        e76 e76Var = this.T;
        int M02 = e76Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        z9b z9bVar = this.s;
        boolean z = false;
        if (M02 > size || ((M0 = e76Var.M0() + 9) < arrayList.size() && z9bVar.D(0, ((yg3) arrayList.get(M0)).c) == 0)) {
            if (this.b == 1) {
                z = true;
            }
            if (z) {
                if (!z9bVar.z) {
                    return;
                }
            } else if (!z9bVar.p) {
                return;
            }
            z9bVar.S(z);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        float a = xxe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        int i4 = 8;
        in inVar = this.U;
        if (inVar != null) {
            inVar.setAlpha(f3);
            if (f3 > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            inVar.setVisibility(i3);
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
        if (i == lq7.y5 && this.m0) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p(z, false);
            hl.d3(new qg3(this, (byte) 2));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh3.dispatchDraw(android.graphics.Canvas):void");
    }

    public final ah3 e(long j) {
        vg3 vg3Var;
        if (this.P == 2) {
            vg3Var = this.r;
        } else {
            vg3Var = this.h;
        }
        for (int i = 0; i < vg3Var.getChildCount(); i++) {
            View childAt = vg3Var.getChildAt(i);
            if (childAt instanceof ah3) {
                ah3 ah3Var = (ah3) childAt;
                if (ah3Var.F == j) {
                    return ah3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        gk3 gk3Var = this.f0;
        if (gk3Var != null && gk3Var.getResourceProvider() != null) {
            return gk3Var.getThemedColor(i);
        }
        return xrb.w0(null, i, false);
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

    public ni5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (!this.s.I()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(wec.h(this.f).n));
        this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, hab.a(this.r), false);
    }

    public final void i(ah3 ah3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((!z || (valueAnimator = this.I0) == null || !valueAnimator.isRunning()) && ah3Var != null) {
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            boolean z2 = ah3Var.G;
            z9b z9bVar = this.s;
            if (z2 && !z9bVar.I()) {
                if (!ef7.s1(this.f).k5()) {
                    n();
                } else {
                    j(0L);
                }
            } else if (z9bVar.J(ah3Var.F) || z9bVar.L(ah3Var.F)) {
                TL_stories.PeerStories x = z9bVar.x(ah3Var.F);
                long j = ah3Var.F;
                pv0 pv0Var = this.s0;
                if (pv0Var != null) {
                    pv0Var.a();
                    this.s0 = null;
                }
                ef2 ef2Var = new ef2(this, ah3Var, j, (byte) 20);
                if (z) {
                    ef2Var.run();
                    return;
                }
                pv0 n = pab.n(x, ef2Var);
                ah3Var.e = n;
                this.s0 = n;
                if (n != null) {
                    z9bVar.g0(ah3Var.F, true);
                }
            }
        }
    }

    public final void j(long j) {
        trb trbVar;
        ah3 ah3Var;
        wx n;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        gk3 gk3Var = this.f0;
        int i2 = this.f;
        if (i == 0 && (n = ef7.s1(i2).O1().n()) != null && n.a(i2, 1)) {
            gk3Var.showDialog(new s66(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i3 = 0;
        while (true) {
            vg3 vg3Var = this.h;
            trbVar = null;
            if (i3 < vg3Var.getChildCount()) {
                ah3Var = (ah3) vg3Var.getChildAt(i3);
                if (i == 0) {
                    if (ah3Var.G) {
                        break;
                    }
                    i3++;
                } else if (ah3Var.F == j) {
                    break;
                } else {
                    i3++;
                }
            } else {
                ah3Var = null;
                break;
            }
        }
        if (ah3Var == null) {
            return;
        }
        if (i != 0) {
            if (gk3Var != null) {
                trbVar = gk3Var.getResourceProvider();
            }
            trb trbVar2 = trbVar;
            id idVar = new id(3, trbVar2, getContext());
            idVar.q(500L);
            ef7.s1(i2).O1().j(j, new p8c(this, idVar, j, ah3Var, (byte) 2), true, trbVar2);
            return;
        }
        qfb.D(gk3Var.getParentActivity(), i2).R(lfb.c(ah3Var));
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i < arrayList.size()) {
                if (((yg3) arrayList.get(i)).c == j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            e76 e76Var = this.T;
            if (i < e76Var.H0()) {
                e76Var.g1(i, 0);
                return true;
            } else if (i > e76Var.L0()) {
                e76Var.h1(i, 0, true);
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
                        public final bh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            bh3 bh3Var = this.b;
                            switch (b) {
                                case 0:
                                    bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.b();
                                    return;
                                case 1:
                                    bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.invalidate();
                                    return;
                            }
                        }
                    });
                    this.D0.setInterpolator(v43.h);
                    float f6 = this.d0;
                    if (z2) {
                        f3 = f6;
                    } else {
                        f3 = 0.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f3);
                    this.G0 = ofFloat2;
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final bh3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            bh3 bh3Var = this.b;
                            switch (b) {
                                case 0:
                                    bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.b();
                                    return;
                                case 1:
                                    bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                case 2:
                                    bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    return;
                                default:
                                    bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.invalidate();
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
                            public final bh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                bh3 bh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bh3Var.b();
                                        return;
                                    case 1:
                                        bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bh3Var.invalidate();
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
                            public final bh3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                bh3 bh3Var = this.b;
                                switch (b) {
                                    case 0:
                                        bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bh3Var.b();
                                        return;
                                    case 1:
                                        bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    case 2:
                                        bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        return;
                                    default:
                                        bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bh3Var.invalidate();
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
                hl.e0(this.h, new bm0((byte) 8));
            }
        }
    }

    public final boolean m() {
        long j = wec.h(this.f).n;
        z9b z9bVar = this.s;
        if (!z9bVar.K(j)) {
            if (!z9bVar.I() || z9bVar.g.size() > 3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n() {
        ni5 ni5Var = this.K;
        if (ni5Var == null) {
            ni5 ni5Var2 = new ni5(getContext(), 1);
            ni5Var2.i(f(xrb.wj));
            ni5Var2.q(true);
            ni5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ni5Var2.o(0.0f, 29.0f);
            this.K = ni5Var2;
            SpannableStringBuilder O2 = hl.O2(xd6.N0("StoriesPremiumHint2").replace('\n', ' '), xrb.xj, 0, new qg3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new xbc(hl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ni5 ni5Var3 = this.K;
            ni5Var3.h = ni5.a(O2, ni5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(hl.M(8.0f), hl.M(24.0f), hl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, rwe.e(-1, 150, 51));
            }
            ni5Var = this.K;
        }
        if (ni5Var != null) {
            if (ni5Var.W) {
                yw0.APP_ERROR.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        g35 g35Var = pab.b;
        if (g35Var != null) {
            g35Var.d(xrb.w0(null, xrb.cl, false), xrb.w0(null, xrb.dl, false), 0, 0);
        }
        g35 g35Var2 = pab.c;
        if (g35Var2 != null) {
            g35Var2.d(xrb.w0(null, xrb.el, false), xrb.w0(null, xrb.fl, false), 0, 0);
        }
        g35[] g35VarArr = pab.a;
        g35 g35Var3 = g35VarArr[0];
        if (g35Var3 != null) {
            g35Var3.d(xrb.w0(null, xrb.al, false), xrb.w0(null, xrb.bl, false), 0, 0);
        }
        g35 g35Var4 = g35VarArr[1];
        if (g35Var4 != null) {
            g35Var4.d(xrb.w0(null, xrb.Yk, false), xrb.w0(null, xrb.Zk, false), 0, 0);
        }
        if (pab.d != null) {
            int w0 = xrb.w0(null, xrb.ok, false);
            int w02 = xrb.w0(null, xrb.q7, false);
            pab.d.d(fn2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        hl.e0(this.h, new rg3(textColor, (byte) 0));
        hl.e0(this.r, new bm0((byte) 9));
        try {
            ul ulVar = this.b0;
            if (ulVar != null) {
                ulVar.k(Integer.valueOf(f(xrb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        lq7.f(this.f).b(this, lq7.y5);
        zi4 zi4Var = this.M0;
        zi4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) zi4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.f).n(this, lq7.y5);
        zi4 zi4Var = this.M0;
        zi4Var.a = false;
        ((AnimatorSet) zi4Var.d).cancel();
        pv0 pv0Var = this.s0;
        if (pv0Var != null) {
            pv0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (!hl.P1() && getResources().getConfiguration().orientation == 2) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        this.U.setTextSize(hl.M(f));
        this.N = hl.M(70.0f);
        hl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(89.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int size = this.E.size();
            int M = hl.M((size * 26.33f) - (Math.max(0, size - 1) * 16.0f));
            vg3 vg3Var = this.r;
            int x = (int) (vg3Var.getX() + M);
            int y = (int) (vg3Var.getY() + vg3Var.getHeight());
            bb1 bb1Var = this.J;
            bb1Var.getClass();
            RectF rectF = hl.P;
            rectF.set((int) vg3Var.getX(), (int) vg3Var.getY(), x, y);
            bb1Var.i = false;
            bb1Var.c = 0;
            bb1Var.a(rectF);
            if (bb1Var.b(motionEvent)) {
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
        z9b z9bVar = this.s;
        if (i != 1) {
            arrayList4.add(new yg3(wec.h(i2).e()));
            arrayList = z9bVar.g;
        } else {
            arrayList = z9bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = ig3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != wec.h(i2).e()) {
                arrayList4.add(new yg3(n));
            }
        }
        int size = arrayList4.size();
        if (!z9bVar.I()) {
            size--;
        }
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int max = Math.max(1, Math.max(z9bVar.C(z3), size));
        this.g0 = null;
        boolean H = z9bVar.H();
        in inVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (z9bVar.L(wec.h(i2).e())) {
                String M02 = xd6.M0(2131743447, null);
                if (M02.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M02);
                        oec oecVar = new oec();
                        spannableStringBuilder.setSpan(oecVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        oecVar.a = inVar;
                        oecVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M02;
                }
            } else {
                if (this.t0 < hl.M(50.0f)) {
                    M0 = null;
                } else {
                    M0 = xd6.M0(2131748047, null);
                }
                this.g0 = M0;
            }
        } else {
            arrayList2 = arrayList4;
            if (this.t0 < hl.M(50.0f)) {
                G = null;
            } else {
                G = xd6.G(max, "Stories", new Object[0]);
            }
            this.g0 = G;
        }
        if (!this.h0) {
            CharSequence charSequence = this.g0;
            if (z && !xd6.a0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 = true;
            inVar.c(charSequence, z6, true);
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
            if (((yg3) arrayList2.get(i4)).c != wec.h(i2).n || m()) {
                arrayList6.add((yg3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        vg3 vg3Var = this.h;
        vg3 vg3Var2 = this.r;
        if (z) {
            if (this.P == 2) {
                vg3Var2.setItemAnimator(this.d);
                vg3Var.setItemAnimator(null);
            } else {
                vg3Var.setItemAnimator(this.S);
                vg3Var2.setItemAnimator(null);
            }
        } else {
            vg3Var.setItemAnimator(null);
            vg3Var2.setItemAnimator(null);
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
        this.o0 = f / hl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ni5 ni5Var = this.K;
        if (ni5Var != null) {
            ni5Var.setTranslationY(f);
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
