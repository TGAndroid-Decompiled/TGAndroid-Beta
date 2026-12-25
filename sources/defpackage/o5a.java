package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
public final class o5a {
    public static final float[] u = new float[3];
    public static final float[] v = {0.0f, 0.55f, 0.65f, 0.75f, 0.85f, 0.95f, 1.0f};
    public boolean c;
    public float d;
    public float e;
    public float f;
    public final Paint p;
    public final Matrix q;
    public RadialGradient r;
    public Bitmap s;
    public BitmapShader t;
    public final k6a a = new k6a();
    public final k6a b = new k6a();
    private final Path[] g = {new Path(), new Path()};
    private final Path h = new Path();
    public final float[] i = new float[1024];
    public final n5a j = new n5a();
    public final n5a k = new n5a();
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Paint n = new Paint(3);
    public final Paint o = new Paint(1);

    public o5a() {
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new Matrix();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    public static void g(float[] fArr, Path path) {
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        for (int i = 1; i < 512; i++) {
            int i2 = i << 1;
            path.lineTo(fArr[i2], fArr[i2 + 1]);
        }
        path.close();
    }

    public final void a(android.graphics.Canvas r33, android.graphics.Bitmap r34, android.graphics.BitmapShader r35, float r36, float r37, float r38, float r39, int r40, int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5a.a(android.graphics.Canvas, android.graphics.Bitmap, android.graphics.BitmapShader, float, float, float, float, int, int):void");
    }

    public final void b(Canvas canvas, float f, float f2, float f3, Paint paint) {
        c(f, f2, f3);
        canvas.drawPath(this.h, paint);
    }

    public final void c(float f, float f2, float f3) {
        j6a[] j6aVarArr;
        ?? r17;
        k6a k6aVar = this.b;
        float[] fArr = k6aVar.d;
        int[] iArr = k6aVar.c;
        float[] fArr2 = k6aVar.a;
        j6a[] j6aVarArr2 = k6aVar.b;
        k6a k6aVar2 = this.a;
        float[] fArr3 = k6aVar2.d;
        int[] iArr2 = k6aVar2.c;
        j6a[] j6aVarArr3 = k6aVar2.b;
        float[] fArr4 = k6aVar2.a;
        if (this.c && this.d == f && this.e == f2 && this.f == f3) {
            int i = 0;
            r17 = 1;
            r17 = 1;
            r17 = 1;
            r17 = 1;
            r17 = 1;
            while (true) {
                if (i < fArr2.length) {
                    if (fArr2[i] != fArr4[i]) {
                        break;
                    }
                    i++;
                } else if (k6aVar.e == k6aVar2.e) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < k6aVar.e) {
                            j6aVarArr = j6aVarArr2;
                            if (iArr[i2] != iArr2[i2] || fArr[i2] != fArr3[i2]) {
                                break;
                            }
                            i2++;
                            j6aVarArr2 = j6aVarArr;
                        } else {
                            j6aVarArr = j6aVarArr2;
                            if (j6aVarArr[0].b(j6aVarArr3[0]) && j6aVarArr[1].b(j6aVarArr3[1])) {
                                return;
                            }
                        }
                    }
                }
            }
            j6aVarArr = j6aVarArr2;
        } else {
            j6aVarArr = j6aVarArr2;
            r17 = 1;
        }
        int i3 = 0;
        while (true) {
            float[] fArr5 = this.i;
            if (i3 < 2) {
                j6a j6aVar = j6aVarArr3[i3];
                int i4 = i3;
                Path path = this.g[i4];
                i6a.a((j6aVar.e * f3) + f, (j6aVar.f * f3) + f2, j6aVar.g * f3, j6aVar.h, fArr5);
                g(fArr5, path);
                i3 = i4 + 1;
                j6aVarArr3 = j6aVarArr3;
            } else {
                j6a[] j6aVarArr4 = j6aVarArr3;
                float f4 = f3 / 2.0f;
                i6a.a(f + f4, f2 + f4, f3, fArr4, fArr5);
                g(fArr5, this.h);
                System.arraycopy(fArr4, 0, fArr2, 0, fArr2.length);
                j6aVarArr[0].c(j6aVarArr4[0]);
                j6aVarArr[r17].c(j6aVarArr4[r17]);
                System.arraycopy(iArr2, 0, iArr, 0, 3);
                System.arraycopy(fArr3, 0, fArr, 0, 3);
                k6aVar.e = k6aVar2.e;
                this.d = f;
                this.e = f2;
                this.f = f3;
                this.c = r17;
                return;
            }
        }
    }

    public final Path d(float f, float f2, float f3, float f4) {
        float[] fArr = this.a.a;
        n5a n5aVar = this.j;
        n5aVar.a(fArr, f, f2, f3, f4);
        return n5aVar.a;
    }

    public final Path e(float f, float f2, float f3) {
        c(f, f2, f3);
        return this.h;
    }

    public final void f(n6a n6aVar, long j) {
        k6a k6aVar = this.a;
        if (n6aVar == null) {
            j6a[] j6aVarArr = k6aVar.b;
            float[] fArr = k6aVar.a;
            int i = 0;
            while (true) {
                float f = 0.0f;
                if (i < fArr.length) {
                    if (i == 0) {
                        f = 1.0f;
                    }
                    fArr[i] = f;
                    i++;
                } else {
                    j6a j6aVar = j6aVarArr[0];
                    j6aVar.b = 0.0f;
                    j6aVar.a = 0.0f;
                    j6aVar.d = 1.0f;
                    j6aVar.c = 1.0f;
                    j6aVar.f = 0.5f;
                    j6aVar.e = 0.5f;
                    j6aVar.g = 1.0f;
                    j6aVar.i = 0.0f;
                    System.arraycopy(fArr, 0, j6aVar.h, 0, fArr.length);
                    j6a j6aVar2 = j6aVarArr[1];
                    j6aVar2.d = 0.0f;
                    j6aVar2.c = 0.0f;
                    j6aVar2.b = 0.0f;
                    j6aVar2.a = 0.0f;
                    j6aVar2.g = 0.0f;
                    j6aVar2.i = 0.0f;
                    k6aVar.e = 0;
                    k6aVar.a(1.0f, 0);
                    return;
                }
            }
        } else {
            n6aVar.e(Math.max(0L, j), k6aVar);
        }
    }

    public final void h(float f, float f2, float f3, float f4, float f5, Path path) {
        float[] fArr = this.a.a;
        n5a n5aVar = this.k;
        n5aVar.a(fArr, f, f2, f3, f4);
        float[] fArr2 = n5aVar.b;
        float max = Math.max(0.0f, Math.min(1.0f, f5)) * 512.0f;
        int i = (int) max;
        path.rewind();
        path.moveTo(fArr2[768], fArr2[769]);
        for (int i2 = 1; i2 <= i; i2++) {
            int i3 = ((i2 + 384) % 512) << 1;
            path.lineTo(fArr2[i3], fArr2[i3 + 1]);
        }
        float f6 = max - i;
        if (f6 > 0.0f && i < 512) {
            int i4 = (i + 384) % 512;
            int i5 = i4 << 1;
            float f7 = fArr2[i5];
            int i6 = ((i4 + 1) % 512) << 1;
            float z = pl4.z(fArr2[i6], f7, f6, f7);
            float f8 = fArr2[i5 + 1];
            path.lineTo(z, pl4.z(fArr2[i6 + 1], f8, f6, f8));
        }
    }
}
