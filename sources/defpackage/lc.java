package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Random;
public final class lc {
    public float[] D;
    public float[] E;
    public float[] F;
    public int G;
    public long I;
    public final ey1 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final um e;
    public final um f;
    public long g;
    public LinearGradient r;
    public SweepGradient s;
    public int u;
    public final Paint h = new Paint(1);
    private final Path i = new Path();
    public final Paint j = new Paint(1);
    public final Paint k = new Paint(1);
    public final Paint l = new Paint(1);
    public final Paint m = new Paint(1);
    public final Paint n = new Paint(1);
    private final Path o = new Path();
    public final RectF p = new RectF();
    public final Matrix q = new Matrix();
    public float t = -1.0f;
    public final float[] v = new float[3];
    public final float[] w = new float[3];
    public final float[] x = new float[3];
    public final float[] y = new float[3];
    public final long[] z = new long[3];
    public final int[] A = new int[3];
    public final boolean[] B = new boolean[3];
    public final Random C = new Random(5905022);
    public float H = -1.0f;
    public float J = Float.NaN;
    public float K = Float.NaN;
    public final float[] L = new float[5];
    public final float[] M = new float[5];
    public final float[] N = new float[5];
    public final float[] O = new float[5];
    public final float[] P = new float[5];
    public final ArrayList Q = new ArrayList();

    public lc(ey1 ey1Var) {
        this.a = ey1Var;
        Random random = new Random(31249L);
        float[] fArr = {-1.0f, 1.0f, -0.6f, 0.7f, -0.85f};
        for (int i = 0; i < 5; i++) {
            this.L[i] = random.nextFloat() * 2.0f;
            this.M[i] = op8.e(random, 0.55f, 0.75f);
            this.N[i] = fArr[i] * pl.M(random.nextInt(5) + 9);
            this.O[i] = pl.M((random.nextFloat() * 1.4f) + 1.6f);
            this.P[i] = pl.M(random.nextInt(6) + 6);
        }
        this.e = new um(ey1Var, 0L, 420L, k63.h);
        this.f = new um(ey1Var, 0L, 360L, k63.g);
        this.i.moveTo(0.0f, -1.0f);
        this.i.quadTo(0.2f, -0.2f, 1.0f, 0.0f);
        this.i.quadTo(0.2f, 0.2f, 0.0f, 1.0f);
        this.i.quadTo(-0.2f, 0.2f, -1.0f, 0.0f);
        this.i.quadTo(-0.2f, -0.2f, 0.0f, -1.0f);
        this.i.close();
        Paint paint = this.k;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.k;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.m.setStyle(style);
        this.m.setStrokeCap(cap);
    }

