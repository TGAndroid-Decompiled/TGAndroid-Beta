package defpackage;

import android.app.Activity;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class hn9 extends View implements ft4 {
    public boolean A0;
    public boolean B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public final go F0;
    public final go G0;
    public final Paint H;
    public final go H0;
    public final Paint I;
    public final go I0;
    public final Paint J;
    public final go J0;
    public final Paint K;
    public final go K0;
    public final Matrix L;
    public float L0;
    public final RadialGradient M;
    public final go M0;
    public final p71 N;
    public final go N0;
    public final p71 O;
    public final go O0;
    public final p71 P;
    public final fn9 P0;
    public float Q;
    public final fn9 Q0;
    public final go R;
    private final Path R0;
    public boolean S;
    private final Path S0;
    public final go T;
    public final PointF T0;
    public long U;
    public final PointF U0;
    public long V;
    public final PointF V0;
    private final Path W;
    public final PointF W0;
    public final PointF X0;
    public final PointF Y0;
    public final PointF Z0;
    public gn9 a;
    public final PointF a0;
    public final PointF a1;
    public final ImageReceiver b;
    public final PointF b0;
    public boolean b1;
    public final kr2 c;
    public final PointF c0;
    public final Drawable d;
    public final t01 d0;
    public final Drawable e;
    public boolean e0;
    public final Drawable f;
    public boolean f0;
    public boolean g0;
    public final Drawable h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public final go l0;
    public float m0;
    public final Drawable n;
    public float n0;
    public float o0;
    public float p0;
    public final go q0;
    public final Paint r;
    public float r0;
    public final Paint s;
    public boolean s0;
    public final go t0;
    public final go u0;
    public boolean v0;
    public final Paint w;
    public final float[] w0;
    public final Paint x;
    public final go x0;
    public final Paint y;
    public boolean y0;
    public long z0;

    public hn9(Activity activity) {
        super(activity);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        Paint paint2 = new Paint(1);
        this.w = paint2;
        Paint paint3 = new Paint(1);
        this.x = paint3;
        Paint paint4 = new Paint(1);
        this.y = paint4;
        Paint paint5 = new Paint(1);
        this.H = paint5;
        Paint paint6 = new Paint(1);
        this.I = paint6;
        Paint paint7 = new Paint(1);
        this.J = paint7;
        Paint paint8 = new Paint(1);
        this.K = paint8;
        Matrix matrix = new Matrix();
        this.L = matrix;
        this.N = new p71(this);
        this.O = new p71(this);
        this.P = new p71(this);
        d93 d93Var = d93.h;
        this.R = new go(this, 0L, 310L, d93Var);
        this.T = new go(this, 0L, 330L, d93Var);
        this.W = new Path();
        this.a0 = new PointF(-an.O(9.666667f), an.O(2.3333333f));
        this.b0 = new PointF(-an.O(2.8333333f), an.O(8.666667f));
        this.c0 = new PointF(an.O(9.666667f), an.O(-3.6666667f));
        this.l0 = new go(this, 0L, 200L, d93.f);
        this.q0 = new go(this, 0L, 350L, d93Var);
        this.r0 = -1.0f;
        this.s0 = true;
        this.t0 = new go(this, 0L, 350L, d93Var);
        this.u0 = new go(this, 0L, 850L, d93Var);
        this.w0 = new float[2];
        this.x0 = new go(this, 0L, 350L, d93Var);
        this.F0 = new go(this, 0L, 350L, d93Var);
        this.G0 = new go(this, 0L, 650L, d93Var);
        this.H0 = new go(this, 0L, 160L, d93.i);
        this.I0 = new go(this, 0L, 750L, d93Var);
        this.J0 = new go(this, 0L, 650L, d93Var);
        this.K0 = new go(this, 0L, 320L, d93Var);
        this.M0 = new go(this, 0L, 320L, d93Var);
        this.N0 = new go(this, 0L, 320L, d93Var);
        this.O0 = new go(this, 0L, 320L, d93Var);
        this.P0 = new fn9(this, (byte) 2);
        this.Q0 = new fn9(this, (byte) 3);
        this.R0 = new Path();
        this.S0 = new Path();
        this.T0 = new PointF();
        this.U0 = new PointF();
        this.V0 = new PointF();
        this.W0 = new PointF();
        this.X0 = new PointF();
        this.Y0 = new PointF();
        this.Z0 = new PointF();
        this.a1 = new PointF();
        setWillNotDraw(false);
        t01 t01Var = new t01(this, this);
        this.d0 = t01Var;
        sne.l(this, t01Var);
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(48.0f), new int[]{-577231, -577231, -1}, new float[]{0.0f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.M = radialGradient;
        radialGradient.setLocalMatrix(matrix);
        paint5.setShader(radialGradient);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(-577231);
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        paint3.setColor(1677721600);
        paint4.setColor(-1);
        paint6.setColor(1493172223);
        paint7.setColor(402653184);
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        paint7.setStyle(style);
        paint7.setStrokeCap(cap);
        paint8.setStyle(style);
        paint8.setStrokeJoin(Paint.Join.ROUND);
        paint8.setStrokeCap(cap);
        if (Build.VERSION.SDK_INT >= 29) {
            paint8.setBlendMode(BlendMode.CLEAR);
        } else {
            paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        imageReceiver.o0(this);
        imageReceiver.E0 = true;
        imageReceiver.p0(an.M(6.0f));
        Drawable mutate = activity.getResources().getDrawable(2131232235).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, mode));
        kr2 kr2Var = new kr2(ord.Z(an.M(6.0f), -13750737), mutate);
        this.c = kr2Var;
        kr2Var.x = false;
        int M = an.M(24.0f);
        int M2 = an.M(24.0f);
        kr2Var.e = M;
        kr2Var.f = M2;
        Drawable mutate2 = activity.getResources().getDrawable(2131232300).mutate();
        this.d = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate3 = activity.getResources().getDrawable(2131232300).mutate();
        this.e = mutate3;
        mutate3.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate4 = activity.getResources().getDrawable(2131232170).mutate();
        this.f = mutate4;
        mutate4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate5 = activity.getResources().getDrawable(2131232161).mutate();
        this.h = mutate5;
        mutate5.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate6 = activity.getResources().getDrawable(2131232362).mutate();
        this.n = mutate6;
        mutate6.setColorFilter(new PorterDuffColorFilter(-1, mode));
        h();
    }

    public static void a(float f, float f2, double d, float f3, PointF pointF) {
        double d2 = f3;
        pointF.x = (float) ((Math.cos(d) * d2) + f);
        pointF.y = (float) ((Math.sin(d) * d2) + f2);
    }

    public static void f(Drawable drawable, float f, float f2) {
        float max = Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()) / 2.0f;
        drawable.setBounds((int) (f - max), (int) (f2 - max), (int) (f + max), (int) (f2 + max));
    }

    public final boolean b() {
        if (this.L0 >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean c(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.v0) {
            if ((!z || f4 - f2 <= an.M(100.0f)) && Math.abs(f3 - f) <= f5) {
                return true;
            }
            return false;
        } else if (w0h.a(f, f2, f3, f4) <= f5) {
            return true;
        } else {
            return false;
        }
    }

    public final void d(float f) {
        long j;
        if (f > 180.0f) {
            j = 620;
        } else {
            j = 310;
        }
        this.R.g = j;
        this.Q += f;
        invalidate();
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        t01 t01Var = this.d0;
        if (t01Var != null && t01Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(boolean z, float f) {
        boolean z2;
        if (Math.abs(f - this.L0) < 0.01f) {
            return;
        }
        this.L0 = f;
        if (!z) {
            if (f > 0.0f && !this.v0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.M0.g(z2, true);
            this.N0.f(true, f);
        }
        invalidate();
    }

    public final void g(boolean z) {
        this.y0 = false;
        if (!z) {
            go goVar = this.x0;
            goVar.getClass();
            goVar.f(true, 0.0f);
        }
        invalidate();
    }

    public final void h() {
        o35 o35Var;
        l25 l25Var;
        if (this.a != null) {
            ArrayList arrayList = kq7.w1(this.b.d).S1().w.b;
            this.b.n0(0, 0, true);
            if (arrayList != null && !arrayList.isEmpty() && ((urb) arrayList.get(0)).O0 != null) {
                this.b.Y(oz5.g(((urb) arrayList.get(0)).O0.getAbsolutePath()), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
        }
        o25 o25Var = null;
        if (s35.n != null) {
            o35Var = s35.n.d;
        } else {
            o35Var = null;
        }
        if (o35Var != null && (l25Var = o35Var.e) != null) {
            o25[] o25VarArr = l25Var.e;
            if (o25VarArr.length > 0) {
                o25Var = o25VarArr[0];
            }
        }
        if (o25Var != null && o25Var.e != null) {
            boolean z = o25Var.c;
            ImageReceiver imageReceiver = this.b;
            if (z) {
                imageReceiver.Y(oz5.g("vthumb://" + o25Var.a + ":" + o25Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
            imageReceiver.n0(o25Var.f, 0, true);
            this.b.Y(oz5.g("thumb://" + o25Var.a + ":" + o25Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
            return;
        }
        this.b.f0(this.c);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.b.J();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        ?? r21;
        Canvas canvas2;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        RectF rectF;
        Paint paint;
        float f22;
        float f23;
        RectF rectF2;
        float f24;
        float f25;
        boolean z2;
        boolean z3;
        RectF rectF3;
        float f26;
        long j;
        Canvas canvas3;
        float f27;
        float f28;
        float f29;
        float f30;
        float f31;
        float f32;
        int i;
        Drawable drawable;
        go goVar;
        p71 p71Var;
        float f33;
        float f34;
        float f35;
        float f36;
        double d;
        double d2;
        float f37;
        if (this.v0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f38 = this.t0.f(false, f);
        if (this.v0) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f39 = this.u0.f(false, f2);
        float f40 = this.r0;
        if (f40 < 0.0f) {
            if (this.s0) {
                f37 = 1.0f;
            } else {
                f37 = 0.0f;
            }
            f40 = this.q0.f(false, f37);
        }
        float max = Math.max(f38, f40);
        if (this.A0) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        float f41 = this.F0.f(false, f3);
        int i2 = (Math.abs(this.C0 - this.m0) > an.M(64.0f) ? 1 : (Math.abs(this.C0 - this.m0) == an.M(64.0f) ? 0 : -1));
        p71 p71Var2 = this.N;
        if (i2 < 0 && (this.v0 || p71Var2.i)) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float f42 = this.G0.f(false, f4) * f41;
        if (Math.abs(this.C0 - this.m0) < an.M(64.0f)) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        float f43 = this.H0.f(false, f5) * f41;
        float i3 = Utilities.i((this.C0 - this.m0) / an.M(16.0f), 1.0f, -1.0f);
        float i4 = Utilities.i((this.C0 - this.m0) / an.M(64.0f), 1.0f, -1.0f);
        if (Math.min(Math.abs(this.C0 - this.p0), Math.abs(this.C0 - this.o0)) < an.M(16.0f)) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        float f44 = this.J0.f(false, f6) * f41;
        if (this.L0 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float f45 = 1.0f - f38;
        float e = this.M0.e(z) * f45;
        float f46 = this.N0.f(false, this.L0);
        float e2 = this.O0.e(b());
        if (this.D0) {
            f7 = f38 * max * f41;
        } else {
            f7 = 0.0f;
        }
        if (f7 > 0.0f) {
            f11 = 1.0f;
            float M = this.m0 - an.M(50.0f);
            f12 = 0.0f;
            float M2 = this.m0 + an.M(50.0f);
            Paint paint2 = this.I;
            paint2.setStrokeWidth(an.M(2.0f));
            Paint paint3 = this.J;
            paint3.setStrokeWidth(an.M(2.0f));
            f14 = e;
            float f47 = f7;
            f13 = f39;
            f9 = f44;
            f8 = f43;
            r21 = 1;
            f10 = e2;
            canvas.drawLine(M2, this.n0, an.V1(M2, this.p0 - an.M(30.0f), f7), this.n0, paint3);
            canvas.drawLine(M2, this.n0, an.V1(M2, this.p0 - an.M(30.0f), f47), this.n0, paint2);
            canvas.drawLine(M, this.n0, an.V1(M, this.o0 + an.M(30.0f), f47), this.n0, paint3);
            canvas2 = canvas;
            canvas2.drawLine(M, this.n0, an.V1(M, this.o0 + an.M(30.0f), f47), this.n0, paint2);
        } else {
            f8 = f43;
            f9 = f44;
            f10 = e2;
            f11 = 1.0f;
            f12 = 0.0f;
            f13 = f39;
            r21 = 1;
            canvas2 = canvas;
            f14 = e;
        }
        float f48 = this.m0;
        float V1 = an.V1(f48, this.I0.f(false, (an.M(4.0f) * i3) + f48), f42);
        float V12 = an.V1(an.Y1(f38, an.M(29.0f), an.M(12.0f)), an.M(32.0f) - (Math.abs(i4) * an.M(4.0f)), f42);
        float Y1 = an.Y1(f42, an.Y1(f38, an.M(32.0f), an.M(7.0f)), an.M(32.0f));
        if (this.s0) {
            f15 = f12;
        } else {
            f15 = 0.2f;
        }
        float V13 = an.V1(p71Var2.a(f15), (this.l0.f(false, this.k0) * 0.2f) + f11, f38);
        RectF rectF4 = an.P;
        float f49 = V1 - V12;
        float f50 = this.n0;
        float f51 = V1 + V12;
        rectF4.set(f49, f50 - V12, f51, f50 + V12);
        float f52 = f11 - f10;
        int f53 = gr2.f(max * f52, -1, -577231);
        Paint paint4 = this.r;
        paint4.setColor(f53);
        int i5 = (f10 > f12 ? 1 : (f10 == f12 ? 0 : -1));
        if (i5 > 0) {
            canvas2.save();
            canvas2.scale(V13, V13, this.m0, this.n0);
            paint4.setAlpha((int) (f52 * 255.0f));
            canvas2.drawRoundRect(rectF4, Y1, Y1, paint4);
            canvas2.restore();
            f17 = f51;
            f18 = f38;
            f19 = f41;
            f20 = f49;
            f16 = f52;
            paint = paint4;
            f21 = V13;
            rectF = rectF4;
            f22 = max;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            f16 = f52;
            f17 = f51;
            f18 = f38;
            f19 = f41;
            f20 = f49;
            f21 = V13;
            rectF = rectF4;
            paint = paint4;
            f22 = max;
            canvas2.save();
        }
        canvas2.scale(f21, f21, this.m0, this.n0);
        paint.setAlpha(255);
        canvas2.drawRoundRect(rectF, Y1, Y1, paint);
        if (i5 > 0) {
            Paint paint5 = this.K;
            paint5.setStrokeWidth(an.M(4.0f));
            this.W.rewind();
            Path path = this.W;
            PointF pointF = this.a0;
            f25 = 0.7f;
            path.moveTo(pointF.x, pointF.y);
            Path path2 = this.W;
            float f54 = pointF.x;
            PointF pointF2 = this.b0;
            float f55 = f10 / 0.3f;
            f23 = 0.3f;
            rectF2 = rectF;
            f24 = Y1;
            float f56 = f11;
            float f57 = f12;
            path2.lineTo(an.V1(f54, pointF2.x, Utilities.i(f55, f56, f57)), an.V1(pointF.y, pointF2.y, Utilities.i(f55, f56, f57)));
            if (f10 > 0.3f) {
                Path path3 = this.W;
                float f58 = pointF2.x;
                PointF pointF3 = this.c0;
                float f59 = (f10 - 0.3f) / 0.7f;
                path3.lineTo(an.V1(f58, pointF3.x, Utilities.i(f59, f56, f57)), an.V1(pointF2.y, pointF3.y, Utilities.i(f59, f56, f57)));
            }
            canvas2.translate(this.m0, this.n0);
            canvas2.drawPath(this.W, paint5);
        } else {
            f23 = 0.3f;
            rectF2 = rectF;
            f24 = Y1;
            f25 = 0.7f;
        }
        canvas2.restore();
        canvas2.save();
        float max2 = Math.max(f21, 1.0f);
        canvas2.scale(max2, max2, this.m0, this.n0);
        float max3 = Math.max(an.O(33.5f), ((1.0f - f42) * an.M(5.0f) * f14) + an.V1(an.O(4.5f), an.M(9.0f), f42) + V12);
        float Y12 = an.Y1(f14, an.M(3.0f), an.M(4.0f));
        float V14 = an.V1(max3, (V12 - Y12) - an.M(4.0f), f10);
        float f60 = this.m0;
        float f61 = this.n0;
        RectF rectF5 = rectF2;
        rectF5.set(f60 - V14, f61 - V14, f60 + V14, f61 + V14);
        Paint paint6 = this.s;
        paint6.setStrokeWidth(Y12);
        paint6.setAlpha((int) (an.V1(1.0f, f23, f14) * 255.0f * f16));
        canvas2.drawCircle(this.m0, this.n0, V14, paint6);
        if (f14 > 0.0f) {
            z2 = r21;
        } else {
            z2 = false;
        }
        if (f46 > 0.0f) {
            z3 = r21;
        } else {
            z3 = false;
        }
        if (z2 & z3) {
            paint6.setAlpha(255);
            rectF3 = rectF5;
            canvas2.drawArc(rectF3, -90.0f, f46 * 360.0f, false, paint6);
        } else {
            rectF3 = rectF5;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.U;
        if (this.v0) {
            f26 = 0.0f;
        } else {
            f26 = 1.0f - f13;
        }
        if (this.a != null) {
            j = 177000;
        } else {
            j = 60000;
        }
        long j2 = j;
        float min = Math.min((((float) currentTimeMillis) / 60000.0f) * 360.0f, 360.0f);
        float e3 = this.x0.e(this.y0);
        Paint paint7 = this.w;
        paint7.setStrokeWidth(Y12);
        paint7.setAlpha((int) (Math.max(e3 * f25, 1.0f - f26) * 255.0f));
        if (e3 <= 0.0f) {
            canvas3 = canvas;
            canvas3.drawArc(rectF3, -90.0f, min, false, paint7);
        } else {
            float[] fArr = this.w0;
            lm2.a((float) ((SystemClock.elapsedRealtime() - this.z0) % 5400), fArr);
            invalidate();
            float f62 = fArr[0];
            float f63 = fArr[r21];
            float f64 = (f62 + f63) / 2.0f;
            float abs = Math.abs(f63 - f62) / 2.0f;
            if (this.y0) {
                float f65 = min / 2.0f;
                f64 = an.V1((-90.0f) + f65, f64, e3);
                abs = an.V1(f65, abs, e3);
            }
            float f66 = f64 - abs;
            float f67 = abs * 2.0f;
            canvas3 = canvas;
            canvas3.drawArc(rectF3, f66, f67, false, paint7);
        }
        if (this.v0) {
            invalidate();
            long j3 = currentTimeMillis / 1000;
            if (j3 != this.V / 1000) {
                ((lub) this.a).a.N0.a(j3, r21);
            }
            if (j2 > 0 && currentTimeMillis >= j2) {
                post(new fn9(this, (byte) 0));
            }
            this.V = currentTimeMillis;
        }
        canvas3.restore();
        boolean z4 = this.E0;
        Paint paint8 = this.x;
        p71 p71Var3 = this.P;
        if (z4) {
            float a = p71Var3.a(0.2f) * f18;
            if (a > 0.0f) {
                canvas3.save();
                canvas3.scale(a, a, this.o0, this.n0);
                canvas3.drawCircle(this.o0, this.n0, an.M(22.0f), paint8);
                canvas3.rotate(-getRotation(), this.o0, this.n0);
                this.f.draw(canvas3);
                canvas3.restore();
            }
        }
        float a2 = p71Var3.a(0.2f) * f45 * f16;
        if (a2 > 0.0f) {
            canvas3.save();
            canvas3.scale(a2, a2, this.o0, this.n0);
            canvas3.rotate(-getRotation(), this.o0, this.n0);
            this.b.g(canvas3);
            canvas3.restore();
        }
        if (this.S) {
            f27 = 1.0f;
        } else {
            f27 = 0.0f;
        }
        float f68 = this.T.f(false, f27);
        int i6 = (f68 > 0.0f ? 1 : (f68 == 0.0f ? 0 : -1));
        Drawable drawable2 = this.e;
        Paint paint9 = this.y;
        go goVar2 = this.R;
        p71 p71Var4 = this.O;
        if (i6 > 0) {
            canvas3.save();
            float a3 = p71Var4.a(0.2f) * f68 * f16;
            canvas3.scale(a3, a3, this.p0, this.n0);
            canvas3.rotate(goVar2.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, an.M(22.0f), paint9);
            drawable2.draw(canvas3);
            canvas3.restore();
        }
        if (f68 < 1.0f) {
            canvas3.save();
            f28 = f16;
            float h = kl4.h(1.0f, f68, p71Var4.a(0.2f), f28);
            canvas3.scale(h, h, this.p0, this.n0);
            canvas3.rotate(goVar2.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, an.M(22.0f), paint8);
            this.d.draw(canvas3);
            canvas3.restore();
        } else {
            f28 = f16;
        }
        if (this.D0 && !b()) {
            float f69 = f9;
            f29 = an.V1(an.M(16.0f), an.V1((Math.abs(i4) * an.M(8.0f)) + an.M(8.0f), an.M(22.0f), f69), Math.max(f69, f42)) * f19 * f22 * f18;
        } else {
            f29 = 0.0f;
        }
        if (!this.D0 && this.v0) {
            f30 = 1.0f;
        } else {
            f30 = 0.0f;
        }
        float f70 = this.K0.f(false, f30);
        int i7 = (f29 > 0.0f ? 1 : (f29 == 0.0f ? 0 : -1));
        if (i7 > 0) {
            Paint paint10 = this.H;
            paint10.setAlpha(255);
            canvas3.drawCircle(this.C0, this.n0, f29, paint10);
            float f71 = this.C0;
            f32 = 22.0f;
            float f72 = f29;
            float i8 = Utilities.i(1.0f - ((Math.abs(i4) * f19) / 1.3f), 1.0f, 0.0f);
            float abs2 = Math.abs(V1 - f71);
            if (abs2 < V12 + (f72 * 2.0f) && i8 < 0.6f) {
                float f73 = V12 + f72;
                double d3 = 0.0d;
                if (abs2 < f73) {
                    float f74 = V12 * V12;
                    float f75 = abs2 * abs2;
                    float f76 = f72 * f72;
                    f36 = abs2;
                    f31 = f70;
                    double acos = Math.acos(((f74 + f75) - f76) / ((V12 * 2.0f) * abs2));
                    d2 = Math.acos(((f76 + f75) - f74) / (f35 * f36));
                    d = acos;
                } else {
                    f36 = abs2;
                    f31 = f70;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                if (f71 <= V1) {
                    d3 = 3.141592653589793d;
                }
                double d4 = d;
                double acos2 = (float) Math.acos((V12 - f72) / f36);
                double d5 = acos2 - d4;
                double d6 = i8;
                double d7 = d5 * d6;
                double d8 = d3 + d4 + d7;
                double d9 = (d3 - d4) - d7;
                double d10 = ((3.141592653589793d - d2) - acos2) * d6;
                double d11 = ((d3 + 3.141592653589793d) - d2) - d10;
                double d12 = (d3 - 3.141592653589793d) + d2 + d10;
                float f77 = this.n0;
                PointF pointF4 = this.T0;
                a(V1, f77, d8, V12, pointF4);
                float f78 = this.n0;
                PointF pointF5 = this.U0;
                a(V1, f78, d9, V12, pointF5);
                float f79 = this.n0;
                PointF pointF6 = this.V0;
                a(f71, f79, d11, f72, pointF6);
                float f80 = this.n0;
                i = i7;
                PointF pointF7 = this.W0;
                a(f71, f80, d12, f72, pointF7);
                f34 = f72;
                f33 = f28;
                drawable = drawable2;
                goVar = goVar2;
                p71Var = p71Var4;
                float min2 = Math.min(1.0f, (f36 * 2.0f) / f73) * Math.min(i8 * 2.4f, w0h.a(pointF4.x, pointF4.y, pointF6.x, pointF6.y) / f73);
                float f81 = V12 * min2;
                float f82 = f34 * min2;
                a(pointF4.x, pointF4.y, d8 - 1.5707963705062866d, f81, this.X0);
                a(pointF5.x, pointF5.y, d9 + 1.5707963705062866d, f81, this.Y0);
                a(pointF6.x, pointF6.y, d11 + 1.5707963705062866d, f82, this.Z0);
                a(pointF7.x, pointF7.y, d12 - 1.5707963705062866d, f82, this.a1);
                float f83 = f18;
                float C = ayb.C(f19, f22, f83, f8);
                if (C > 0.0f) {
                    this.R0.rewind();
                    this.R0.moveTo(pointF4.x, pointF4.y);
                    Path path4 = this.R0;
                    PointF pointF8 = this.X0;
                    float f84 = pointF8.x;
                    float f85 = pointF8.y;
                    f18 = f83;
                    PointF pointF9 = this.Z0;
                    path4.cubicTo(f84, f85, pointF9.x, pointF9.y, pointF6.x, pointF6.y);
                    this.R0.lineTo(pointF7.x, pointF7.y);
                    Path path5 = this.R0;
                    PointF pointF10 = this.a1;
                    float f86 = pointF10.x;
                    float f87 = pointF10.y;
                    PointF pointF11 = this.Y0;
                    path5.cubicTo(f86, f87, pointF11.x, pointF11.y, pointF5.x, pointF5.y);
                    this.R0.lineTo(pointF4.x, pointF4.y);
                    paint10.setAlpha((int) (C * 255.0f));
                    canvas3.drawPath(this.R0, paint10);
                    float f88 = this.n0;
                    rectF3.set(f20, f88 - V12, f17, f88 + V12);
                    float f89 = f24;
                    canvas3.drawRoundRect(rectF3, f89, f89, paint10);
                } else {
                    f18 = f83;
                }
            } else {
                f31 = f70;
                i = i7;
                drawable = drawable2;
                goVar = goVar2;
                p71Var = p71Var4;
                f33 = f28;
                f34 = f72;
            }
        } else {
            f31 = f70;
            f32 = 22.0f;
            i = i7;
            drawable = drawable2;
            goVar = goVar2;
            p71Var = p71Var4;
            f33 = f28;
            f34 = f29;
        }
        if (i > 0 || f31 > 0.0f) {
            float a4 = p71Var3.a(0.2f) * f18 * f33;
            canvas3.save();
            this.S0.rewind();
            if (i > 0) {
                this.S0.addCircle(this.C0, this.n0, f34, Path.Direction.CW);
            }
            if (f31 > 0.0f && this.E0) {
                this.S0.addCircle(this.o0, this.n0, an.M(f32) * f31 * a4, Path.Direction.CW);
            }
            canvas3.clipPath(this.S0);
            if (this.E0) {
                canvas3.save();
                canvas3.scale(a4, a4, this.o0, this.n0);
                canvas3.drawCircle(this.o0, this.n0, an.M(f32), paint9);
                canvas3.rotate(-getRotation(), this.o0, this.n0);
                this.h.draw(canvas3);
                canvas3.restore();
            }
            float a5 = p71Var.a(0.2f) * f33;
            canvas3.save();
            canvas3.scale(a5, a5, this.p0, this.n0);
            canvas3.rotate(goVar.f(false, this.Q) - getRotation(), this.p0, this.n0);
            canvas3.drawCircle(this.p0, this.n0, an.M(f32), paint9);
            drawable.draw(canvas3);
            canvas3.restore();
            canvas3.restore();
        }
        t01 t01Var = this.d0;
        if (t01Var != null) {
            boolean b = b();
            boolean z5 = this.e0;
            boolean z6 = this.v0;
            if (z5 == z6 && this.f0 == b && this.g0 == this.S && this.h0 == this.s0 && this.i0 == this.y0 && this.j0 == this.E0) {
                return;
            }
            this.e0 = z6;
            this.f0 = b;
            this.g0 = this.S;
            this.h0 = this.s0;
            this.i0 = this.y0;
            this.j0 = this.E0;
            t01Var.i();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(100.0f);
        float f = size;
        this.m0 = f / 2.0f;
        this.n0 = M / 2.0f;
        float min = Math.min(an.M(135.0f), f * 0.35f);
        float f2 = this.m0;
        this.o0 = f2 - min;
        float f3 = f2 + min;
        this.p0 = f3;
        float f4 = this.n0;
        float M2 = an.M(14.0f);
        this.d.setBounds((int) (f3 - M2), (int) (f4 - M2), (int) (f3 + M2), (int) (f4 + M2));
        float f5 = this.p0;
        float f6 = this.n0;
        float M3 = an.M(14.0f);
        this.e.setBounds((int) (f5 - M3), (int) (f6 - M3), (int) (f5 + M3), (int) (f6 + M3));
        f(this.f, this.o0, this.n0);
        f(this.h, this.o0, this.n0);
        f(this.n, this.o0, this.n0);
        this.b.h0(this.o0 - an.M(20.0f), this.n0 - an.M(20.0f), an.M(40.0f), an.M(40.0f));
        Matrix matrix = this.L;
        matrix.reset();
        matrix.postTranslate(this.m0, this.n0);
        this.M.setLocalMatrix(matrix);
        setMeasuredDimension(size, M);
        t01 t01Var = this.d0;
        if (t01Var != null) {
            t01Var.i();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(gn9 gn9Var) {
        this.a = gn9Var;
    }

    public void setDual(boolean z) {
        if (z != this.S) {
            this.S = z;
            invalidate();
        }
    }

    @Override
    public void setInvert(float f) {
        this.s.setColor(gr2.f(f, -1, -16777216));
        this.x.setColor(gr2.f(f, 1677721600, 369098752));
        this.I.setColor(gr2.f(f, 1493172223, 285212671));
        this.J.setColor(gr2.f(f, 402653184, 805306368));
        int f2 = gr2.f(f, -1, -16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.d.setColorFilter(new PorterDuffColorFilter(f2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(gr2.f(f, -1, -16777216), mode));
    }
}
