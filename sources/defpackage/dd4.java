package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
public final class dd4 extends View {
    public boolean a;
    public boolean b;
    public long c;
    public long d;
    public final rxb e;
    public final Paint f;
    public final Paint h;
    public final RectF n;
    private final Path r;
    public long s;
    public float w;
    public static final f73 x = new f73(0.4d, 0.0d, 0.2d, 1.0d);
    public static final float[] y = {69.1f, 53.9f, 89.5f, 41.6f};
    public static final float[] E = {35.0f, 74.4f, 123.7f, 21.1f};

    public dd4(rxb rxbVar, Context context, boolean z) {
        super(context);
        this.d = -1L;
        this.f = new Paint(1);
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new Path();
        this.s = SystemClock.uptimeMillis();
        this.w = 1.0f;
        this.a = z;
        this.e = rxbVar;
        setLayoutParams(new ViewGroup.LayoutParams(bm.M(143.0f), bm.M(86.0f)));
        setImportantForAccessibility(2);
    }

    public static float c(float f, float f2, float f3) {
        return go4.z(f2, f, f3, f);
    }

    public static float d(float f) {
        return bm.O(f * 0.9f);
    }

    public static float e(float f, float f2, float f3) {
        return zu2.g(f, f2, f3, 1.0f, 0.0f);
    }

