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
public final class ve9 extends View implements no4 {
    public boolean A0;
    public boolean B0;
    public final gn C0;
    public final gn D0;
    public final Paint E;
    public final gn E0;
    public final Paint F;
    public final gn F0;
    public final Paint G;
    public final gn G0;
    public final Paint H;
    public final gn H0;
    public final Matrix I;
    public float I0;
    public final RadialGradient J;
    public final gn J0;
    public final e61 K;
    public final gn K0;
    public final e61 L;
    public final gn L0;
    public final e61 M;
    public final te9 M0;
    public float N;
    public final te9 N0;
    public final gn O;
    private final Path O0;
    public boolean P;
    private final Path P0;
    public final gn Q;
    public final PointF Q0;
    public long R;
    public final PointF R0;
    public long S;
    public final PointF S0;
    private final Path T;
    public final PointF T0;
    public final PointF U;
    public final PointF U0;
    public final PointF V;
    public final PointF V0;
    public final PointF W;
    public final PointF W0;
    public final PointF X0;
    public boolean Y0;
    public ue9 a;
    public final lz0 a0;
    public final ImageReceiver b;
    public boolean b0;
    public final lp2 c;
    public boolean c0;
    public final Drawable d;
    public boolean d0;
    public final Drawable e;
    public boolean e0;
    public final Drawable f;
    public boolean f0;
    public boolean g0;
    public final Drawable h;
    public float h0;
    public final gn i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final Drawable n;
    public final gn n0;
    public float o0;
    public boolean p0;
    public final gn q0;
    public final Paint r;
    public final gn r0;
    public final Paint s;
    public boolean s0;
    public final float[] t0;
    public final gn u0;
    public boolean v0;
    public final Paint w;
    public long w0;
    public final Paint x;
    public boolean x0;
    public final Paint y;
    public boolean y0;
    public float z0;

