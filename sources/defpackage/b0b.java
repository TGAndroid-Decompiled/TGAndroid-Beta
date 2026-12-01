package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class b0b {
    public long a;
    public final int b;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public int m;
    public float n;
    public long o;
    public float p;
    public float q;
    public float r;
    public final c0b t;
    public float c = 1.0f;
    public boolean s = true;

    public b0b(c0b c0bVar) {
        this.t = c0bVar;
        int i = c0bVar.S;
        c0bVar.S = i + 1;
        this.b = i;
    }

    public final void a(Canvas canvas, long j, float f) {
        float f2;
        float f3;
        float f4;
        Paint paint;
        float f5;
        float f6;
        float f7;
        float f8;
        c0b c0bVar = this.t;
        boolean z = c0bVar.G;
        RectF rectF = c0bVar.c;
        float f9 = c0bVar.A;
        if (z) {
            int[] iArr = c0bVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = c0bVar.D[i];
            int i3 = i2 << 1;
            this.h = fArr[i3];
            this.i = fArr[i3 + 1];
            iArr[i] = i2 + 1;
        } else {
            this.h = this.d;
            this.i = this.e;
        }
        if (!rectF.isEmpty() && rectF.contains(this.h, this.i)) {
            f5 = f9;
            f3 = 1000.0f;
        } else {
            canvas.save();
            canvas.translate(this.h, this.i);
            float f10 = this.n;
            if (f10 != 0.0f) {
                f3 = 1000.0f;
                f2 = 2.0f;
                canvas.rotate(f10, c0bVar.d[this.l].getWidth() / 2.0f, c0bVar.d[this.l].getHeight() / 2.0f);
            } else {
                f2 = 2.0f;
                f3 = 1000.0f;
            }
            long j2 = this.a - j;
            if (j2 < 200) {
                f4 = Utilities.i(1.0f - (((float) j2) / 150.0f), 1.0f, 0.0f);
            } else {
                f4 = 0.0f;
            }
            float f11 = this.q;
            if (f11 < 1.0f || yu4.a != 1.0f) {
                float interpolation = gl.H.getInterpolation(f11) * yu4.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (c0bVar.f[this.l]) {
                float min = (Math.min(c0bVar.o, 3.5f) * (f9 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            thc thcVar = c0bVar.l;
            if (thcVar != null) {
                paint = (Paint) thcVar.a(Integer.valueOf(this.b));
            } else {
                paint = c0bVar.i;
            }
            if (c0bVar.M) {
                f5 = f9;
                long j3 = this.o;
                float i4 = 1.0f - Utilities.i(((float) (j - j3)) / ((float) Math.max(1L, this.a - j3)), 1.0f, 0.0f);
                f6 = nsb.A((float) Math.sin((((float) j) * 0.011f) + this.p), 0.28f, 0.72f, nsb.B(i4, f2, 3.0f, i4 * i4));
                f4 = 0.0f;
            } else {
                f5 = f9;
                f6 = 1.0f;
            }
            float f12 = 1.0f - f4;
            paint.setAlpha((int) nsb.C(this.m, f12, f, f6));
            Bitmap bitmap = c0bVar.d[this.l];
            if (c0bVar.m) {
                float f13 = this.c * f12 * f * this.q;
                if (c0bVar.M) {
                    f7 = 0.75f + (f6 * 0.25f);
                } else {
                    f7 = 1.0f;
                }
                float f14 = f13 * f7;
                canvas.scale(f14, f14);
            }
            canvas.drawBitmap(bitmap, -(bitmap.getWidth() >> 1), -(bitmap.getHeight() >> 1), paint);
            canvas.restore();
        }
        if (!c0bVar.g) {
            float M = (f5 / 660.0f) * gl.M(4.0f);
            boolean z2 = c0bVar.f[this.l];
            float f15 = c0bVar.o;
            if (z2) {
                f8 = Math.min(f15, 3.5f) * 4.0f * M;
            } else {
                f8 = M * f15;
            }
            if (c0bVar.M) {
                long j4 = this.o;
                float i5 = 1.0f - Utilities.i(((float) (j - j4)) / ((float) Math.max(1L, this.a - j4)), 1.0f, 0.0f);
                f8 *= (2.2f * i5 * i5) + 0.15f;
                this.e = mm9.x(f5, f3, gl.M(5.0f), this.e);
            }
            this.d = (this.j * f8) + this.d;
            this.e = (this.k * f8) + this.e;
            float f16 = this.q;
            if (f16 != 1.0f) {
                float f17 = (f5 / 200.0f) + f16;
                this.q = f17;
                if (f17 > 1.0f) {
                    this.q = 1.0f;
                }
            }
        }
    }

    public final void b(long j) {
        h9d h9dVar;
        int abs;
        short s;
        float f;
        float f2;
        float f3;
        double atan2;
        h9d h9dVar2;
        int i;
        float f4;
        float f5;
        float f6;
        float nextFloat;
        c0b c0bVar = this.t;
        int i2 = c0bVar.N;
        ArrayList arrayList = c0bVar.n;
        RectF rectF = c0bVar.a;
        if (i2 == 28) {
            h9dVar = Utilities.c;
            if (h9dVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((nextFloat * (c0bVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            h9dVar = Utilities.c;
            abs = Math.abs(((int) h9dVar.nextLong()) % c0bVar.d.length);
            this.l = abs;
        }
        long j2 = c0bVar.x + j;
        short s2 = c0bVar.y;
        if (c0bVar.f[abs]) {
            s = 3;
        } else {
            s = 1;
        }
        this.a = h9dVar.nextInt(s2 * s) + j2;
        this.o = j;
        this.p = h9dVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (c0bVar.m) {
            this.c = (h9dVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (c0bVar.B) {
            float abs2 = Math.abs(((int) h9dVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) h9dVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                h9d h9dVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) h9dVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) h9dVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (c0bVar.h) {
                        f5 = ((b0b) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((b0b) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((b0b) arrayList.get(i5)).d - abs4;
                        f6 = ((b0b) arrayList.get(i5)).e;
                    }
                    float f13 = f6 - abs5;
                    float f14 = (f13 * f13) + (f5 * f5);
                    if (f14 < f12) {
                        f12 = f14;
                    }
                    i5++;
                    f8 = f4;
                }
                float f15 = f8;
                if (f12 > f9) {
                    abs2 = abs4;
                    f9 = f12;
                    abs3 = abs5;
                }
                i3 = i4 + 1;
                f7 = f11;
                f8 = f15;
            }
            f = f7;
            f2 = f8;
            this.d = abs2;
            this.e = abs3;
        } else {
            f = 0.0f;
            f2 = 0.6f;
            if (c0bVar.I) {
                float width = rectF.width();
                float f16 = c0bVar.j;
                float A = of4.A(width, f16, Math.abs(((int) h9dVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) h9dVar.nextLong()) % 360);
                if (c0bVar.f[this.l] && !this.s) {
                    A = Math.min(A, gl.M(10.0f));
                    f3 = gl.M(30.0f) + 0.0f;
                } else {
                    f3 = 0.0f;
                }
                double d = A;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + c0bVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) h9dVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) h9dVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (c0bVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        if (c0bVar.f[this.l]) {
            atan2 = Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f));
        } else if (c0bVar.h) {
            atan2 = Utilities.c.nextDouble() * 3.141592653589793d * 2.0d;
        } else {
            atan2 = Math.atan2(this.e - (rectF.centerY() + c0bVar.k), this.d - (rectF.centerX() + f));
        }
        this.j = (float) Math.cos(atan2);
        this.k = (float) Math.sin(atan2);
        if (c0bVar.e[this.l]) {
            h9dVar2 = Utilities.c;
            this.m = (int) (((h9dVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            h9dVar2 = Utilities.c;
            this.m = (int) (((h9dVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = c0bVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) h9dVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (c0bVar.N != 101) {
            this.q = f;
        }
        if (c0bVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((h9dVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(atan2)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(atan2)) * min) + rectF.centerY() + c0bVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
