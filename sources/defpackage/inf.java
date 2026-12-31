package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import java.util.Random;
public final class inf {
    public final Bitmap a;
    public final RectF b;
    public final float c;
    public final float d;
    public final long e;
    public final float f;
    public final int g;
    public final float h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[] l;
    public final float[] m;
    public final float[] n;
    public final float[] o;
    public final int[] p;
    public final Paint q;
    public final Paint r;
    public float[] s;
    public float[] t;
    public int[] u;
    public final float[] v;
    public final float[] w;
    public final float[] x;
    public final float[] y;
    public final boolean[] z;

    public inf(Bitmap bitmap, RectF rectF, float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        int[] iArr;
        RectF rectF2 = new RectF();
        this.b = rectF2;
        this.q = new Paint(1);
        this.r = new Paint(2);
        this.f = f3;
        this.a = bitmap;
        rectF2.set(rectF);
        this.c = f;
        this.d = f2;
        this.e = SystemClock.uptimeMillis();
        this.h = 0.008333334f;
        Random random = new Random(7L);
        float[] fArr = new float[57600];
        float[] fArr2 = new float[57600];
        int i = 0;
        int i2 = 0;
        while (true) {
            f4 = 2.0f;
            f5 = 0.5f;
            f6 = 1.0f;
            if (i >= 240) {
                break;
            }
            for (int i3 = 0; i3 < 240; i3++) {
                float f7 = (((i3 + 0.5f) / 240.0f) * 2.0f) - 1.0f;
                float f8 = (((i + 0.5f) / 240.0f) * 2.0f) - 1.0f;
                if ((f8 * f8) + (f7 * f7) <= 1.0f) {
                    fArr[i2] = f7;
                    fArr2[i2] = f8;
                    i2++;
                }
            }
            i++;
        }
        this.g = i2;
        this.i = new float[i2];
        this.j = new float[i2];
        this.k = new float[i2];
        this.l = new float[i2];
        this.m = new float[i2];
        this.n = new float[i2];
        this.o = new float[i2];
        if (Build.VERSION.SDK_INT >= 29) {
            iArr = null;
        } else {
            iArr = new int[i2];
        }
        this.p = iArr;
        this.v = new float[i2];
        this.w = new float[i2];
        this.x = new float[i2];
        this.y = new float[i2];
        this.z = new boolean[i2];
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = 0;
        while (i4 < i2) {
            float f9 = fArr[i4];
            float f10 = fArr2[i4];
            this.i[i4] = f9;
            this.j[i4] = f10;
            float f11 = f4;
            float f12 = f5;
            double d = f10;
            int i5 = width;
            double d2 = f9;
            float f13 = f6;
            int i6 = i4;
            this.k[i6] = (float) Math.atan2(d, d2);
            float[] fArr3 = fArr2;
            float[] fArr4 = fArr;
            this.l[i6] = (float) Math.min(1.0d, Math.hypot(d2, d));
            double sin = Math.sin((d2 * 2.2d) - (d * 5.7d)) * 0.5d;
            float f14 = (f10 + f13) / f11;
            this.m[i6] = Math.max(0.0f, Math.min(f13, (random.nextFloat() * 0.04f) + (((((float) (sin + (Math.sin((3.1d * d) + (7.3d * d2)) * 0.5d))) * f12) + f12) * 0.14f) + of4.A(f13, this.l[i6], 0.2f, (f13 - f14) * 0.62f))) * f12;
            this.n[i6] = qp8.f(random, 0.35f, 0.25f);
            this.o[i6] = random.nextFloat() * 6.283f;
            int max = Math.max(0, Math.min(i5 - 1, (int) (((f9 + 1.0f) / f11) * i5)));
            int max2 = Math.max(0, Math.min(height - 1, (int) (f14 * height)));
            int[] iArr2 = this.p;
            if (iArr2 != null) {
                iArr2[i6] = bitmap.getPixel(max, max2) | (-16777216);
            }
            i4 = i6 + 1;
            f4 = f11;
            f5 = f12;
            width = i5;
            fArr2 = fArr3;
            f6 = 1.0f;
            fArr = fArr4;
        }
        Paint paint = this.r;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
    }