    public ve9(Activity activity) {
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
        this.E = paint5;
        Paint paint6 = new Paint(1);
        this.F = paint6;
        Paint paint7 = new Paint(1);
        this.G = paint7;
        Paint paint8 = new Paint(1);
        this.H = paint8;
        Matrix matrix = new Matrix();
        this.I = matrix;
        this.K = new e61(this);
        this.L = new e61(this);
        this.M = new e61(this);
        f73 f73Var = f73.h;
        this.O = new gn(this, 0L, 310L, f73Var);
        this.Q = new gn(this, 0L, 330L, f73Var);
        this.T = new Path();
        this.U = new PointF(-bm.O(9.666667f), bm.O(2.3333333f));
        this.V = new PointF(-bm.O(2.8333333f), bm.O(8.666667f));
        this.W = new PointF(bm.O(9.666667f), bm.O(-3.6666667f));
        this.i0 = new gn(this, 0L, 200L, f73.f);
        this.n0 = new gn(this, 0L, 350L, f73Var);
        this.o0 = -1.0f;
        this.p0 = true;
        this.q0 = new gn(this, 0L, 350L, f73Var);
        this.r0 = new gn(this, 0L, 850L, f73Var);
        this.t0 = new float[2];
        this.u0 = new gn(this, 0L, 350L, f73Var);
        this.C0 = new gn(this, 0L, 350L, f73Var);
        this.D0 = new gn(this, 0L, 650L, f73Var);
        this.E0 = new gn(this, 0L, 160L, f73.i);
        this.F0 = new gn(this, 0L, 750L, f73Var);
        this.G0 = new gn(this, 0L, 650L, f73Var);
        this.H0 = new gn(this, 0L, 320L, f73Var);
        this.J0 = new gn(this, 0L, 320L, f73Var);
        this.K0 = new gn(this, 0L, 320L, f73Var);
        this.L0 = new gn(this, 0L, 320L, f73Var);
        this.M0 = new te9(this, (byte) 2);
        this.N0 = new te9(this, (byte) 3);
        this.O0 = new Path();
        this.P0 = new Path();
        this.Q0 = new PointF();
        this.R0 = new PointF();
        this.S0 = new PointF();
        this.T0 = new PointF();
        this.U0 = new PointF();
        this.V0 = new PointF();
        this.W0 = new PointF();
        this.X0 = new PointF();
        setWillNotDraw(false);
        lz0 lz0Var = new lz0(this, this);
        this.a0 = lz0Var;
        rrc.l(this, lz0Var);
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(48.0f), new int[]{-577231, -577231, -1}, new float[]{0.0f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.J = radialGradient;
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
        imageReceiver.p0(this);
        imageReceiver.B0 = true;
        imageReceiver.q0(bm.M(6.0f));
        Drawable mutate = activity.getResources().getDrawable(2131232230).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, mode));
        lp2 lp2Var = new lp2(cyb.Y(bm.M(6.0f), -13750737), mutate);
        this.c = lp2Var;
        lp2Var.x = false;
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        lp2Var.e = M;
        lp2Var.f = M2;
        Drawable mutate2 = activity.getResources().getDrawable(2131232295).mutate();
        this.d = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate3 = activity.getResources().getDrawable(2131232295).mutate();
        this.e = mutate3;
        mutate3.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate4 = activity.getResources().getDrawable(2131232165).mutate();
        this.f = mutate4;
        mutate4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate5 = activity.getResources().getDrawable(2131232156).mutate();
        this.h = mutate5;
        mutate5.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        Drawable mutate6 = activity.getResources().getDrawable(2131232357).mutate();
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
        if (this.I0 >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean c(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.s0) {
            if ((!z || f4 - f2 <= bm.M(100.0f)) && Math.abs(f3 - f) <= f5) {
                return true;
            }
            return false;
        } else if (l4f.a(f, f2, f3, f4) <= f5) {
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
        this.O.g = j;
        this.N += f;
        invalidate();
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        lz0 lz0Var = this.a0;
        if (lz0Var != null && lz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(boolean z, float f) {
        boolean z2;
        if (Math.abs(f - this.I0) < 0.01f) {
            return;
        }
        this.I0 = f;
        if (!z) {
            if (f > 0.0f && !this.s0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.J0.f(z2, true);
            this.K0.e(true, f);
        }
        invalidate();
    }

    public final void g(boolean z) {
        this.v0 = false;
        if (!z) {
            gn gnVar = this.u0;
            gnVar.getClass();
            gnVar.e(true, 0.0f);
        }
        invalidate();
    }

    public final void h() {
        ly4 ly4Var;
        hx4 hx4Var;
        if (this.a != null) {
            ArrayList arrayList = lj7.s1(this.b.d).O1().w.b;
            this.b.o0(0, 0, true);
            if (arrayList != null && !arrayList.isEmpty() && ((dib) arrayList.get(0)).O0 != null) {
                this.b.Z(st5.g(((dib) arrayList.get(0)).O0.getAbsolutePath()), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
        }
        kx4 kx4Var = null;
        if (py4.n != null) {
            ly4Var = py4.n.d;
        } else {
            ly4Var = null;
        }
        if (ly4Var != null && (hx4Var = ly4Var.e) != null) {
            kx4[] kx4VarArr = hx4Var.e;
            if (kx4VarArr.length > 0) {
                kx4Var = kx4VarArr[0];
            }
        }
        if (kx4Var != null && kx4Var.e != null) {
            boolean z = kx4Var.c;
            ImageReceiver imageReceiver = this.b;
            if (z) {
                imageReceiver.Z(st5.g("vthumb://" + kx4Var.a + ":" + kx4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
                return;
            }
            imageReceiver.o0(kx4Var.f, 0, true);
            this.b.Z(st5.g("thumb://" + kx4Var.a + ":" + kx4Var.e), "80_80", null, null, this.c, 0L, null, null, 0);
            return;
        }
        this.b.g0(this.c);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.b.K();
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
        ?? r21;
        Canvas canvas2;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        RectF rectF;
        Paint paint;
        float f14;
        float f15;
        RectF rectF2;
        float f16;
        float f17;
        RectF rectF3;
        Canvas canvas3;
        float f18;
        float f19;
        float f20;
        float f21;
        int i;
        Drawable drawable;
        gn gnVar;
        e61 e61Var;
        float f22;
        float f23;
        float f24;
        float f25;
        double d;
        double d2;
        float e = this.q0.e(false, this.s0 ? 1.0f : 0.0f);
        float e2 = this.r0.e(false, this.s0 ? 1.0f : 0.0f);
        float f26 = this.o0;
        if (f26 < 0.0f) {
            f26 = this.n0.e(false, this.p0 ? 1.0f : 0.0f);
        }
        float max = Math.max(e, f26);
        float e3 = this.C0.e(false, this.x0 ? 1.0f : 0.0f);
        int i2 = (Math.abs(this.z0 - this.j0) > bm.M(64.0f) ? 1 : (Math.abs(this.z0 - this.j0) == bm.M(64.0f) ? 0 : -1));
        e61 e61Var2 = this.K;
        float e4 = this.D0.e(false, (i2 >= 0 || !(this.s0 || e61Var2.i)) ? 0.0f : 1.0f) * e3;
        float e5 = this.E0.e(false, Math.abs(this.z0 - this.j0) < ((float) bm.M(64.0f)) ? 1.0f : 0.0f) * e3;
        float i3 = Utilities.i((this.z0 - this.j0) / bm.M(16.0f), 1.0f, -1.0f);
        float i4 = Utilities.i((this.z0 - this.j0) / bm.M(64.0f), 1.0f, -1.0f);
        float e6 = this.G0.e(false, Math.min(Math.abs(this.z0 - this.m0), Math.abs(this.z0 - this.l0)) < ((float) bm.M(16.0f)) ? 1.0f : 0.0f) * e3;
        float f27 = 1.0f - e;
        float d3 = this.J0.d(this.I0 > 0.0f) * f27;
        float e7 = this.K0.e(false, this.I0);
        float d4 = this.L0.d(b());
        float f28 = this.A0 ? e * max * e3 : 0.0f;
        if (f28 > 0.0f) {
            f4 = 1.0f;
            float M = this.j0 - bm.M(50.0f);
            f5 = 0.0f;
            float M2 = this.j0 + bm.M(50.0f);
            Paint paint2 = this.F;
            paint2.setStrokeWidth(bm.M(2.0f));
            Paint paint3 = this.G;
            paint3.setStrokeWidth(bm.M(2.0f));
            f7 = d3;
            float f29 = f28;
            f6 = e2;
            f2 = e6;
            f = e5;
            r21 = 1;
            f3 = d4;
            canvas.drawLine(M2, this.k0, bm.U1(M2, this.m0 - bm.M(30.0f), f28), this.k0, paint3);
            canvas.drawLine(M2, this.k0, bm.U1(M2, this.m0 - bm.M(30.0f), f29), this.k0, paint2);
            canvas.drawLine(M, this.k0, bm.U1(M, this.l0 + bm.M(30.0f), f29), this.k0, paint3);
            canvas2 = canvas;
            canvas2.drawLine(M, this.k0, bm.U1(M, this.l0 + bm.M(30.0f), f29), this.k0, paint2);
        } else {
            f = e5;
            f2 = e6;
            f3 = d4;
            f4 = 1.0f;
            f5 = 0.0f;
            f6 = e2;
            r21 = 1;
            canvas2 = canvas;
            f7 = d3;
        }
        float f30 = this.j0;
        float U1 = bm.U1(f30, this.F0.e(false, (bm.M(4.0f) * i3) + f30), e4);
        float U12 = bm.U1(bm.X1(e, bm.M(29.0f), bm.M(12.0f)), bm.M(32.0f) - (Math.abs(i4) * bm.M(4.0f)), e4);
        float X1 = bm.X1(e4, bm.X1(e, bm.M(32.0f), bm.M(7.0f)), bm.M(32.0f));
        float U13 = bm.U1(e61Var2.a(this.p0 ? f5 : 0.2f), (this.i0.e(false, this.h0) * 0.2f) + f4, e);
        RectF rectF4 = bm.P;
        float f31 = U1 - U12;
        float f32 = this.k0;
        float f33 = U1 + U12;
        rectF4.set(f31, f32 - U12, f33, f32 + U12);
        float f34 = f4 - f3;
        int f35 = hp2.f(max * f34, -1, -577231);
        Paint paint4 = this.r;
        paint4.setColor(f35);
        int i5 = (f3 > f5 ? 1 : (f3 == f5 ? 0 : -1));
        if (i5 > 0) {
            canvas2.save();
            canvas2.scale(U13, U13, this.j0, this.k0);
            paint4.setAlpha((int) (f34 * 255.0f));
            canvas2.drawRoundRect(rectF4, X1, X1, paint4);
            canvas2.restore();
            f9 = f33;
            f10 = e;
            f11 = e3;
            f12 = f31;
            f8 = f34;
            paint = paint4;
            f13 = U13;
            rectF = rectF4;
            f14 = max;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            f8 = f34;
            f9 = f33;
            f10 = e;
            f11 = e3;
            f12 = f31;
            f13 = U13;
            rectF = rectF4;
            paint = paint4;
            f14 = max;
            canvas2.save();
        }
        canvas2.scale(f13, f13, this.j0, this.k0);
        paint.setAlpha(255);
        canvas2.drawRoundRect(rectF, X1, X1, paint);
        if (i5 > 0) {
            Paint paint5 = this.H;
            paint5.setStrokeWidth(bm.M(4.0f));
            this.T.rewind();
            Path path = this.T;
            PointF pointF = this.U;
            f17 = 0.7f;
            path.moveTo(pointF.x, pointF.y);
            Path path2 = this.T;
            float f36 = pointF.x;
            PointF pointF2 = this.V;
            float f37 = f3 / 0.3f;
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = X1;
            float f38 = f4;
            float f39 = f5;
            path2.lineTo(bm.U1(f36, pointF2.x, Utilities.i(f37, f38, f39)), bm.U1(pointF.y, pointF2.y, Utilities.i(f37, f38, f39)));
            if (f3 > 0.3f) {
                Path path3 = this.T;
                float f40 = pointF2.x;
                PointF pointF3 = this.W;
                float f41 = (f3 - 0.3f) / 0.7f;
                path3.lineTo(bm.U1(f40, pointF3.x, Utilities.i(f41, f38, f39)), bm.U1(pointF2.y, pointF3.y, Utilities.i(f41, f38, f39)));
            }
            canvas2.translate(this.j0, this.k0);
            canvas2.drawPath(this.T, paint5);
        } else {
            f15 = 0.3f;
            rectF2 = rectF;
            f16 = X1;
            f17 = 0.7f;
        }
        canvas2.restore();
        canvas2.save();
        float max2 = Math.max(f13, 1.0f);
        canvas2.scale(max2, max2, this.j0, this.k0);
        float max3 = Math.max(bm.O(33.5f), ((1.0f - e4) * bm.M(5.0f) * f7) + bm.U1(bm.O(4.5f), bm.M(9.0f), e4) + U12);
        float X12 = bm.X1(f7, bm.M(3.0f), bm.M(4.0f));
        float U14 = bm.U1(max3, (U12 - X12) - bm.M(4.0f), f3);
        float f42 = this.j0;
        float f43 = this.k0;
        RectF rectF5 = rectF2;
        rectF5.set(f42 - U14, f43 - U14, f42 + U14, f43 + U14);
        Paint paint6 = this.s;
        paint6.setStrokeWidth(X12);
        paint6.setAlpha((int) (bm.U1(1.0f, f15, f7) * 255.0f * f8));
        canvas2.drawCircle(this.j0, this.k0, U14, paint6);
        if ((f7 > 0.0f ? r21 : false) && (e7 > 0.0f ? r21 : false)) {
            paint6.setAlpha(255);
            rectF3 = rectF5;
            canvas2.drawArc(rectF3, -90.0f, e7 * 360.0f, false, paint6);
        } else {
            rectF3 = rectF5;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.R;
        float f44 = this.s0 ? 0.0f : 1.0f - f6;
        long j = this.a != null ? 177000L : 60000L;
        float min = Math.min((((float) currentTimeMillis) / 60000.0f) * 360.0f, 360.0f);
        float d5 = this.u0.d(this.v0);
        Paint paint7 = this.w;
        paint7.setStrokeWidth(X12);
        paint7.setAlpha((int) (Math.max(d5 * f17, 1.0f - f44) * 255.0f));
        if (d5 <= 0.0f) {
            canvas3 = canvas;
            canvas3.drawArc(rectF3, -90.0f, min, false, paint7);
        } else {
            float[] fArr = this.t0;
            nk2.a((float) ((SystemClock.elapsedRealtime() - this.w0) % 5400), fArr);
            invalidate();
            float f45 = fArr[0];
            float f46 = fArr[r21];
            float f47 = (f45 + f46) / 2.0f;
            float abs = Math.abs(f46 - f45) / 2.0f;
            if (this.v0) {
                float f48 = min / 2.0f;
                f47 = bm.U1((-90.0f) + f48, f47, d5);
                abs = bm.U1(f48, abs, d5);
            }
            float f49 = f47 - abs;
            float f50 = abs * 2.0f;
            canvas3 = canvas;
            canvas3.drawArc(rectF3, f49, f50, false, paint7);
        }
        if (this.s0) {
            invalidate();
            long j2 = currentTimeMillis / 1000;
            if (j2 != this.S / 1000) {
                ((ukb) this.a).a.K0.a(j2, r21);
            }
            if (j > 0 && currentTimeMillis >= j) {
                post(new te9(this, (byte) 0));
            }
            this.S = currentTimeMillis;
        }
        canvas3.restore();
        boolean z = this.B0;
        Paint paint8 = this.x;
        e61 e61Var3 = this.M;
        if (z) {
            float a = e61Var3.a(0.2f) * f10;
            if (a > 0.0f) {
                canvas3.save();
                canvas3.scale(a, a, this.l0, this.k0);
                canvas3.drawCircle(this.l0, this.k0, bm.M(22.0f), paint8);
                canvas3.rotate(-getRotation(), this.l0, this.k0);
                this.f.draw(canvas3);
                canvas3.restore();
            }
        }
        float a2 = e61Var3.a(0.2f) * f27 * f8;
        if (a2 > 0.0f) {
            canvas3.save();
            canvas3.scale(a2, a2, this.l0, this.k0);
            canvas3.rotate(-getRotation(), this.l0, this.k0);
            this.b.h(canvas3, null);
            canvas3.restore();
        }
        float e8 = this.Q.e(false, this.P ? 1.0f : 0.0f);
        int i6 = (e8 > 0.0f ? 1 : (e8 == 0.0f ? 0 : -1));
        Drawable drawable2 = this.e;
        Paint paint9 = this.y;
        gn gnVar2 = this.O;
        e61 e61Var4 = this.L;
        if (i6 > 0) {
            canvas3.save();
            float a3 = e61Var4.a(0.2f) * e8 * f8;
            canvas3.scale(a3, a3, this.m0, this.k0);
            canvas3.rotate(gnVar2.e(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(22.0f), paint9);
            drawable2.draw(canvas3);
            canvas3.restore();
        }
        if (e8 < 1.0f) {
            canvas3.save();
            f18 = f8;
            float y = io4.y(1.0f, e8, e61Var4.a(0.2f), f18);
            canvas3.scale(y, y, this.m0, this.k0);
            canvas3.rotate(gnVar2.e(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(22.0f), paint8);
            this.d.draw(canvas3);
            canvas3.restore();
        } else {
            f18 = f8;
        }
        if (!this.A0 || b()) {
            f19 = 0.0f;
        } else {
            float f51 = f2;
            f19 = bm.U1(bm.M(16.0f), bm.U1((Math.abs(i4) * bm.M(8.0f)) + bm.M(8.0f), bm.M(22.0f), f51), Math.max(f51, e4)) * f11 * f14 * f10;
        }
        float e9 = this.H0.e(false, (this.A0 || !this.s0) ? 0.0f : 1.0f);
        int i7 = (f19 > 0.0f ? 1 : (f19 == 0.0f ? 0 : -1));
        if (i7 > 0) {
            Paint paint10 = this.E;
            paint10.setAlpha(255);
            canvas3.drawCircle(this.z0, this.k0, f19, paint10);
            float f52 = this.z0;
            f21 = 22.0f;
            float f53 = f19;
            float i8 = Utilities.i(1.0f - ((Math.abs(i4) * f11) / 1.3f), 1.0f, 0.0f);
            float abs2 = Math.abs(U1 - f52);
            if (abs2 >= U12 + (f53 * 2.0f) || i8 >= 0.6f) {
                f20 = e9;
                i = i7;
                drawable = drawable2;
                gnVar = gnVar2;
                e61Var = e61Var4;
                f22 = f18;
                f23 = f53;
            } else {
                float f54 = U12 + f53;
                if (abs2 < f54) {
                    float f55 = U12 * U12;
                    float f56 = abs2 * abs2;
                    float f57 = f53 * f53;
                    f25 = abs2;
                    f20 = e9;
                    double acos = Math.acos(((f55 + f56) - f57) / ((U12 * 2.0f) * abs2));
                    d2 = Math.acos(((f57 + f56) - f55) / (f24 * f25));
                    d = acos;
                } else {
                    f25 = abs2;
                    f20 = e9;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                double d6 = f52 <= U1 ? 3.141592653589793d : 0.0d;
                double d7 = d;
                double acos2 = (float) Math.acos((U12 - f53) / f25);
                double d8 = acos2 - d7;
                double d9 = i8;
                double d10 = d8 * d9;
                double d11 = d6 + d7 + d10;
                double d12 = (d6 - d7) - d10;
                double d13 = ((3.141592653589793d - d2) - acos2) * d9;
                double d14 = ((d6 + 3.141592653589793d) - d2) - d13;
                double d15 = (d6 - 3.141592653589793d) + d2 + d13;
                float f58 = this.k0;
                PointF pointF4 = this.Q0;
                a(U1, f58, d11, U12, pointF4);
                float f59 = this.k0;
                PointF pointF5 = this.R0;
                a(U1, f59, d12, U12, pointF5);
                float f60 = this.k0;
                PointF pointF6 = this.S0;
                a(f52, f60, d14, f53, pointF6);
                float f61 = this.k0;
                i = i7;
                PointF pointF7 = this.T0;
                a(f52, f61, d15, f53, pointF7);
                f23 = f53;
                f22 = f18;
                drawable = drawable2;
                gnVar = gnVar2;
                e61Var = e61Var4;
                float min2 = Math.min(1.0f, (f25 * 2.0f) / f54) * Math.min(i8 * 2.4f, l4f.a(pointF4.x, pointF4.y, pointF6.x, pointF6.y) / f54);
                float f62 = U12 * min2;
                float f63 = f23 * min2;
                a(pointF4.x, pointF4.y, d11 - 1.5707963705062866d, f62, this.U0);
                a(pointF5.x, pointF5.y, d12 + 1.5707963705062866d, f62, this.V0);
                a(pointF6.x, pointF6.y, d14 + 1.5707963705062866d, f63, this.W0);
                a(pointF7.x, pointF7.y, d15 - 1.5707963705062866d, f63, this.X0);
                float f64 = f10;
                float B = j4c.B(f11, f14, f64, f);
                if (B > 0.0f) {
                    this.O0.rewind();
                    this.O0.moveTo(pointF4.x, pointF4.y);
                    Path path4 = this.O0;
                    PointF pointF8 = this.U0;
                    float f65 = pointF8.x;
                    float f66 = pointF8.y;
                    f10 = f64;
                    PointF pointF9 = this.W0;
                    path4.cubicTo(f65, f66, pointF9.x, pointF9.y, pointF6.x, pointF6.y);
                    this.O0.lineTo(pointF7.x, pointF7.y);
                    Path path5 = this.O0;
                    PointF pointF10 = this.X0;
                    float f67 = pointF10.x;
                    float f68 = pointF10.y;
                    PointF pointF11 = this.V0;
                    path5.cubicTo(f67, f68, pointF11.x, pointF11.y, pointF5.x, pointF5.y);
                    this.O0.lineTo(pointF4.x, pointF4.y);
                    paint10.setAlpha((int) (B * 255.0f));
                    canvas3.drawPath(this.O0, paint10);
                    float f69 = this.k0;
                    rectF3.set(f12, f69 - U12, f9, f69 + U12);
                    float f70 = f16;
                    canvas3.drawRoundRect(rectF3, f70, f70, paint10);
                } else {
                    f10 = f64;
                }
            }
        } else {
            f20 = e9;
            f21 = 22.0f;
            i = i7;
            drawable = drawable2;
            gnVar = gnVar2;
            e61Var = e61Var4;
            f22 = f18;
            f23 = f19;
        }
        if (i > 0 || f20 > 0.0f) {
            float a4 = e61Var3.a(0.2f) * f10 * f22;
            canvas3.save();
            this.P0.rewind();
            if (i > 0) {
                this.P0.addCircle(this.z0, this.k0, f23, Path.Direction.CW);
            }
            if (f20 > 0.0f && this.B0) {
                this.P0.addCircle(this.l0, this.k0, bm.M(f21) * f20 * a4, Path.Direction.CW);
            }
            canvas3.clipPath(this.P0);
            if (this.B0) {
                canvas3.save();
                canvas3.scale(a4, a4, this.l0, this.k0);
                canvas3.drawCircle(this.l0, this.k0, bm.M(f21), paint9);
                canvas3.rotate(-getRotation(), this.l0, this.k0);
                this.h.draw(canvas3);
                canvas3.restore();
            }
            float a5 = e61Var.a(0.2f) * f22;
            canvas3.save();
            canvas3.scale(a5, a5, this.m0, this.k0);
            canvas3.rotate(gnVar.e(false, this.N) - getRotation(), this.m0, this.k0);
            canvas3.drawCircle(this.m0, this.k0, bm.M(f21), paint9);
            drawable.draw(canvas3);
            canvas3.restore();
            canvas3.restore();
        }
        lz0 lz0Var = this.a0;
        if (lz0Var != null) {
            boolean b = b();
            boolean z2 = this.b0;
            boolean z3 = this.s0;
            if (z2 == z3 && this.c0 == b && this.d0 == this.P && this.e0 == this.p0 && this.f0 == this.v0 && this.g0 == this.B0) {
                return;
            }
            this.b0 = z3;
            this.c0 = b;
            this.d0 = this.P;
            this.e0 = this.p0;
            this.f0 = this.v0;
            this.g0 = this.B0;
            lz0Var.i();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(100.0f);
        float f = size;
        this.j0 = f / 2.0f;
        this.k0 = M / 2.0f;
        float min = Math.min(bm.M(135.0f), f * 0.35f);
        float f2 = this.j0;
        this.l0 = f2 - min;
        float f3 = f2 + min;
        this.m0 = f3;
        float f4 = this.k0;
        float M2 = bm.M(14.0f);
        this.d.setBounds((int) (f3 - M2), (int) (f4 - M2), (int) (f3 + M2), (int) (f4 + M2));
        float f5 = this.m0;
        float f6 = this.k0;
        float M3 = bm.M(14.0f);
        this.e.setBounds((int) (f5 - M3), (int) (f6 - M3), (int) (f5 + M3), (int) (f6 + M3));
        f(this.f, this.l0, this.k0);
        f(this.h, this.l0, this.k0);
        f(this.n, this.l0, this.k0);
        this.b.i0(this.l0 - bm.M(20.0f), this.k0 - bm.M(20.0f), bm.M(40.0f), bm.M(40.0f));
        Matrix matrix = this.I;
        matrix.reset();
        matrix.postTranslate(this.j0, this.k0);
        this.J.setLocalMatrix(matrix);
        setMeasuredDimension(size, M);
        lz0 lz0Var = this.a0;
        if (lz0Var != null) {
            lz0Var.i();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(ue9 ue9Var) {
        this.a = ue9Var;
    }

    public void setDual(boolean z) {
        if (z != this.P) {
            this.P = z;
            invalidate();
        }
    }

    @Override
    public void setInvert(float f) {
        this.s.setColor(hp2.f(f, -1, -16777216));
        this.x.setColor(hp2.f(f, 1677721600, 369098752));
        this.F.setColor(hp2.f(f, 1493172223, 285212671));
        this.G.setColor(hp2.f(f, 402653184, 805306368));
        int f2 = hp2.f(f, -1, -16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.d.setColorFilter(new PorterDuffColorFilter(f2, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(hp2.f(f, -1, -16777216), mode));
    }
}
