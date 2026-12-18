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
public final class dt3 extends FrameLayout {
    public static TextPaint N0;
    public static Paint O0;
    public final jo A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public float E0;
    public final hn F0;
    public final hn G0;
    public final Paint H;
    public final hn H0;
    public final Paint I;
    public String[] I0;
    public final Paint J;
    public final hn J0;
    private final Path K;
    public s55 K0;
    public hn0 L;
    public final hn L0;
    public hn0 M;
    public hn0 N;
    public hn0 O;
    public final RectF P;
    public final RectF Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    public final int[] V;
    public boolean W;
    public final ns3 a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final View c;
    public final hn c0;
    public final View d;
    public final hn d0;
    public final sc e;
    public final hn e0;
    public final Drawable f;
    public final hn f0;
    public final hn g0;
    public final Drawable h;
    public final hn h0;
    public final hn i0;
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
    public final jo s;
    public float s0;
    private final Path t0;
    public boolean u0;
    public final hn v0;
    public final Paint w;
    public final Paint w0;
    public final Paint x;
    public long x0;
    public final Paint y;
    public final hn y0;
    public final String z0;
    public static final i83 M0 = new i83(0.34d, 1.32d, 0.5d, 1.0d);
    public static final RectF P0 = new RectF();
    public static final float Q0 = cm.M(36.0f);
    public static final float R0 = cm.M(8.0f);

