package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class c0b {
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
    public final d0b t;
    public float c = 1.0f;
    public boolean s = true;

    public c0b(d0b d0bVar) {
        this.t = d0bVar;
        int i = d0bVar.S;
        d0bVar.S = i + 1;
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
        d0b d0bVar = this.t;
        boolean z = d0bVar.G;
        RectF rectF = d0bVar.c;
        float f9 = d0bVar.A;
        if (z) {
            int[] iArr = d0bVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = d0bVar.D[i];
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
                canvas.rotate(f10, d0bVar.d[this.l].getWidth() / 2.0f, d0bVar.d[this.l].getHeight() / 2.0f);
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
            if (f11 < 1.0f || xu4.a != 1.0f) {
                float interpolation = gl.H.getInterpolation(f11) * xu4.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (d0bVar.f[this.l]) {
                float min = (Math.min(d0bVar.o, 3.5f) * (f9 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            whc whcVar = d0bVar.l;
            if (whcVar != null) {
                paint = (Paint) whcVar.a(Integer.valueOf(this.b));
            } else {
                paint = d0bVar.i;
            }
            if (d0bVar.M) {
                f5 = f9;
                long j3 = this.o;
                float i4 = 1.0f - Utilities.i(((float) (j - j3)) / ((float) Math.max(1L, this.a - j3)), 1.0f, 0.0f);
                f6 = psb.A((float) Math.sin((((float) j) * 0.011f) + this.p), 0.28f, 0.72f, psb.B(i4, f2, 3.0f, i4 * i4));
                f4 = 0.0f;
            } else {
                f5 = f9;
                f6 = 1.0f;
            }
            float f12 = 1.0f - f4;
            paint.setAlpha((int) psb.C(this.m, f12, f, f6));
            Bitmap bitmap = d0bVar.d[this.l];
            if (d0bVar.m) {
                float f13 = this.c * f12 * f * this.q;
                if (d0bVar.M) {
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
        if (!d0bVar.g) {
            float M = (f5 / 660.0f) * gl.M(4.0f);
            boolean z2 = d0bVar.f[this.l];
            float f15 = d0bVar.o;
            if (z2) {
                f8 = Math.min(f15, 3.5f) * 4.0f * M;
            } else {
                f8 = M * f15;
            }
            if (d0bVar.M) {
                long j4 = this.o;
                float i5 = 1.0f - Utilities.i(((float) (j - j4)) / ((float) Math.max(1L, this.a - j4)), 1.0f, 0.0f);
                f8 *= (2.2f * i5 * i5) + 0.15f;
                this.e = nm9.x(f5, f3, gl.M(5.0f), this.e);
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
        i9d i9dVar;
        int abs;
        short s;
        float f;
        float f2;
        float f3;
        double atan2;
        i9d i9dVar2;
        int i;
        float f4;
        float f5;
        float f6;
        float nextFloat;
        d0b d0bVar = this.t;
        int i2 = d0bVar.N;
        ArrayList arrayList = d0bVar.n;
        RectF rectF = d0bVar.a;
        if (i2 == 28) {
            i9dVar = Utilities.c;
            if (i9dVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((nextFloat * (d0bVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            i9dVar = Utilities.c;
            abs = Math.abs(((int) i9dVar.nextLong()) % d0bVar.d.length);
            this.l = abs;
        }
        long j2 = d0bVar.x + j;
        short s2 = d0bVar.y;
        if (d0bVar.f[abs]) {
            s = 3;
        } else {
            s = 1;
        }
        this.a = i9dVar.nextInt(s2 * s) + j2;
        this.o = j;
        this.p = i9dVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (d0bVar.m) {
            this.c = (i9dVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (d0bVar.B) {
            float abs2 = Math.abs(((int) i9dVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) i9dVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                i9d i9dVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) i9dVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) i9dVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (d0bVar.h) {
                        f5 = ((c0b) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((c0b) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((c0b) arrayList.get(i5)).d - abs4;
                        f6 = ((c0b) arrayList.get(i5)).e;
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
            if (d0bVar.I) {
                float width = rectF.width();
                float f16 = d0bVar.j;
                float A = nf4.A(width, f16, Math.abs(((int) i9dVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) i9dVar.nextLong()) % 360);
                if (d0bVar.f[this.l] && !this.s) {
                    A = Math.min(A, gl.M(10.0f));
                    f3 = gl.M(30.0f) + 0.0f;
                } else {
                    f3 = 0.0f;
                }
                double d = A;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + d0bVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) i9dVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) i9dVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (d0bVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        if (d0bVar.f[this.l]) {
            atan2 = Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f));
        } else if (d0bVar.h) {
            atan2 = Utilities.c.nextDouble() * 3.141592653589793d * 2.0d;
        } else {
            atan2 = Math.atan2(this.e - (rectF.centerY() + d0bVar.k), this.d - (rectF.centerX() + f));
        }
        this.j = (float) Math.cos(atan2);
        this.k = (float) Math.sin(atan2);
        if (d0bVar.e[this.l]) {
            i9dVar2 = Utilities.c;
            this.m = (int) (((i9dVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            i9dVar2 = Utilities.c;
            this.m = (int) (((i9dVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = d0bVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) i9dVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (d0bVar.N != 101) {
            this.q = f;
        }
        if (d0bVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((i9dVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(atan2)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(atan2)) * min) + rectF.centerY() + d0bVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
