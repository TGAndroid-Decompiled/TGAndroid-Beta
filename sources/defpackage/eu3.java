package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class eu3 extends FrameLayout {
    public static TextPaint N0;
    public static Paint O0;
    public final hp A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public float E0;
    public final go F0;
    public final go G0;
    public final Paint H;
    public final go H0;
    public final Paint I;
    public String[] I0;
    public final Paint J;
    public final go J0;
    private final Path K;
    public t65 K0;
    public eo0 L;
    public final go L0;
    public eo0 M;
    public eo0 N;
    public eo0 O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    public final int[] V;
    public boolean W;
    public final nt3 a;
    public boolean a0;
    public final krd b;
    public boolean b0;
    public final View c;
    public final go c0;
    public final View d;
    public final go d0;
    public final ud e;
    public final go e0;
    public final Drawable f;
    public final go f0;
    public final go g0;
    public final Drawable h;
    public final go h0;
    public final go i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public final Drawable n;
    public int n0;
    public float o0;
    public float p0;
    public boolean q0;
    public final Drawable r;
    public final RectF r0;
    public final hp s;
    public float s0;
    private final Path t0;
    public boolean u0;
    public final go v0;
    public final Paint w;
    public final Paint w0;
    public final Paint x;
    public long x0;
    public final Paint y;
    public final go y0;
    public final String z0;
    public static final d93 M0 = new d93(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF P0 = new RectF();
    public static final float Q0 = an.M(36.0f);
    public static final float R0 = an.M(8.0f);

    public eu3(Context context, krd krdVar, nt3 nt3Var) {
        super(context);
        this.w = new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new Paint(1);
        new Paint(1);
        this.I = new Paint(1);
        Paint paint2 = new Paint(1);
        this.J = paint2;
        Path path = new Path();
        this.K = path;
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new RectF();
        this.T = new RectF();
        this.U = new RectF();
        this.V = new int[2];
        this.c0 = new go(this, 0L, 280L, new d93(0.0f, 0.0f, 1.0f, 1.0f));
        d93 d93Var = d93.h;
        this.d0 = new go(this, 0L, 240L, d93Var);
        d93 d93Var2 = M0;
        this.e0 = new go(this, 0L, 460L, d93Var2);
        d93 d93Var3 = d93.g;
        this.f0 = new go(this, 0L, 260L, d93Var3);
        this.g0 = new go(this, 0L, 160L, d93Var);
        this.h0 = new go(this, 0L, 160L, d93Var);
        this.i0 = new go(this, 0L, 160L, d93Var);
        this.j0 = -1;
        this.r0 = new RectF();
        this.s0 = -1.0f;
        this.t0 = new Path();
        this.v0 = new go(this, 0L, 300L, d93Var);
        this.w0 = new Paint(1);
        this.y0 = new go(this, 0L, 260L, d93Var3);
        String M02 = qo6.M0(2131744785, null);
        this.z0 = M02;
        this.C0 = true;
        this.F0 = new go(this, 0L, 380L, d93Var2);
        this.G0 = new go(this, 0L, 260L, d93Var3);
        this.H0 = new go(this, 0L, 260L, d93Var3);
        this.J0 = new go(this, 0L, 160L, d93Var);
        this.L0 = new go(this, 0L, 300L, d93Var);
        this.a = nt3Var;
        this.b = krdVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(an.M(10.0f), an.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(an.M(10.0f), an.M(10.0f)));
        ud udVar = new ud(context);
        this.e = udVar;
        udVar.setCallback(this);
        this.f = context.getResources().getDrawable(2131230875).mutate();
        this.h = w50.e(context, 2131231007);
        this.n = w50.e(context, 2131232375);
        this.r = w50.e(context, 2131232209);
        hp hpVar = new hp(false, false, false);
        this.s = hpVar;
        hpVar.n(0.33f, 260L, d93Var3);
        hpVar.A = true;
        hpVar.w(an.M(15.0f));
        hpVar.x(an.o());
        hpVar.setCallback(this);
        hpVar.t(qo6.M0(2131744778, null), false, true);
        hp hpVar2 = new hp(false, false, false);
        this.A0 = hpVar2;
        hpVar2.n(0.33f, 260L, d93Var3);
        hpVar2.w(an.M(15.0f));
        hpVar2.x(an.o());
        hpVar2.setCallback(this);
        hpVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        xr1.r(paint2, style, 1.75f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-an.O(3.8f), an.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(an.O(3.8f), an.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(an.O(0.66f));
        f();
    }

    public static void b(Canvas canvas, String[] strArr, float f, float f2, int i, boolean z, float f3) {
        int i2;
        Paint paint;
        int i3;
        Paint paint2;
        if (strArr != null && strArr.length != 0) {
            float f4 = 0.0f;
            if (f3 > 0.0f) {
                if (N0 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    N0 = textPaint;
                    textPaint.setTypeface(Typeface.MONOSPACE);
                    O0 = new Paint(1);
                }
                N0.setTextSize(an.M(12.0f));
                N0.setColor(i);
                N0.setAlpha((int) (255.0f * f3));
                for (String str : strArr) {
                    f4 = Math.max(f4, N0.measureText(str));
                }
                float M = an.M(16.0f);
                float M2 = an.M(12.0f);
                float M3 = an.M(8.0f);
                float M4 = an.M(14.0f);
                float i4 = sw2.i(M2, 2.0f, f, f4);
                RectF rectF = P0;
                rectF.set(f, (f2 - (M3 * 2.0f)) - (strArr.length * M), i4, f2);
                O0.setStyle(Paint.Style.FILL);
                Paint paint3 = O0;
                if (z) {
                    i2 = -265934287;
                } else {
                    i2 = -167772161;
                }
                paint3.setColor(i2);
                O0.setAlpha((int) (paint.getAlpha() * f3));
                canvas.drawRoundRect(rectF, M4, M4, O0);
                O0.setStyle(Paint.Style.STROKE);
                O0.setStrokeWidth(an.O(0.66f));
                Paint paint4 = O0;
                if (z) {
                    i3 = 654311423;
                } else {
                    i3 = 335544320;
                }
                paint4.setColor(i3);
                O0.setAlpha((int) (paint2.getAlpha() * f3));
                canvas.drawRoundRect(rectF, M4, M4, O0);
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    canvas.drawText(strArr[i5], rectF.left + M2, (i5 * M) + rectF.top + M3 + an.M(12.0f), N0);
                }
            }
        }
    }

    public final void a() {
        t65 t65Var = this.K0;
        if (t65Var != null && !t65Var.R) {
            t65Var.c(null);
            invalidate();
        }
    }

    public final void c(Canvas canvas, eo0 eo0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (eo0Var != null) {
            if (eo0Var == this.L && Math.abs(this.s0 - height) > 0.5f) {
                this.s0 = height;
                eo0Var.s(height);
            }
            eo0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            eo0Var.setAlpha((int) (f * 255.0f));
            eo0Var.draw(canvas);
            return;
        }
        Paint paint = this.y;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawRoundRect(rectF, height, height, paint);
        Paint paint2 = this.w;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, height, height, paint2);
        paint2.setAlpha(alpha);
        Paint paint3 = this.x;
        int alpha2 = paint3.getAlpha();
        paint3.setAlpha((int) (alpha2 * f));
        canvas.drawRoundRect(rectF, height, height, paint3);
        paint3.setAlpha(alpha2);
    }

    public final int d(float f, float f2) {
        float M = an.M(4.0f);
        if (this.B0 && this.F0.c > 0.7f) {
            RectF rectF = this.S;
            if (!rectF.isEmpty() && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                RectF rectF2 = this.U;
                int i = (f > (rectF2.left - M) ? 1 : (f == (rectF2.left - M) ? 0 : -1));
                float f3 = R0;
                if (i >= 0) {
                    if (f < (f3 / 2.0f) + rectF2.right) {
                        return 3;
                    }
                }
                if (f >= rectF.left - (f3 / 2.0f) && f <= rectF.right + M) {
                    return 4;
                }
            }
        }
        if (this.W && this.c0.c >= 0.7f) {
            RectF rectF3 = this.R;
            if (!rectF3.isEmpty() && f >= rectF3.left - M && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                return 2;
            }
            RectF rectF4 = this.Q;
            if (!rectF4.isEmpty() && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M && f >= rectF4.left - M && f <= rectF4.right + M) {
                RectF rectF5 = this.T;
                if (!rectF5.isEmpty() && rectF5.contains(f, Math.max(rectF4.top, Math.min(rectF4.bottom - 1.0f, f2)))) {
                    return 1;
                }
                return 0;
            }
        }
        return -1;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int[] iArr;
        boolean z;
        hp hpVar;
        RectF rectF;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        Paint paint;
        boolean z4;
        boolean z5;
        float f4;
        float f5;
        int i;
        hp hpVar2;
        float f6;
        float f7;
        float f8;
        boolean z6;
        boolean z7;
        float f9;
        RectF rectF2;
        float f10;
        float V1;
        float min;
        float f11;
        float f12;
        float f13;
        RectF rectF3;
        RectF rectF4;
        float f14;
        float f15;
        boolean z8;
        float f16;
        int M;
        long j;
        Canvas canvas2 = canvas;
        boolean z9 = this.W;
        go goVar = this.c0;
        float e = goVar.e(z9);
        float e2 = this.d0.e(!this.W);
        if (!this.W) {
            e = Math.min(1.0f, e) * (1.0f - e2);
        }
        if (!this.W && e2 >= 1.0f) {
            goVar.f(true, 0.0f);
            f = 0.0f;
        } else {
            f = e;
        }
        float e3 = this.F0.e(this.B0);
        int M2 = an.M(18.0f) + an.M(12.0f);
        hp hpVar3 = this.A0;
        float M3 = an.M(6.0f) + M2 + hpVar3.d + an.M(8.0f) + an.M(8.0f) + an.M(13.0f);
        boolean z10 = this.C0;
        go goVar2 = this.G0;
        if (z10) {
            this.C0 = false;
            goVar2.f(true, M3);
        }
        this.E0 = goVar2.f(false, M3);
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF5 = this.P;
        if ((i2 <= 0 && e3 <= 0.0f) || !this.a.p(rectF5)) {
            z = false;
        } else {
            getLocationInWindow(this.V);
            rectF5.offset(-iArr[0], -iArr[1]);
            z = true;
        }
        float f17 = R0;
        float f18 = Q0;
        RectF rectF6 = this.Q;
        RectF rectF7 = this.R;
        Paint paint2 = this.J;
        if (i2 > 0 && z) {
            boolean z11 = this.W;
            float M4 = an.M(36.0f);
            f3 = 2.0f;
            float e4 = this.y0.e(this.b0);
            hp hpVar4 = this.s;
            float f19 = hpVar4.d;
            TextPaint textPaint = hpVar4.a;
            float M5 = an.M(16.0f);
            if (this.b0) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            float f20 = (M5 * f4) + f19;
            float e5 = this.v0.e(this.u0);
            float M6 = an.M(6.0f) + an.M(24.0f) + an.M(12.0f) + f20 + an.M(12.0f);
            if (this.u0) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            int M7 = an.M(1.0f);
            int M8 = an.M(14.0f);
            float M9 = ((1.0f - f5) * (an.M(10.0f) + M8 + an.M(8.0f) + M7)) + M6;
            if (this.u0) {
                i = an.M(4.0f);
            } else {
                i = 0;
            }
            float f21 = M9 + i;
            boolean z12 = this.q0;
            go goVar3 = this.f0;
            if (z12) {
                hpVar2 = hpVar3;
                this.q0 = false;
                goVar3.f(true, f21);
            } else {
                hpVar2 = hpVar3;
            }
            float f22 = goVar3.f(false, f21);
            float M10 = rectF5.left + an.M(2.0f);
            if (this.B0) {
                f6 = f22;
                f7 = f18 + f17 + this.E0 + f17;
            } else {
                f6 = f22;
                f7 = 0.0f;
            }
            float f23 = M10 + f7;
            float M11 = rectF5.top - an.M(8.0f);
            rectF6.set(f23, M11 - M4, f23 + f6, M11);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) <= 1.0f && Math.abs(view.getTop() - rectF6.top) <= 1.0f && Math.abs(view.getWidth() - rectF6.width()) <= 1.0f && view.getHeight() == ((int) M4)) {
                f8 = M4;
            } else {
                f8 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            }
            t65 t65Var = this.K0;
            if (t65Var != null && !t65Var.R) {
                z6 = true;
            } else {
                z6 = false;
            }
            float e6 = this.L0.e(z6);
            int i3 = this.j0;
            if (i3 != 0 && i3 != 1) {
                z7 = false;
            } else {
                z7 = true;
            }
            float e7 = this.g0.e(z7);
            RectF rectF8 = this.r0;
            if (z11 && f < 1.0f) {
                float max = Math.max(0.0f, f);
                float f24 = 1.0f - max;
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f24) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f8;
                float max2 = Math.max(sin, an.V1(f8 * 0.62f, rectF6.width(), 1.0f - ((float) Math.pow(f24, 3.0d))));
                float f25 = rectF6.left;
                float f26 = rectF6.bottom;
                f9 = e7;
                rectF2 = rectF8;
                rectF2.set(f25, f26 - sin, max2 + f25, f26);
                f10 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                V1 = 1.0f;
                f11 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            } else {
                f9 = e7;
                rectF2 = rectF8;
                f10 = 1.0f;
                rectF2.set(rectF6);
                if (z11) {
                    V1 = 1.0f;
                } else {
                    V1 = an.V1(0.85f, 1.0f, f);
                }
                min = Math.min(1.0f, f) * 1.0f;
                f11 = min;
            }
            canvas2.save();
            float f27 = (f10 - (f9 * 0.04f)) * V1;
            float f28 = f10;
            canvas2.scale(f27, f27, rectF6.left + an.M(18.0f), rectF6.bottom);
            if (z11 && f < f28 && rectF2.width() > 0.0f) {
                c(canvas2, this.L, rectF2, min);
                RectF rectF9 = rectF2;
                f12 = e4;
                hpVar = hpVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = e3;
                paint = paint2;
                f13 = f;
                rectF4 = rectF7;
                ma5.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.l0, min * this.p0, this.o0);
                this.t0.rewind();
                this.t0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.t0);
                canvas2 = canvas;
            } else {
                float f29 = min;
                f12 = e4;
                f13 = f;
                hpVar = hpVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = e3;
                paint = paint2;
                c(canvas2, this.L, rectF3, f29);
                canvas2 = canvas;
                ma5.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.l0, this.p0 * f29, this.o0);
            }
            if (f11 > 0.0f) {
                float M12 = rectF3.left + an.M(12.0f);
                float centerY = rectF3.centerY();
                int i4 = (int) (f11 * 255.0f);
                if (e5 < 1.0f) {
                    f14 = 0.01f;
                    ud udVar = this.e;
                    udVar.setAlpha((int) (i4 * (1.0f - e5)));
                    canvas2.save();
                    float V12 = an.V1(1.0f, 0.6f, e5);
                    canvas2.scale(V12, V12, an.M(12.0f) + M12, centerY);
                    f15 = 0.4f;
                    udVar.setBounds((int) M12, (int) (centerY - an.M(12.0f)), (int) (an.M(24.0f) + M12), (int) (an.M(12.0f) + centerY));
                    udVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f14 = 0.01f;
                    f15 = 0.4f;
                }
                if (e5 > 0.0f) {
                    int i5 = this.m0;
                    Paint paint3 = this.w0;
                    paint3.setColor(i5);
                    paint3.setAlpha((int) (i4 * e5));
                    float V13 = an.V1(0.6f, 1.0f, e5) * an.O(5.0f);
                    RectF rectF10 = an.P;
                    f16 = M12;
                    rectF10.set((an.M(12.0f) + M12) - V13, centerY - V13, f16 + an.M(12.0f) + V13, V13 + centerY);
                    canvas2.drawRoundRect(rectF10, an.O(2.2f), an.O(2.2f), paint3);
                } else {
                    f16 = M12;
                }
                float M13 = f16 + an.M(6.0f) + an.M(24.0f);
                hpVar4.C = i4;
                hpVar4.setBounds((int) M13, (int) (centerY - an.M(12.0f)), (int) (an.M(240.0f) + M13), (int) (an.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M14 = M13 - an.M(2.0f);
                float f30 = rectF3.top;
                boolean z13 = this.u0;
                float f31 = rectF3.right;
                if (z13) {
                    M = an.M(6.0f);
                } else {
                    f31 = (((f31 - an.M(10.0f)) - an.M(14.0f)) - an.M(8.0f)) - an.M(1.0f);
                    M = an.M(4.0f);
                }
                canvas2.clipRect(M14, f30, f31 - M, rectF3.bottom);
                hpVar4.draw(canvas2);
                if (f12 > f14) {
                    float c = hpVar4.c() + M13 + an.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i6 = this.m0;
                    Paint paint4 = this.I;
                    paint4.setColor(i6);
                    for (int i7 = z2; i7 < 3; i7++) {
                        float f32 = c;
                        paint4.setAlpha((int) (i4 * f12 * ((Math.max(0.0f, (float) Math.sin(((((float) (j - this.x0)) / 1200.0f) - (((float) i7) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((an.M(4.5f) * i7) + f32, an.M(4.5f) + centerY, an.O(1.4f), paint4);
                        c = f32;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M15 = (((rectF3.right - an.M(10.0f)) - an.M(14.0f)) - an.M(8.0f)) - an.M(1.0f);
                Paint paint5 = this.H;
                paint5.setAlpha((ord.q1(0.14f, this.m0) >>> 24) & 255);
                int alpha = paint5.getAlpha();
                float f33 = 1.0f - e5;
                paint5.setAlpha((int) (alpha * f11 * f33));
                canvas2.drawRect(M15, centerY - an.M(9.0f), an.O(1.0f) + M15, an.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z14 = this.u0;
                RectF rectF11 = this.T;
                if (z14) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M15 - an.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M16 = (rectF3.right - an.M(10.0f)) - an.M(7.0f);
                paint.setAlpha((int) (i4 * f33));
                canvas2.save();
                canvas2.translate(M16, ((centerY - an.O(1.9f)) - an.O(f15)) - (an.O(1.0f) * e6));
                canvas2.drawPath(this.K, paint);
                canvas2.restore();
            } else {
                f14 = 0.01f;
                f15 = 0.4f;
            }
            canvas2.restore();
            float e8 = this.e0.e(this.a0) * f13;
            if (e8 > f14) {
                if (this.j0 == 2) {
                    z8 = z3;
                } else {
                    z8 = z2;
                }
                float e9 = this.h0.e(z8);
                rectF4.set(rectF3.right + an.M(6.0f), rectF3.top, rectF3.right + an.M(6.0f) + f8, rectF3.bottom);
                float V14 = (1.0f - (e9 * 0.08f)) * an.V1(f15, 1.0f, e8);
                canvas2.save();
                canvas2.scale(V14, V14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, e8 * 1.5f) * 1.0f;
                c(canvas2, this.M, rectF4, min3);
                ma5.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.l0, this.p0 * min3, this.o0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M17 = centerX - an.M(12.0f);
                int M18 = centerY2 - an.M(12.0f);
                int M19 = an.M(12.0f) + centerX;
                int M20 = an.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M17, M18, M19, M20);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        } else {
            hpVar = hpVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = e3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        }
        int i8 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        RectF rectF12 = this.S;
        if (i8 > 0 && z) {
            float M21 = an.M(36.0f);
            RectF rectF13 = rectF;
            float M22 = rectF13.top - an.M(8.0f);
            float f34 = M22 - M21;
            RectF rectF14 = this.U;
            rectF14.set(rectF13.left + an.M(f3), f34, rectF13.left + an.M(f3) + f18, M22);
            float f35 = rectF14.right + f17;
            rectF12.set(f35, f34, this.E0 + f35, M22);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M21)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f36 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f36));
            float B = ayb.B(max3, f3, 3.0f, max3 * max3);
            float f37 = f36 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f37));
            if (this.j0 == 3) {
                z4 = z3;
            } else {
                z4 = z2;
            }
            float e10 = this.i0.e(z4);
            canvas2.save();
            float f38 = 1.0f - B;
            canvas2.translate(0.0f, an.M(6.0f) * f38);
            float f39 = (B * 0.1f) + 0.9f;
            float B2 = ayb.B(e10, 0.06f, 1.0f, f39);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.O, rectF14, max4);
            float f40 = M21 / 2.0f;
            ma5.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f40, this.l0, this.p0 * max4, this.o0);
            int M23 = an.M(18.5f);
            float f41 = M23 / 2.0f;
            float centerX2 = ((int) rectF14.centerX()) - f41;
            int round = Math.round(centerX2);
            float centerY3 = ((int) rectF14.centerY()) - f41;
            int round2 = Math.round(centerY3);
            int round3 = Math.round(centerX2) + M23;
            int round4 = Math.round(centerY3) + M23;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f42 = max4 * 255.0f;
            int i9 = (int) f42;
            drawable2.setAlpha(i9);
            drawable2.draw(canvas2);
            canvas2.restore();
            if (this.j0 == 4) {
                z5 = z3;
            } else {
                z5 = z2;
            }
            float e11 = this.J0.e(z5);
            canvas2.save();
            canvas2.translate(0.0f, an.M(6.0f) * f38);
            float f43 = (1.0f - (e11 * 0.04f)) * f39;
            canvas2.scale(f43, f43, rectF12.left + an.M(18.0f), rectF12.bottom);
            c(canvas2, this.N, rectF12, max4);
            ma5.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f40, this.l0, this.p0 * max4, this.o0);
            float centerY4 = rectF12.centerY();
            int M24 = (int) (rectF12.left + an.M(12.0f));
            int M25 = (int) (centerY4 - an.M(9.0f));
            Drawable drawable3 = this.r;
            drawable3.setBounds(M24, M25, an.M(18.0f) + M24, an.M(18.0f) + M25);
            drawable3.setAlpha(i9);
            drawable3.draw(canvas2);
            float M26 = (rectF12.right - an.M(13.0f)) - an.M(4.0f);
            float M27 = rectF12.left + an.M(12.0f) + an.M(18.0f) + an.M(6.0f);
            hp hpVar5 = hpVar;
            hpVar5.C = (int) (an.V1(0.5f, 1.0f, this.H0.e(this.D0)) * f42);
            float O = centerY4 - an.O(1.0f);
            hpVar5.setBounds((int) M27, (int) (O - an.M(12.0f)), (int) (M27 + an.M(240.0f)), (int) (O + an.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M26 - an.M(8.0f), rectF12.bottom);
            hpVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M26, centerY4 - an.O(1.9f));
            canvas2.drawPath(this.K, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.I0, rectF13.left + an.M(2.0f), ((rectF13.top - an.M(8.0f)) - an.M(36.0f)) - an.M(8.0f), this.m0, this.l0, Math.max(0.0f, Math.min(1.0f, f37)));
        } else {
            rectF12.setEmpty();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu3.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(String str, boolean z) {
        String str2;
        if (z && !this.b0) {
            this.x0 = SystemClock.uptimeMillis();
        }
        this.b0 = z;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str.toString();
        }
        if (str2.endsWith("…")) {
            str2 = sw2.n(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = sw2.n(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = ord.X5;
        krd krdVar = this.b;
        if (an.B(ord.u0(i4, krdVar)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.l0 = z;
        int u0 = ord.u0(ord.A6, krdVar);
        this.m0 = u0;
        this.n0 = u0;
        this.s.u(u0);
        this.A0.u(this.m0);
        int i5 = this.n0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(new PorterDuffColorFilter(i5, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.J.setColor(this.n0);
        this.h.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        this.r.setColorFilter(new PorterDuffColorFilter(this.n0, mode));
        if (this.l0) {
            i = -651810255;
        } else {
            i = -335544321;
        }
        this.w.setColor(i);
        if (this.l0) {
            i2 = 654311423;
        } else {
            i2 = 335544320;
        }
        this.x.setColor(i2);
        this.H.setColor(ord.q1(0.14f, this.m0));
        Paint paint = this.y;
        paint.setColor(16777216);
        float M = an.M(8.0f);
        float M2 = an.M(2.0f);
        if (this.l0) {
            i3 = 1426063360;
        } else {
            i3 = 570425344;
        }
        paint.setShadowLayer(M, 0.0f, M2, i3);
        eo0 eo0Var = this.L;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.M;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.N;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        eo0 eo0Var4 = this.O;
        if (eo0Var4 != null) {
            eo0Var4.updateColors();
        }
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt != this.c && childAt != this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.K0) {
            this.K0 = null;
            invalidate();
        }
    }

    public void setDetected(String[] strArr) {
        this.I0 = strArr;
        invalidate();
    }

    public void setGearGlass(eo0 eo0Var) {
        this.O = eo0Var;
        if (eo0Var != null) {
            eo0Var.s(an.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (z) {
            this.d0.f(true, 0.0f);
            this.c0.f(true, 0.0f);
            this.q0 = true;
            ud udVar = this.e;
            Objects.requireNonNull(udVar);
            an.i3(new td(udVar, (byte) 1), 160L);
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        boolean z;
        boolean z2 = false;
        if (charSequence != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.B0 && this.F0.c > 0.0f) {
            z2 = true;
        }
        if (!z2) {
            this.H0.a(z);
            this.C0 = true;
        }
        this.D0 = z;
        if (!z) {
            charSequence = this.z0;
        }
        this.A0.t(charSequence, z2, true);
        invalidate();
    }

    public void setRevert(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        invalidate();
    }

    public void setSettings(boolean z) {
        if (this.B0 == z) {
            return;
        }
        this.B0 = z;
        if (z && this.F0.c <= 0.0f) {
            this.C0 = true;
        }
        invalidate();
    }

    public void setStopMode(boolean z) {
        float f;
        if (this.u0 == z) {
            return;
        }
        this.u0 = z;
        if (!this.W) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.v0.f(true, f);
        }
        if (!z) {
            ud udVar = this.e;
            Objects.requireNonNull(udVar);
            an.i3(new td(udVar, (byte) 1), 120L);
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && drawable != this.s && drawable != this.A0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
