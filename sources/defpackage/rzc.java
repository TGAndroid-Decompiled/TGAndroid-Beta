package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.os.SystemClock;
import org.telegram.ui.Components.l;
public final class rzc {
    public static final float[] Z = {0.12f, 0.27f, 0.44f, 0.6f};
    public static final float[] a0 = {90.0f, 54.0f, 18.0f, -18.0f, -54.0f, -90.0f};
    public static final float[] b0 = {270.0f, 90.0f, 54.0f, 18.0f, -18.0f, -54.0f};
    public static final float[] c0 = {90.0f, 65.5f, 29.5f, -6.5f, -42.5f, -78.5f};
    public static final float[] d0 = {270.0f, 78.5f, 42.5f, 6.5f, -29.5f, -65.5f};
    public static final float[] e0 = {1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    public static final i83 f0 = new i83(0.25d, 0.8d, 0.3d, 1.0d);
    public static final i83 g0 = new i83(0.4d, 0.0d, 0.25d, 1.0d);
    public static final i83 h0 = new i83(0.0d, 0.0d, 0.58d, 1.0d);
    public static final i83 i0 = new i83(0.42d, 0.0d, 1.0d, 1.0d);
    public static final i83 j0 = new i83(0.42d, 0.0d, 0.58d, 1.0d);
    public static final int[] k0 = {-26066, -15811, -41381, -20434, -34258, -38274};
    public static final float[] l0 = {1.0f, 0.72f, 0.88f, 0.66f, 1.06f, 0.78f};
    public int A;
    public int B;
    public long C;
    public short D;
    public i83 E;
    public float F;
    public float G;
    public boolean H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    private final Path L;
    private final Path M;
    public final Matrix N;
    public final RectF O;
    public final RectF P;
    public float Q;
    public float R;
    public boolean S;
    public long T;
    public long U;
    public float V;
    public float W;
    private final Path X;
    public final Paint Y;
    public final l a;
    public dt1 b;
    public final RuntimeShader c;
    public final RuntimeShader d;
    public final Paint e;
    public final Paint f;
    public float g;
    public float h;
    public float i;
    public float j;
    public double k;
    public double l;
    public long m;
    public boolean n;
    public final double[] o;
    public final double[] p;
    public final float[] q;
    public float r;
    public final qzc s;
    public final qzc[] t;
    public final qzc[] u;
    public final qzc[] v;
    public final qzc w;
    public final qzc x;
    public long y;
    public float z;

    public rzc(l lVar) {
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        this.j = 1.0f;
        this.o = new double[]{-1.0d, -1.0d};
        this.p = new double[]{-1.0d, -1.0d};
        this.q = new float[]{0.0f, 0.0f};
        this.s = new Object();
        this.t = new qzc[6];
        this.u = new qzc[6];
        this.v = new qzc[6];
        this.w = new Object();
        this.x = new Object();
        this.B = 0;
        this.E = i83.j;
        this.F = 1.0f;
        this.I = new Paint(1);
        this.J = new Paint(1);
        this.K = new Paint(1);
        this.L = new Path();
        this.M = new Path();
        this.N = new Matrix();
        this.O = new RectF();
        this.P = new RectF();
        this.X = new Path();
        this.Y = new Paint(1);
        this.a = lVar;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                gc.c();
                RuntimeShader g = gc.g();
                this.c = g;
                gc.c();
                RuntimeShader h = gc.h();
                this.d = h;
                paint.setShader(g);
                paint2.setShader(h);
            } catch (Throwable th) {
                pj4.g(th, true);
                this.c = null;
                this.d = null;
            }
        }
        this.I.setStyle(Paint.Style.STROKE);
        this.I.setStrokeCap(Paint.Cap.ROUND);
        this.J.setStyle(Paint.Style.FILL);
        for (int i = 0; i < 6; i++) {
            qzc[] qzcVarArr = this.t;
            ?? obj = new Object();
            obj.b(f(c0[i], i));
            qzcVarArr[i] = obj;
            qzc[] qzcVarArr2 = this.u;
            ?? obj2 = new Object();
            obj2.b(f(d0[i], i));
            qzcVarArr2[i] = obj2;
            qzc[] qzcVarArr3 = this.v;
            ?? obj3 = new Object();
            obj3.b(e0[i]);
            qzcVarArr3[i] = obj3;
        }
        this.w.b(10.26f);
        this.x.b(10.26f);
        this.M.set(qhf.d("M36.9307434,21.1292114 C35.7464172,21.1292114 34.5409424,21.5521851 33.0182373,22.5884705 L29.2326233,25.2320557 C28.1540405,25.9511108 27.6041748,26.7336121 27.6041748,27.6218567 C27.6041748,28.7850342 28.4712708,29.6521301 29.6344482,29.6521301 C30.24776,29.6521301 30.7764771,29.461792 31.6858704,28.8696289 L34.5832397,26.8182068 L34.7101318,26.8182068 L34.7101318,47.3747253 C34.7101318,49.2992554 35.7464172,50.4412842 37.5229065,50.4412842 C39.3205444,50.4412842 40.3568298,49.3204041 40.3568298,47.3747253 L40.3568298,24.6821899 C40.3568298,22.5461731 38.9821655,21.1292114 36.9307434,21.1292114 Z"));
        Matrix matrix = this.N;
        matrix.setTranslate(-36.0f, -36.0f);
        matrix.postScale(0.33333334f, 0.33333334f);
        this.M.transform(matrix);
    }

    public static float f(float f, int i) {
        float f2 = a0[i];
        return (f - f2) / (b0[i] - f2);
    }

    public static void k(double[] dArr, float[] fArr, double d, float f) {
        char c;
        char c2 = 1;
        if (dArr[0] < 0.0d) {
            c = 0;
        } else if (dArr[1] < 0.0d) {
            c = 1;
        } else {
            c = 65535;
        }
        if (c < 0) {
            dArr[0] = dArr[1];
            if (fArr != null) {
                fArr[0] = fArr[1];
            }
        } else {
            c2 = c;
        }
        dArr[c2] = d;
        if (fArr != null) {
            fArr[c2] = f;
        }
    }

    public final boolean a() {
        double[] dArr = this.o;
        if (dArr[0] < 0.0d && dArr[1] < 0.0d) {
            double[] dArr2 = this.p;
            if (dArr2[0] < 0.0d && dArr2[1] < 0.0d && !b()) {
                return false;
            }
        }
        return true;
    }

    public final boolean b() {
        if (this.U != 0 && SystemClock.uptimeMillis() - this.U < 380) {
            return true;
        }
        return false;
    }

    public final void c(android.graphics.Canvas r41, android.graphics.RectF r42, int r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rzc.c(android.graphics.Canvas, android.graphics.RectF, int):void");
    }

    public final void d(Canvas canvas, float f, float f2) {
        RectF rectF;
        l lVar;
        float f3;
        char c;
        float f4;
        char c2;
        float f5;
        float f6;
        boolean z = this.S;
        l lVar2 = this.a;
        RectF rectF2 = this.P;
        if (z && b()) {
            float centerX = rectF2.centerX() + f;
            float centerY = rectF2.centerY() + f2;
            float f7 = this.Q;
            float f8 = this.R;
            if (b()) {
                float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.U)) / 380.0f;
                float interpolation = i83.h.getInterpolation(uptimeMillis);
                float f9 = 1.0f - (uptimeMillis * uptimeMillis);
                int i = 0;
                while (i < 6) {
                    double radians = Math.toRadians((i * 60) - 75);
                    float A = cyb.A(interpolation, 0.34f, 0.42f, f7);
                    float f10 = centerX;
                    float cos = (((float) Math.cos(radians)) * A) + f10;
                    float sin = (((float) Math.sin(radians)) * A) + centerY;
                    RectF rectF3 = rectF2;
                    float B = cyb.B(uptimeMillis, 0.4f, 1.0f, 0.07f * f7) * l0[i];
                    l lVar3 = lVar2;
                    int f11 = lq2.f(Math.min(1.0f, uptimeMillis * 1.6f), -8070, k0[i]);
                    Paint paint = this.Y;
                    paint.setColor(f11);
                    float f12 = f8 * 255.0f * f9;
                    paint.setAlpha((int) f12);
                    e(canvas, cos, sin, B);
                    paint.setColor(-2084);
                    paint.setAlpha((int) ((1.0f - uptimeMillis) * f12));
                    e(canvas, cos, sin, B * 0.45f);
                    i++;
                    centerX = f10;
                    rectF2 = rectF3;
                    lVar2 = lVar3;
                }
            }
            rectF = rectF2;
            lVar = lVar2;
            f3 = 255.0f;
            c = 0;
            lVar.invalidate();
        } else {
            rectF = rectF2;
            lVar = lVar2;
            f3 = 255.0f;
            c = 0;
        }
        if (this.S && this.c != null && canvas.isHardwareAccelerated() && a()) {
            float f13 = this.Q;
            float f14 = f13 / 52.0f;
            float f15 = f13 / 2.0f;
            float centerX2 = ((rectF.centerX() + f) - f15) - (1.3f * f13);
            float centerY2 = ((rectF.centerY() + f2) - f15) - (2.4f * f13);
            float f16 = 3.6f * f13;
            float f17 = f13 * 3.9f;
            this.d.setFloatUniform("uSize", 187.2f, 202.8f);
            this.d.setFloatUniform("uCenter", 93.6f, 150.8f);
            this.d.setFloatUniform("uRadius", 26.0f);
            this.d.setFloatUniform("uSeed", 3.1f);
            RuntimeShader runtimeShader = this.d;
            double[] dArr = this.o;
            double d = dArr[c];
            float f18 = -1.0f;
            if (d >= 0.0d) {
                f4 = (float) (this.l - d);
            } else {
                f4 = -1.0f;
            }
            double d2 = dArr[1];
            if (d2 >= 0.0d) {
                c2 = 1;
                f5 = (float) (this.l - d2);
            } else {
                c2 = 1;
                f5 = -1.0f;
            }
            runtimeShader.setFloatUniform("uSparks", f4, f5);
            RuntimeShader runtimeShader2 = this.d;
            double[] dArr2 = this.p;
            double d3 = dArr2[c];
            if (d3 >= 0.0d) {
                f6 = (float) (this.l - d3);
            } else {
                f6 = -1.0f;
            }
            double d4 = dArr2[c2];
            if (d4 >= 0.0d) {
                f18 = (float) (this.l - d4);
            }
            runtimeShader2.setFloatUniform("uSmoke", f6, f18);
            RuntimeShader runtimeShader3 = this.d;
            float[] fArr = this.q;
            runtimeShader3.setFloatUniform("uAmount", fArr[c], fArr[c2]);
            this.d.setFloatUniform("uOrigin", centerX2, centerY2);
            this.d.setFloatUniform("uPt", f14);
            Paint paint2 = this.f;
            paint2.setAlpha((int) (this.R * f3));
            canvas.drawRect(centerX2, centerY2, centerX2 + f16, f17 + centerY2, paint2);
            lVar.invalidate();
        }
    }

    public final void e(Canvas canvas, float f, float f2, float f3) {
        float f4 = 0.28f * f3;
        this.X.rewind();
        float f5 = f2 - f3;
        this.X.moveTo(f, f5);
        float f6 = f + f4;
        float f7 = f2 - f4;
        this.X.quadTo(f6, f7, f + f3, f2);
        float f8 = f2 + f4;
        this.X.quadTo(f6, f8, f, f2 + f3);
        float f9 = f - f4;
        this.X.quadTo(f9, f8, f - f3, f2);
        this.X.quadTo(f9, f7, f, f5);
        this.X.close();
        canvas.drawPath(this.X, this.Y);
    }

    public final void g(int i, long j, long j2, i83 i83Var) {
        this.A = h(j);
        this.B = i;
        this.C = j;
        this.D = (int) j2;
        this.E = i83Var;
    }

    public final int h(long j) {
        long j2 = this.D;
        if (j2 > 0) {
            long j3 = j - this.C;
            if (j3 < j2) {
                return lq2.f(this.E.getInterpolation(((float) j3) / ((float) j2)), this.A, this.B);
            }
        }
        this.D = (short) 0;
        return this.B;
    }

    public final boolean i() {
        if (this.g > 0.5f) {
            return true;
        }
        return false;
    }

    public final void j(int i, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.h = f;
        this.g = f;
        this.i = 0.0f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        this.j = f2;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        this.s.b(f3);
        double[] dArr = this.p;
        dArr[1] = -1.0d;
        dArr[0] = -1.0d;
        double[] dArr2 = this.o;
        dArr2[1] = -1.0d;
        dArr2[0] = -1.0d;
        this.n = z;
        for (int i2 = 0; i2 < 6; i2++) {
            qzc qzcVar = this.t[i2];
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = f(c0[i2], i2);
            }
            qzcVar.b(f4);
            qzc qzcVar2 = this.u[i2];
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = f(d0[i2], i2);
            }
            qzcVar2.b(f5);
            qzc qzcVar3 = this.v[i2];
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = e0[i2];
            }
            qzcVar3.b(f6);
        }
        float f8 = 10.26f;
        if (!z) {
            f7 = 10.26f;
        }
        this.w.b(f7);
        if (z) {
            f8 = 11.0f;
        }
        this.x.b(f8);
        if (z) {
            i = -1;
        }
        this.B = i;
        this.A = i;
        this.D = (short) 0;
        this.y = 0L;
    }

    public final void l(int i, boolean z) {
        float f;
        float f2;
        long j;
        i83 i83Var;
        boolean z2;
        float f3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (f != this.g) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            if (z) {
                j = 300;
                i83Var = h0;
            } else {
                j = 500;
                i83Var = j0;
            }
            this.s.c(uptimeMillis, f2, 0L, j, i83Var);
            RuntimeShader runtimeShader = this.c;
            l lVar = this.a;
            if (runtimeShader != null) {
                if (this.h < 0.002f && Math.abs(this.i) < 0.01f && this.g == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.g = f;
                double d = this.i;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = -1.0f;
                }
                this.i = (float) ((f3 * 2.0d) + d);
                if (z && z2) {
                    this.k = 0.0d;
                    this.j = 0.0f;
                }
                if (!z) {
                    float f4 = this.h;
                    if (f4 > 0.2f) {
                        float min = Math.min(Math.max((f4 - 0.2f) / 0.7f, 0.0f), 1.0f);
                        k(this.p, this.q, this.l, cyb.B(min, 2.0f, 3.0f, min * min));
                    }
                }
                if (z) {
                    g(-1, uptimeMillis, 200L, h0);
                } else if (!this.n) {
                    g(i, uptimeMillis, 250L, j0);
                }
                this.m = 0L;
                lVar.invalidate();
                dt1 dt1Var = this.b;
                if (dt1Var != null) {
                    dt1Var.invalidate();
                    return;
                }
                return;
            }
            this.g = f;
            this.h = f;
            m(i, uptimeMillis, z);
            lVar.invalidate();
            dt1 dt1Var2 = this.b;
            if (dt1Var2 != null) {
                dt1Var2.invalidate();
            }
        }
    }

    public final void m(int i, long j, boolean z) {
        float f;
        long j2;
        long j3;
        float f2;
        long j4;
        long j5;
        float f3;
        int i2;
        int i3;
        float f4;
        this.n = z;
        int i4 = 0;
        while (true) {
            f = 0.0f;
            if (i4 >= 6) {
                break;
            }
            if (z) {
                i3 = 0;
                i2 = i4;
            } else {
                i2 = 5 - i4;
                i3 = 160;
            }
            long j6 = (i2 * 30) + i3;
            qzc qzcVar = this.t[i4];
            if (!z) {
                f = f(c0[i4], i4);
            }
            float f5 = f;
            i83 i83Var = f0;
            qzcVar.c(j, f5, j6, 220L, i83Var);
            qzc qzcVar2 = this.u[i4];
            float f6 = 1.0f;
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = f(d0[i4], i4);
            }
            qzcVar2.c(j, f4, j6, 220L, i83Var);
            qzc qzcVar3 = this.v[i4];
            if (!z) {
                f6 = e0[i4];
            }
            qzcVar3.c(j, f6, j6, 220L, i83Var);
            i4++;
        }
        float f7 = 10.26f;
        if (z) {
            f2 = 0.0f;
            j2 = 340;
            j3 = 50;
        } else {
            j2 = 300;
            j3 = 0;
            f2 = 10.26f;
        }
        qzc qzcVar4 = this.w;
        i83 i83Var2 = g0;
        qzcVar4.c(j, f2, j3, j2, i83Var2);
        if (z) {
            f7 = 11.0f;
            j4 = 340;
            j5 = 50;
        } else {
            j4 = 300;
            j5 = 0;
        }
        this.x.c(j, f7, j5, j4, i83Var2);
        this.y = j;
        if (z) {
            f3 = 0.2f;
        } else {
            f3 = 0.15f;
        }
        this.z = f3;
        this.T = j;
        this.V = n(j);
        if (z) {
            f = 30.0f;
        }
        this.W = f;
        if (z) {
            this.U = j;
            if (this.B != -1) {
                g(-1, j, 200L, h0);
                return;
            }
            return;
        }
        g(i, j, 420L, i0);
    }

    public final float n(long j) {
        long j2 = this.T;
        if (j2 == 0) {
            return this.W;
        }
        float min = Math.min(1.0f, ((float) (j - j2)) / 360.0f);
        float f = this.V;
        return (i83.k.getInterpolation(min) * (this.W - f)) + f;
    }
}