    public dt3(Context context, f6c f6cVar, ns3 ns3Var) {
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
        this.c0 = new hn(this, 0L, 280L, new i83(0.0f, 0.0f, 1.0f, 1.0f));
        i83 i83Var = i83.h;
        this.d0 = new hn(this, 0L, 240L, i83Var);
        i83 i83Var2 = M0;
        this.e0 = new hn(this, 0L, 460L, i83Var2);
        i83 i83Var3 = i83.g;
        this.f0 = new hn(this, 0L, 260L, i83Var3);
        this.g0 = new hn(this, 0L, 160L, i83Var);
        this.h0 = new hn(this, 0L, 160L, i83Var);
        this.i0 = new hn(this, 0L, 160L, i83Var);
        this.j0 = -1;
        this.r0 = new RectF();
        this.s0 = -1.0f;
        this.t0 = new Path();
        this.v0 = new hn(this, 0L, 300L, i83Var);
        this.w0 = new Paint(1);
        this.y0 = new hn(this, 0L, 260L, i83Var3);
        String M02 = on6.M0(2131744856, null);
        this.z0 = M02;
        this.C0 = true;
        this.F0 = new hn(this, 0L, 380L, i83Var2);
        this.G0 = new hn(this, 0L, 260L, i83Var3);
        this.H0 = new hn(this, 0L, 260L, i83Var3);
        this.J0 = new hn(this, 0L, 160L, i83Var);
        this.L0 = new hn(this, 0L, 300L, i83Var);
        this.a = ns3Var;
        this.b = f6cVar;
        setWillNotDraw(false);
        setClipChildren(false);
        View view = new View(context);
        this.c = view;
        addView(view, new FrameLayout.LayoutParams(cm.M(10.0f), cm.M(10.0f)));
        View view2 = new View(context);
        this.d = view2;
        addView(view2, new FrameLayout.LayoutParams(cm.M(10.0f), cm.M(10.0f)));
        sc scVar = new sc(context);
        this.e = scVar;
        scVar.setCallback(this);
        this.f = context.getResources().getDrawable(2131230874).mutate();
        this.h = y40.e(context, 2131231006);
        this.n = y40.e(context, 2131232374);
        this.r = y40.e(context, 2131232208);
        jo joVar = new jo(false, false, false);
        this.s = joVar;
        joVar.n(0.33f, 260L, i83Var3);
        joVar.A = true;
        joVar.w(cm.M(15.0f));
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.t(on6.M0(2131744849, null), false, true);
        jo joVar2 = new jo(false, false, false);
        this.A0 = joVar2;
        joVar2.n(0.33f, 260L, i83Var3);
        joVar2.w(cm.M(15.0f));
        joVar2.x(cm.o());
        joVar2.setCallback(this);
        joVar2.t(M02, false, true);
        Paint.Style style = Paint.Style.STROKE;
        fr1.r(paint2, style, 1.75f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(-cm.O(3.8f), cm.O(3.8f));
        path.lineTo(0.0f, 0.0f);
        path.lineTo(cm.O(3.8f), cm.O(3.8f));
        paint.setStyle(style);
        paint.setStrokeWidth(cm.O(0.66f));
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
                N0.setTextSize(cm.M(12.0f));
                N0.setColor(i);
                N0.setAlpha((int) (255.0f * f3));
                for (String str : strArr) {
                    f4 = Math.max(f4, N0.measureText(str));
                }
                float M = cm.M(16.0f);
                float M2 = cm.M(12.0f);
                float M3 = cm.M(8.0f);
                float M4 = cm.M(14.0f);
                float i4 = xv2.i(M2, 2.0f, f, f4);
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
                O0.setStrokeWidth(cm.O(0.66f));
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
                    canvas.drawText(strArr[i5], rectF.left + M2, (i5 * M) + rectF.top + M3 + cm.M(12.0f), N0);
                }
            }
        }
    }

    public final void a() {
        s55 s55Var = this.K0;
        if (s55Var != null && !s55Var.R) {
            s55Var.c(null);
            invalidate();
        }
    }

    public final void c(Canvas canvas, hn0 hn0Var, RectF rectF, float f) {
        if (f <= 0.0f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        if (hn0Var != null) {
            if (hn0Var == this.L && Math.abs(this.s0 - height) > 0.5f) {
                this.s0 = height;
                hn0Var.s(height);
            }
            hn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hn0Var.setAlpha((int) (f * 255.0f));
            hn0Var.draw(canvas);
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
        float M = cm.M(4.0f);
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
        jo joVar;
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
        jo joVar2;
        float f6;
        float f7;
        float f8;
        boolean z6;
        boolean z7;
        float f9;
        RectF rectF2;
        float f10;
        float U1;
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
        hn hnVar = this.c0;
        float d = hnVar.d(z9);
        float d2 = this.d0.d(!this.W);
        if (!this.W) {
            d = Math.min(1.0f, d) * (1.0f - d2);
        }
        if (!this.W && d2 >= 1.0f) {
            hnVar.e(true, 0.0f);
            f = 0.0f;
        } else {
            f = d;
        }
        float d3 = this.F0.d(this.B0);
        int M2 = cm.M(18.0f) + cm.M(12.0f);
        jo joVar3 = this.A0;
        float M3 = cm.M(6.0f) + M2 + joVar3.d + cm.M(8.0f) + cm.M(8.0f) + cm.M(13.0f);
        boolean z10 = this.C0;
        hn hnVar2 = this.G0;
        if (z10) {
            this.C0 = false;
            hnVar2.e(true, M3);
        }
        this.E0 = hnVar2.e(false, M3);
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF5 = this.P;
        if ((i2 <= 0 && d3 <= 0.0f) || !this.a.p(rectF5)) {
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
            float M4 = cm.M(36.0f);
            f3 = 2.0f;
            float d4 = this.y0.d(this.b0);
            jo joVar4 = this.s;
            float f19 = joVar4.d;
            TextPaint textPaint = joVar4.a;
            float M5 = cm.M(16.0f);
            if (this.b0) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            float f20 = (M5 * f4) + f19;
            float d5 = this.v0.d(this.u0);
            float M6 = cm.M(6.0f) + cm.M(24.0f) + cm.M(12.0f) + f20 + cm.M(12.0f);
            if (this.u0) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            int M7 = cm.M(1.0f);
            int M8 = cm.M(14.0f);
            float M9 = ((1.0f - f5) * (cm.M(10.0f) + M8 + cm.M(8.0f) + M7)) + M6;
            if (this.u0) {
                i = cm.M(4.0f);
            } else {
                i = 0;
            }
            float f21 = M9 + i;
            boolean z12 = this.q0;
            hn hnVar3 = this.f0;
            if (z12) {
                joVar2 = joVar3;
                this.q0 = false;
                hnVar3.e(true, f21);
            } else {
                joVar2 = joVar3;
            }
            float e = hnVar3.e(false, f21);
            float M10 = rectF5.left + cm.M(2.0f);
            if (this.B0) {
                f6 = e;
                f7 = f18 + f17 + this.E0 + f17;
            } else {
                f6 = e;
                f7 = 0.0f;
            }
            float f22 = M10 + f7;
            float M11 = rectF5.top - cm.M(8.0f);
            rectF6.set(f22, M11 - M4, f22 + f6, M11);
            View view = this.c;
            if (Math.abs(view.getLeft() - rectF6.left) <= 1.0f && Math.abs(view.getTop() - rectF6.top) <= 1.0f && Math.abs(view.getWidth() - rectF6.width()) <= 1.0f && view.getHeight() == ((int) M4)) {
                f8 = M4;
            } else {
                f8 = M4;
                view.layout((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
            }
            s55 s55Var = this.K0;
            if (s55Var != null && !s55Var.R) {
                z6 = true;
            } else {
                z6 = false;
            }
            float d6 = this.L0.d(z6);
            int i3 = this.j0;
            if (i3 != 0 && i3 != 1) {
                z7 = false;
            } else {
                z7 = true;
            }
            float d7 = this.g0.d(z7);
            RectF rectF8 = this.r0;
            if (z11 && f < 1.0f) {
                float max = Math.max(0.0f, f);
                float f23 = 1.0f - max;
                float min2 = 1.0f - Math.min(1.0f, max / 0.55f);
                float sin = ((((float) Math.sin(Math.min(1.0f, max / 0.8f) * 3.141592653589793d)) * 0.07f * f23) + ((1.0f - (min2 * min2)) * 0.38f) + 0.62f) * f8;
                float max2 = Math.max(sin, cm.U1(f8 * 0.62f, rectF6.width(), 1.0f - ((float) Math.pow(f23, 3.0d))));
                float f24 = rectF6.left;
                float f25 = rectF6.bottom;
                f9 = d7;
                rectF2 = rectF8;
                rectF2.set(f24, f25 - sin, max2 + f24, f25);
                f10 = 1.0f;
                min = Math.min(1.0f, max * 3.0f) * 1.0f;
                U1 = 1.0f;
                f11 = Math.max(0.0f, Math.min(1.0f, (max - 0.62f) / 0.38f)) * 1.0f;
            } else {
                f9 = d7;
                rectF2 = rectF8;
                f10 = 1.0f;
                rectF2.set(rectF6);
                if (z11) {
                    U1 = 1.0f;
                } else {
                    U1 = cm.U1(0.85f, 1.0f, f);
                }
                min = Math.min(1.0f, f) * 1.0f;
                f11 = min;
            }
            canvas2.save();
            float f26 = (f10 - (f9 * 0.04f)) * U1;
            float f27 = f10;
            canvas2.scale(f26, f26, rectF6.left + cm.M(18.0f), rectF6.bottom);
            if (z11 && f < f27 && rectF2.width() > 0.0f) {
                c(canvas2, this.L, rectF2, min);
                RectF rectF9 = rectF2;
                f12 = d4;
                joVar = joVar2;
                rectF = rectF5;
                rectF3 = rectF6;
                z2 = false;
                z3 = true;
                f2 = d3;
                paint = paint2;
                f13 = f;
                rectF4 = rectF7;
                j95.a(canvas, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, rectF2.height() / 2.0f, this.l0, min * this.p0, this.o0);
                this.t0.rewind();
                this.t0.addRoundRect(rectF9, rectF9.height() / 2.0f, rectF9.height() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.t0);
                canvas2 = canvas;
            } else {
                float f28 = min;
                f12 = d4;
                f13 = f;
                joVar = joVar2;
                rectF = rectF5;
                z2 = false;
                z3 = true;
                rectF3 = rectF6;
                rectF4 = rectF7;
                f2 = d3;
                paint = paint2;
                c(canvas2, this.L, rectF3, f28);
                canvas2 = canvas;
                j95.a(canvas2, rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, rectF3.height() / 2.0f, this.l0, this.p0 * f28, this.o0);
            }
            if (f11 > 0.0f) {
                float M12 = rectF3.left + cm.M(12.0f);
                float centerY = rectF3.centerY();
                int i4 = (int) (f11 * 255.0f);
                if (d5 < 1.0f) {
                    f14 = 0.01f;
                    sc scVar = this.e;
                    scVar.setAlpha((int) (i4 * (1.0f - d5)));
                    canvas2.save();
                    float U12 = cm.U1(1.0f, 0.6f, d5);
                    canvas2.scale(U12, U12, cm.M(12.0f) + M12, centerY);
                    f15 = 0.4f;
                    scVar.setBounds((int) M12, (int) (centerY - cm.M(12.0f)), (int) (cm.M(24.0f) + M12), (int) (cm.M(12.0f) + centerY));
                    scVar.draw(canvas2);
                    canvas2.restore();
                } else {
                    f14 = 0.01f;
                    f15 = 0.4f;
                }
                if (d5 > 0.0f) {
                    int i5 = this.m0;
                    Paint paint3 = this.w0;
                    paint3.setColor(i5);
                    paint3.setAlpha((int) (i4 * d5));
                    float U13 = cm.U1(0.6f, 1.0f, d5) * cm.O(5.0f);
                    RectF rectF10 = cm.P;
                    f16 = M12;
                    rectF10.set((cm.M(12.0f) + M12) - U13, centerY - U13, f16 + cm.M(12.0f) + U13, U13 + centerY);
                    canvas2.drawRoundRect(rectF10, cm.O(2.2f), cm.O(2.2f), paint3);
                } else {
                    f16 = M12;
                }
                float M13 = f16 + cm.M(6.0f) + cm.M(24.0f);
                joVar4.C = i4;
                joVar4.setBounds((int) M13, (int) (centerY - cm.M(12.0f)), (int) (cm.M(240.0f) + M13), (int) (cm.M(12.0f) + centerY));
                if (textPaint.getShader() != null) {
                    textPaint.setShader(null);
                }
                canvas2.save();
                float M14 = M13 - cm.M(2.0f);
                float f29 = rectF3.top;
                boolean z13 = this.u0;
                float f30 = rectF3.right;
                if (z13) {
                    M = cm.M(6.0f);
                } else {
                    f30 = (((f30 - cm.M(10.0f)) - cm.M(14.0f)) - cm.M(8.0f)) - cm.M(1.0f);
                    M = cm.M(4.0f);
                }
                canvas2.clipRect(M14, f29, f30 - M, rectF3.bottom);
                joVar4.draw(canvas2);
                if (f12 > f14) {
                    float c = joVar4.c() + M13 + cm.M(3.0f);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int i6 = this.m0;
                    Paint paint4 = this.I;
                    paint4.setColor(i6);
                    for (int i7 = z2; i7 < 3; i7++) {
                        float f31 = c;
                        paint4.setAlpha((int) (i4 * f12 * ((Math.max(0.0f, (float) Math.sin(((((float) (j - this.x0)) / 1200.0f) - (((float) i7) * 0.18f)) * 3.141592653589793d * 2.0d)) * 0.65f) + 0.35f)));
                        canvas2.drawCircle((cm.M(4.5f) * i7) + f31, cm.M(4.5f) + centerY, cm.O(1.4f), paint4);
                        c = f31;
                        uptimeMillis = uptimeMillis;
                    }
                    invalidate();
                }
                canvas2.restore();
                float M15 = (((rectF3.right - cm.M(10.0f)) - cm.M(14.0f)) - cm.M(8.0f)) - cm.M(1.0f);
                Paint paint5 = this.H;
                paint5.setAlpha((j6c.p1(0.14f, this.m0) >>> 24) & 255);
                int alpha = paint5.getAlpha();
                float f32 = 1.0f - d5;
                paint5.setAlpha((int) (alpha * f11 * f32));
                canvas2.drawRect(M15, centerY - cm.M(9.0f), cm.O(1.0f) + M15, cm.M(9.0f) + centerY, paint5);
                paint5.setAlpha(alpha);
                boolean z14 = this.u0;
                RectF rectF11 = this.T;
                if (z14) {
                    rectF11.setEmpty();
                } else {
                    rectF11.set(M15 - cm.M(4.0f), rectF3.top, rectF3.right, rectF3.bottom);
                }
                float M16 = (rectF3.right - cm.M(10.0f)) - cm.M(7.0f);
                paint.setAlpha((int) (i4 * f32));
                canvas2.save();
                canvas2.translate(M16, ((centerY - cm.O(1.9f)) - cm.O(f15)) - (cm.O(1.0f) * d6));
                canvas2.drawPath(this.K, paint);
                canvas2.restore();
            } else {
                f14 = 0.01f;
                f15 = 0.4f;
            }
            canvas2.restore();
            float d8 = this.e0.d(this.a0) * f13;
            if (d8 > f14) {
                if (this.j0 == 2) {
                    z8 = z3;
                } else {
                    z8 = z2;
                }
                float d9 = this.h0.d(z8);
                rectF4.set(rectF3.right + cm.M(6.0f), rectF3.top, rectF3.right + cm.M(6.0f) + f8, rectF3.bottom);
                float U14 = (1.0f - (d9 * 0.08f)) * cm.U1(f15, 1.0f, d8);
                canvas2.save();
                canvas2.scale(U14, U14, rectF4.centerX(), rectF4.centerY());
                float min3 = Math.min(1.0f, d8 * 1.5f) * 1.0f;
                c(canvas2, this.M, rectF4, min3);
                j95.a(canvas2, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, rectF4.height() / 2.0f, this.l0, this.p0 * min3, this.o0);
                int centerX = (int) rectF4.centerX();
                int centerY2 = (int) rectF4.centerY();
                int M17 = centerX - cm.M(12.0f);
                int M18 = centerY2 - cm.M(12.0f);
                int M19 = cm.M(12.0f) + centerX;
                int M20 = cm.M(12.0f) + centerY2;
                Drawable drawable = this.h;
                drawable.setBounds(M17, M18, M19, M20);
                drawable.setAlpha((int) (min3 * 255.0f));
                drawable.draw(canvas2);
                canvas2.restore();
            } else {
                rectF4.setEmpty();
            }
        } else {
            joVar = joVar3;
            rectF = rectF5;
            z2 = false;
            z3 = true;
            f2 = d3;
            f3 = 2.0f;
            paint = paint2;
            rectF6.setEmpty();
            rectF7.setEmpty();
        }
        int i8 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        RectF rectF12 = this.S;
        if (i8 > 0 && z) {
            float M21 = cm.M(36.0f);
            RectF rectF13 = rectF;
            float M22 = rectF13.top - cm.M(8.0f);
            float f33 = M22 - M21;
            RectF rectF14 = this.U;
            rectF14.set(rectF13.left + cm.M(f3), f33, rectF13.left + cm.M(f3) + f18, M22);
            float f34 = rectF14.right + f17;
            rectF12.set(f34, f33, this.E0 + f34, M22);
            View view2 = this.d;
            if (Math.abs(view2.getLeft() - rectF12.left) > 1.0f || Math.abs(view2.getTop() - rectF12.top) > 1.0f || Math.abs(view2.getRight() - rectF12.right) > 1.0f || view2.getHeight() != ((int) M21)) {
                view2.layout((int) rectF12.left, (int) rectF12.top, (int) rectF12.right, (int) rectF12.bottom);
            }
            float f35 = f2;
            float max3 = Math.max(0.0f, Math.min(1.0f, f35));
            float B = cyb.B(max3, f3, 3.0f, max3 * max3);
            float f36 = f35 * 1.5f;
            float max4 = Math.max(0.0f, Math.min(1.0f, f36));
            if (this.j0 == 3) {
                z4 = z3;
            } else {
                z4 = z2;
            }
            float d10 = this.i0.d(z4);
            canvas2.save();
            float f37 = 1.0f - B;
            canvas2.translate(0.0f, cm.M(6.0f) * f37);
            float f38 = (B * 0.1f) + 0.9f;
            float B2 = cyb.B(d10, 0.06f, 1.0f, f38);
            canvas2.scale(B2, B2, rectF14.centerX(), rectF14.centerY());
            c(canvas2, this.O, rectF14, max4);
            float f39 = M21 / 2.0f;
            j95.a(canvas2, rectF14.left, rectF14.top, rectF14.right, rectF14.bottom, f39, this.l0, this.p0 * max4, this.o0);
            int M23 = cm.M(18.5f);
            float f40 = M23 / 2.0f;
            float centerX2 = ((int) rectF14.centerX()) - f40;
            int round = Math.round(centerX2);
            float centerY3 = ((int) rectF14.centerY()) - f40;
            int round2 = Math.round(centerY3);
            int round3 = Math.round(centerX2) + M23;
            int round4 = Math.round(centerY3) + M23;
            Drawable drawable2 = this.n;
            drawable2.setBounds(round, round2, round3, round4);
            float f41 = max4 * 255.0f;
            int i9 = (int) f41;
            drawable2.setAlpha(i9);
            drawable2.draw(canvas2);
            canvas2.restore();
            if (this.j0 == 4) {
                z5 = z3;
            } else {
                z5 = z2;
            }
            float d11 = this.J0.d(z5);
            canvas2.save();
            canvas2.translate(0.0f, cm.M(6.0f) * f37);
            float f42 = (1.0f - (d11 * 0.04f)) * f38;
            canvas2.scale(f42, f42, rectF12.left + cm.M(18.0f), rectF12.bottom);
            c(canvas2, this.N, rectF12, max4);
            j95.a(canvas2, rectF12.left, rectF12.top, rectF12.right, rectF12.bottom, f39, this.l0, this.p0 * max4, this.o0);
            float centerY4 = rectF12.centerY();
            int M24 = (int) (rectF12.left + cm.M(12.0f));
            int M25 = (int) (centerY4 - cm.M(9.0f));
            Drawable drawable3 = this.r;
            drawable3.setBounds(M24, M25, cm.M(18.0f) + M24, cm.M(18.0f) + M25);
            drawable3.setAlpha(i9);
            drawable3.draw(canvas2);
            float M26 = (rectF12.right - cm.M(13.0f)) - cm.M(4.0f);
            float M27 = rectF12.left + cm.M(12.0f) + cm.M(18.0f) + cm.M(6.0f);
            jo joVar5 = joVar;
            joVar5.C = (int) (cm.U1(0.5f, 1.0f, this.H0.d(this.D0)) * f41);
            float O = centerY4 - cm.O(1.0f);
            joVar5.setBounds((int) M27, (int) (O - cm.M(12.0f)), (int) (M27 + cm.M(240.0f)), (int) (O + cm.M(12.0f)));
            canvas2.save();
            canvas2.clipRect(rectF12.left, rectF12.top, M26 - cm.M(8.0f), rectF12.bottom);
            joVar5.draw(canvas2);
            canvas2.restore();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * max4));
            canvas2.save();
            canvas2.translate(M26, centerY4 - cm.O(1.9f));
            canvas2.drawPath(this.K, paint);
            canvas2.restore();
            paint.setAlpha(alpha2);
            canvas2.restore();
            b(canvas2, this.I0, rectF13.left + cm.M(2.0f), ((rectF13.top - cm.M(8.0f)) - cm.M(36.0f)) - cm.M(8.0f), this.m0, this.l0, Math.max(0.0f, Math.min(1.0f, f36)));
        } else {
            rectF12.setEmpty();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt3.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
            str2 = xv2.n(1, 0, str2);
        } else if (str2.endsWith("...")) {
            str2 = xv2.n(3, 0, str2);
        }
        this.s.t(str2, true, true);
        invalidate();
    }

    public final void f() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = j6c.X5;
        f6c f6cVar = this.b;
        if (cm.B(j6c.u0(i4, f6cVar)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.l0 = z;
        int u0 = j6c.u0(j6c.A6, f6cVar);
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
        this.H.setColor(j6c.p1(0.14f, this.m0));
        Paint paint = this.y;
        paint.setColor(16777216);
        float M = cm.M(8.0f);
        float M2 = cm.M(2.0f);
        if (this.l0) {
            i3 = 1426063360;
        } else {
            i3 = 570425344;
        }
        paint.setShadowLayer(M, 0.0f, M2, i3);
        hn0 hn0Var = this.L;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.M;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        hn0 hn0Var3 = this.N;
        if (hn0Var3 != null) {
            hn0Var3.updateColors();
        }
        hn0 hn0Var4 = this.O;
        if (hn0Var4 != null) {
            hn0Var4.updateColors();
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

    public void setGearGlass(hn0 hn0Var) {
        this.O = hn0Var;
        if (hn0Var != null) {
            hn0Var.s(cm.M(18.0f));
        }
    }

    public void setIsland(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (z) {
            this.d0.e(true, 0.0f);
            this.c0.e(true, 0.0f);
            this.q0 = true;
            sc scVar = this.e;
            Objects.requireNonNull(scVar);
            cm.g3(new rc(scVar, (byte) 1), 160L);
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
            this.v0.e(true, f);
        }
        if (!z) {
            sc scVar = this.e;
            Objects.requireNonNull(scVar);
            cm.g3(new rc(scVar, (byte) 1), 120L);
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