    public final void a(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f > 0.0f && f4 > 0.0f && f5 > 0.0f) {
            int p1 = vxb.p1(f, i);
            Paint paint = this.f;
            paint.setColor(p1);
            float d = d(f2);
            float d2 = d(f3);
            float d3 = d(f2 + f4);
            float d4 = d(f3 + f5);
            RectF rectF = this.n;
            rectF.set(d, d2, d3, d4);
            canvas.drawRoundRect(rectF, d(f6), d(f6), paint);
        }
    }

    public final void b(Canvas canvas, boolean z, long j, long j2) {
        boolean z2;
        boolean z3;
        float f;
        float e;
        float f2;
        float f3;
        boolean z4;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float[] fArr;
        float f8;
        int i2;
        float f9;
        dd4 dd4Var = this;
        Canvas canvas2 = canvas;
        float f10 = (float) ((j2 - j) % 3200);
        if (f10 < 1500.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == z) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            f = f10;
        } else {
            f = f10 - 1500.0f;
        }
        float f11 = f + 567.0f;
        float f12 = f10 - 1500.0f;
        int u0 = vxb.u0(vxb.xi, dd4Var.e);
        RectF rectF = dd4Var.n;
        rectF.set(0.0f, 0.0f, dd4Var.getWidth(), dd4Var.getHeight());
        float f13 = dd4Var.w;
        if (z2) {
            e = e(f11, 1033.0f, 633.0f);
        } else {
            e = e(f12, 440.0f, 250.0f);
        }
        float interpolation = x.getInterpolation(e);
        if (z3) {
            f2 = interpolation;
        } else {
            f2 = 1.0f - interpolation;
        }
        canvas2.save();
        dd4Var.r.rewind();
        dd4Var.r.addRoundRect(rectF, d(18.0f), d(18.0f), Path.Direction.CW);
        canvas2.clipPath(dd4Var.r);
        if (f13 > 0.0f) {
            float f14 = f2 * 60.0f;
            float f15 = (1.0f - f2) * f13;
            i = u0;
            float f16 = f15 * 0.47f;
            float f17 = f2;
            f4 = 0.0f;
            f5 = interpolation;
            dd4Var.a(canvas2, i, f16, 9.7f, 10.3f - f14, 7.3f, 7.3f, 3.65f);
            float f18 = f15 * 0.35f;
            a(canvas, i, f18, 19.7f, 12.0f - f14, 34.3f, 4.3f, 2.15f);
            float f19 = f15 * 0.2f;
            a(canvas, i, f19, 10.0f, 20.0f - f14, 107.3f, 3.3f, 1.65f);
            a(canvas, i, f19, 10.0f, 26.0f - f14, 83.7f, 3.3f, 1.65f);
            f3 = 1.0f;
            a(canvas, i, f15 * 0.275f, 127.3f, 10.0f - f14, 22.0f, 22.0f, 5.3f);
            float f20 = f15 * 0.153f;
            a(canvas, i, f20, 10.0f, 35.0f - f14, 139.0f, 0.5f, 0.0f);
            a(canvas, i, f20, 10.0f, f14 + 62.7f, 139.0f, 0.5f, 0.0f);
            a(canvas, i, f16, 9.7f, f14 + 66.0f, 7.3f, 7.3f, 3.65f);
            a(canvas, i, f18, 19.7f, f14 + 67.7f, 40.3f, 4.3f, 2.15f);
            a(canvas, i, f19, 10.0f, f14 + 75.7f, 129.3f, 3.7f, 1.85f);
            a(canvas, i, f19, 10.0f, f14 + 81.7f, 99.7f, 3.3f, 1.65f);
            float c = c(7.3f, 14.3f, f17);
            a(canvas, i, f13 * 0.47f, 9.7f, c(38.0f, 7.7f, f17), c, c, c / 2.0f);
            float c2 = c(4.3f, 5.3f, f17);
            a(canvas, i, f13 * 0.35f, c(19.7f, 29.7f, f17), c(39.7f, 10.7f, f17), c(34.3f, 46.0f, f17), c2, c2 / 2.0f);
            float c3 = c(3.7f, 4.7f, f17);
            float f21 = f13 * 0.2f;
            float f22 = c3 / 2.0f;
            z4 = z2;
            a(canvas, i, f21, c(10.0f, 30.0f, f17), c(47.7f, 21.0f, f17), c(107.7f, 117.3f, f17), c3, f22);
            a(canvas, i, f21, c(10.0f, 30.0f, f17), c(53.7f, 28.7f, f17), c(83.7f, 111.3f, f17), c3, f22);
            a(canvas, i, f21 * f17, c(10.0f, 30.0f, f17), c(53.7f, 36.7f, f17), c(83.7f, 79.7f, f17), c3, f22);
            dd4Var = this;
            canvas2 = canvas;
            dd4Var.a(canvas2, i, f13 * 0.275f, c(127.3f, 29.7f, f17), c(37.7f, 46.7f, f17), c(22.0f, 100.0f, f17), c(22.0f, 41.0f, f17), c(5.3f, 7.3f, f17));
        } else {
            f3 = 1.0f;
            z4 = z2;
            f4 = 0.0f;
            f5 = interpolation;
            i = u0;
        }
        canvas2.restore();
        float interpolation2 = f73.g.getInterpolation(e(f11, 567.0f, 200.0f));
        float e2 = e(f11, 600.0f, 400.0f);
        float e3 = e(f11, 1733.0f, 150.0f);
        float e4 = f3 - e(f11, 1733.0f, 233.0f);
        if (z4 && interpolation2 > f4 && e3 < f3) {
            float[] fArr2 = E;
            float[] fArr3 = y;
            if (!z3) {
                fArr3 = fArr2;
                fArr2 = fArr3;
            }
            int i3 = 0;
            while (i3 < 2) {
                int i4 = i3 << 1;
                float f23 = fArr3[i4];
                int i5 = i4 + 1;
                float f24 = fArr3[i5];
                float c4 = c(f23, fArr2[i4], f5);
                float c5 = c(f24, fArr2[i5], f5);
                float f25 = e4;
                float[] fArr4 = fArr2;
                float f26 = interpolation2;
                float f27 = c4c.f(e3, 0.15f, f3, c(6.7f, 9.6f, interpolation2));
                int i6 = (e2 > f4 ? 1 : (e2 == f4 ? 0 : -1));
                Paint paint = dd4Var.f;
                if (i6 > 0 && e2 < f3) {
                    paint.setColor(vxb.p1(dd4Var.w * (f3 - e2) * 0.22f, i));
                    f6 = e3;
                    f7 = f27;
                    fArr = fArr3;
                    canvas2.drawCircle(d(c4), d(c5), d(c(1.2f, 1.65f, e2) * 9.6f), paint);
                } else {
                    f6 = e3;
                    f7 = f27;
                    fArr = fArr3;
                }
                float f28 = (1.0f - f6) * f26 * dd4Var.w;
                if (f28 <= f4) {
                    f8 = e2;
                    i2 = i3;
                    f3 = 1.0f;
                } else {
                    float f29 = c4 - f23;
                    f8 = e2;
                    float f30 = c5 - f24;
                    float hypot = (float) Math.hypot(f29, f30);
                    f3 = 1.0f;
                    rectF.set(d((Math.min(f23, c4) - f7) - 1.0f), d((Math.min(f24, c5) - f7) - 1.0f), d(Math.max(f23, c4) + f7 + 1.0f), d(Math.max(f24, c5) + f7 + 1.0f));
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF, Math.round(f28 * 255.0f));
                    if (hypot > 0.5f && f25 > f4) {
                        float f31 = f29 / hypot;
                        float f32 = f30 / hypot;
                        float f33 = hypot + f23;
                        LinearGradient linearGradient = new LinearGradient(d(f23), d(f24), d(f33), d(f24), vxb.p1(f4, i), vxb.p1(f25 * 0.45f, i), Shader.TileMode.CLAMP);
                        Paint paint2 = dd4Var.h;
                        paint2.setShader(linearGradient);
                        canvas2.save();
                        i2 = i3;
                        f9 = c4;
                        canvas2.rotate((float) Math.toDegrees(Math.atan2(f32, f31)), d(f23), d(f24));
                        rectF.set(d(f23), d(f24 - f7), d(f33), d(f24 + f7));
                        canvas2.drawRoundRect(rectF, d(f7), d(f7), paint2);
                        canvas2.restore();
                    } else {
                        i2 = i3;
                        f9 = c4;
                    }
                    paint.setColor(i);
                    canvas2.drawCircle(d(f9), d(c5), d(f7), paint);
                    canvas2.restoreToCount(saveLayerAlpha);
                }
                i3 = i2 + 1;
                e4 = f25;
                fArr2 = fArr4;
                e2 = f8;
                interpolation2 = f26;
                e3 = f6;
                fArr3 = fArr;
                f4 = 0.0f;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        dd4 dd4Var;
        Canvas canvas2;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.d;
        if (j < 0) {
            min = 1.0f;
        } else {
            min = Math.min(1.0f, ((float) (uptimeMillis - j)) / 250.0f);
        }
        if (min >= 1.0f) {
            this.d = -1L;
        }
        int u0 = vxb.u0(vxb.xi, this.e);
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        int p1 = vxb.p1(0.106f, u0);
        Paint paint = this.f;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, d(18.0f), d(18.0f), paint);
        if (min < 1.0f) {
            this.w = 1.0f - min;
            dd4Var = this;
            canvas2 = canvas;
            dd4Var.b(canvas2, this.b, this.c, uptimeMillis);
        } else {
            dd4Var = this;
            canvas2 = canvas;
        }
        dd4Var.w = min;
        dd4Var.b(canvas2, dd4Var.a, dd4Var.s, uptimeMillis);
        dd4Var.w = 1.0f;
        dd4Var.invalidate();
    }
}