    public final void a(float f, int i) {
        if (this.t == f && this.u == i) {
            return;
        }
        this.t = f;
        this.u = i;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f * 2.2f, 0.0f, new int[]{16777215, 16777215, 956301311, 16777215, 16777215}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.REPEAT);
        this.r = linearGradient;
        this.j.setShader(linearGradient);
        SweepGradient sweepGradient = new SweepGradient(0.0f, 0.0f, new int[]{9497855, 9497855, -1935871745, -421988097, -1}, new float[]{0.0f, 0.55f, 0.8f, 0.95f, 1.0f});
        this.s = sweepGradient;
        this.k.setShader(sweepGradient);
        int f2 = mo2.f(0.55f, i, -6297345) & 16777215;
        this.n.setShader(new RadialGradient(0.0f, 0.0f, f + pl.M(4.0f), new int[]{f2, Integer.MIN_VALUE | f2, f2}, new float[]{(f - pl.M(1.0f)) / (pl.M(4.0f) + f), (pl.M(0.5f) + f) / (f + pl.M(4.0f)), 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void b(android.graphics.Canvas r56, android.graphics.RectF r57, int r58, int r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc.b(android.graphics.Canvas, android.graphics.RectF, int, int):void");
    }

    public final void c(Canvas canvas, RectF rectF, int i) {
        float f;
        float f2;
        float f3;
        float d = this.f.d(this.c);
        if (d <= 0.003f) {
            return;
        }
        float height = rectF.height() / 2.0f;
        a(height, i);
        float f4 = f();
        canvas.save();
        this.o.rewind();
        this.o.addCircle(rectF.centerX(), rectF.centerY(), height, Path.Direction.CW);
        canvas.clipPath(this.o);
        canvas.translate(rectF.centerX(), rectF.centerY());
        Matrix matrix = this.q;
        matrix.reset();
        float f5 = -height;
        float f6 = 1.0f;
        matrix.setTranslate((((f4 / 1.25f) % 1.0f) * 2.2f * height) + (1.1f * f5), 0.0f);
        matrix.postRotate(-32.0f);
        this.r.setLocalMatrix(matrix);
        float f7 = 255.0f;
        Paint paint = this.j;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(f5, f5, height, height, paint);
        int i2 = 0;
        while (i2 < 5) {
            float f8 = (this.L[i2] + f4) / this.M[i2];
            int floor = (int) Math.floor(f8);
            float f9 = f8 - floor;
            float f10 = ((((104729 * i2) + (floor * 7919)) & 1023) / 1023.0f) - 0.5f;
            float M = (pl.M(3.0f) * f10) + this.N[i2];
            float x = a10.x(f9, height, 2.1f, 1.05f * f5);
            float f11 = (x * (-0.848f)) - (M * 0.53f);
            float f12 = (M * (-0.848f)) + (x * 0.53f);
            float sin = ((float) Math.sin(f9 * 3.141592653589793d)) * d * 0.5f;
            if (sin <= 0.01f) {
                f = d;
                f2 = f6;
                f3 = f7;
            } else {
                float f13 = zzb.f(f10, 0.3f, f6, this.O[i2]);
                float f14 = this.P[i2];
                int i3 = 0;
                while (i3 < 4) {
                    float f15 = i3 / 4.0f;
                    int i4 = i3 + 1;
                    float f16 = i4 / 4.0f;
                    float f17 = f6;
                    float f18 = f17 - f15;
                    float f19 = f7;
                    float max = Math.max(pl.M(0.5f), f13 * 0.55f * f18);
                    Paint paint2 = this.m;
                    paint2.setStrokeWidth(max);
                    paint2.setColor(Color.argb((int) (sin * f19 * 0.55f * f18 * f18), 255, 255, 255));
                    float f20 = f14 * (-0.848f);
                    float f21 = f14 * 0.53f;
                    float f22 = f12 - (f21 * f16);
                    canvas.drawLine(f11 - (f20 * f15), f12 - (f15 * f21), f11 - (f20 * f16), f22, paint2);
                    f13 = f13;
                    i3 = i4;
                    f11 = f11;
                    f12 = f12;
                    d = d;
                    f6 = f17;
                    f7 = f19;
                }
                float f23 = f12;
                f = d;
                f2 = f6;
                f3 = f7;
                float f24 = f13;
                Paint paint3 = this.h;
                paint3.setColor(-1);
                paint3.setAlpha((int) (sin * f3));
                canvas.save();
                canvas.translate(f11, f23);
                canvas.rotate(f9 * 30.0f);
                canvas.scale(f24, f24);
                canvas.drawPath(this.i, paint3);
                canvas.restore();
            }
            i2++;
            f6 = f2;
            f7 = f3;
            d = f;
        }
        canvas.restore();
    }

    public final void d() {
        this.a.invalidate();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                ((View) arrayList.get(i)).invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    public final void e(boolean z) {
        long j;
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (z) {
            this.g = SystemClock.uptimeMillis();
        }
        if (z) {
            j = 300;
        } else {
            j = 560;
        }
        this.f.g = j;
        d();
    }

    public final float f() {
        return ((float) (SystemClock.uptimeMillis() - this.g)) / 1000.0f;
    }
}