    public final boolean a(Canvas canvas) {
        float f;
        float[] fArr;
        float[] fArr2;
        int i;
        float f2;
        boolean[] zArr;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        boolean z;
        float f3;
        int argb;
        int[] iArr;
        boolean z2;
        float f4;
        float f5;
        float f6;
        float[] fArr7;
        float uptimeMillis = (((float) (SystemClock.uptimeMillis() - this.e)) / 1000.0f) * this.f;
        RectF rectF = this.b;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float f7 = 2.0f;
        float width = rectF.width() / 2.0f;
        float M = pm.M(2.0f);
        float f8 = this.h;
        float f9 = f8 * width * 1.12f;
        float f10 = this.c;
        float A = of4.A(centerX, f10, 0.22f, f10);
        float f11 = this.d;
        float A2 = of4.A(f11, centerY, 0.5f, centerY);
        int i2 = 0;
        while (true) {
            f = f7;
            fArr = this.j;
            fArr2 = this.i;
            i = this.g;
            boolean z3 = true;
            f2 = uptimeMillis;
            zArr = this.z;
            fArr3 = this.x;
            fArr4 = this.w;
            fArr5 = this.v;
            fArr6 = this.y;
            if (i2 >= i) {
                break;
            }
            float f12 = f2 - this.m[i2];
            if (f12 < 0.0f) {
                fArr5[i2] = (fArr2[i2] * width) + centerX;
                fArr4[i2] = (fArr[i2] * width) + centerY;
                fArr3[i2] = f9;
                fArr6[i2] = 1.0f;
                zArr[i2] = false;
            } else {
                float f13 = f12 / 0.62f;
                if (f13 < 0.0f) {
                    f13 = 0.0f;
                } else if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                if (f13 >= 1.0f) {
                    fArr6[i2] = 0.0f;
                } else {
                    float f14 = f13 * f13;
                    float B = loa.B(f13, 0.6f, 1.6f, f14);
                    float f15 = 1.0f - B;
                    float f16 = f15 * f15;
                    float f17 = f15 * f * B;
                    float f18 = B * B;
                    float f19 = (f18 * f10) + (f17 * A) + (f16 * centerX);
                    float f20 = (f18 * f11) + (f17 * A2) + (f16 * centerY);
                    f4 = width;
                    f5 = centerX;
                    f6 = centerY;
                    float pow = (((float) Math.pow(f15, 1.25d)) * f4) + M;
                    float f21 = this.l[i2];
                    float f22 = 1.0f - f21;
                    float f23 = B * 0.6f;
                    if (f23 < 0.0f) {
                        f23 = 0.0f;
                    } else if (f23 > 1.0f) {
                        f23 = 1.0f;
                    }
                    float A3 = loa.A((float) Math.sin((9.0f * f2) + this.o[i2]), 0.04f, 1.0f, loa.A(f23, f22, f21, pow));
                    double d = (this.n[i2] * 6.283f * B * B) + this.k[i2];
                    float sin = (float) Math.sin(d);
                    fArr5[i2] = (((float) Math.cos(d)) * A3) + f19;
                    fArr4[i2] = c50.y(sin, A3, 0.86f, f20);
                    fArr3[i2] = loa.B(B, 0.45f, 1.0f, f9);
                    fArr6[i2] = 1.0f - f14;
                    zArr[i2] = (B <= 0.05f || sin >= 0.0f || Math.sin(fArr7[i2]) < 0.0d) ? false : false;
                    i2++;
                    f7 = f;
                    uptimeMillis = f2;
                    centerX = f5;
                    width = f4;
                    centerY = f6;
                }
            }
            f4 = width;
            f5 = centerX;
            f6 = centerY;
            i2++;
            f7 = f;
            uptimeMillis = f2;
            centerX = f5;
            width = f4;
            centerY = f6;
        }
        float f24 = 255.0f;
        float f25 = 0.004f;
        if (canvas.isHardwareAccelerated() && (iArr = this.p) != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                if (i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                for (int i4 = 0; i4 < i; i4 += 2) {
                    if (fArr6[i4] > 0.004f && zArr[i4] == z2) {
                        float f26 = (fArr3[i4] * f) / f;
                        int i5 = iArr[i4];
                        if (z2) {
                            i5 = Color.rgb((int) (Color.red(i5) * 0.62f), (int) (Color.green(i5) * 0.62f), (int) (Color.blue(i5) * 0.62f));
                        }
                        Paint paint = this.q;
                        paint.setColor(i5);
                        paint.setAlpha((int) (fArr6[i4] * 255.0f));
                        float f27 = fArr5[i4];
                        float f28 = fArr4[i4];
                        canvas.drawRect(f27 - f26, f28 - f26, f27 + f26, f28 + f26, paint);
                    }
                }
            }
        } else {
            if (this.s == null) {
                int i6 = i * 12;
                this.s = new float[i6];
                this.t = new float[i6];
                this.u = new int[i * 6];
            }
            Bitmap bitmap = this.a;
            float width2 = bitmap.getWidth();
            float height = bitmap.getHeight();
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i7 < 2) {
                if (i7 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                int i10 = 0;
                while (i10 < i) {
                    float f29 = fArr6[i10];
                    if (f29 > f25 && zArr[i10] == z) {
                        float f30 = fArr3[i10] / f;
                        float f31 = fArr5[i10];
                        float f32 = fArr4[i10];
                        float f33 = fArr2[i10];
                        float f34 = f8 / f;
                        float f35 = (((f33 - f34) + 1.0f) / f) * width2;
                        float f36 = (((f34 + f33) + 1.0f) / f) * width2;
                        float f37 = fArr[i10];
                        float f38 = (((f37 - f34) + 1.0f) / f) * height;
                        float f39 = (((f34 + f37) + 1.0f) / f) * height;
                        if (z) {
                            f3 = f24;
                            argb = Color.argb((int) (f29 * f24 * 0.85f), 158, 158, 158);
                        } else {
                            f3 = f24;
                            argb = Color.argb((int) (f29 * f3), 255, 255, 255);
                        }
                        float[] fArr8 = this.s;
                        float f40 = f31 - f30;
                        fArr8[i9] = f40;
                        int i11 = i9 + 1;
                        float f41 = f32 - f30;
                        fArr8[i11] = f41;
                        float[] fArr9 = this.t;
                        fArr9[i9] = f35;
                        fArr9[i11] = f38;
                        int i12 = i9 + 2;
                        float f42 = f31 + f30;
                        fArr8[i12] = f42;
                        int i13 = i9 + 3;
                        fArr8[i13] = f41;
                        fArr9[i12] = f36;
                        fArr9[i13] = f38;
                        int i14 = i9 + 4;
                        fArr8[i14] = f42;
                        int i15 = i9 + 5;
                        float f43 = f32 + f30;
                        fArr8[i15] = f43;
                        fArr9[i14] = f36;
                        fArr9[i15] = f39;
                        int i16 = i9 + 6;
                        fArr8[i16] = f40;
                        int i17 = i9 + 7;
                        fArr8[i17] = f41;
                        fArr9[i16] = f35;
                        fArr9[i17] = f38;
                        int i18 = i9 + 8;
                        fArr8[i18] = f42;
                        int i19 = i9 + 9;
                        fArr8[i19] = f43;
                        fArr9[i18] = f36;
                        fArr9[i19] = f39;
                        int i20 = i9 + 10;
                        fArr8[i20] = f40;
                        int i21 = i9 + 11;
                        fArr8[i21] = f43;
                        fArr9[i20] = f35;
                        fArr9[i21] = f39;
                        i9 += 12;
                        int i22 = 0;
                        while (i22 < 6) {
                            this.u[i8] = argb;
                            i22++;
                            i8++;
                        }
                    } else {
                        f3 = f24;
                    }
                    i10++;
                    f24 = f3;
                    f25 = 0.004f;
                }
                i7++;
                f25 = 0.004f;
            }
            if (i9 != 0) {
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i9, this.s, 0, this.t, 0, this.u, 0, null, 0, 0, this.r);
            }
        }
        if (f2 >= 1.1999999f) {
            return false;
        }
        return true;
    }
}
