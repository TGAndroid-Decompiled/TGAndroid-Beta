package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
public final class ts9 {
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
    public final pt9 a = new pt9();
    public final pt9 b = new pt9();
    private final Path[] g = {new Path(), new Path()};
    private final Path h = new Path();
    public final float[] i = new float[1024];
    public final ss9 j = new ss9();
    public final ss9 k = new ss9();
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Paint n = new Paint(3);
    public final Paint o = new Paint(1);

    public ts9() {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts9.a(android.graphics.Canvas, android.graphics.Bitmap, android.graphics.BitmapShader, float, float, float, float, int, int):void");
    }

    public final void b(Canvas canvas, float f, float f2, float f3, Paint paint) {
        c(f, f2, f3);
        canvas.drawPath(this.h, paint);
    }

    public final void c(float f, float f2, float f3) {
        ot9[] ot9VarArr;
        ?? r17;
        pt9 pt9Var = this.b;
        float[] fArr = pt9Var.d;
        int[] iArr = pt9Var.c;
        float[] fArr2 = pt9Var.a;
        ot9[] ot9VarArr2 = pt9Var.b;
        pt9 pt9Var2 = this.a;
        float[] fArr3 = pt9Var2.d;
        int[] iArr2 = pt9Var2.c;
        ot9[] ot9VarArr3 = pt9Var2.b;
        float[] fArr4 = pt9Var2.a;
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
                } else if (pt9Var.e == pt9Var2.e) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < pt9Var.e) {
                            ot9VarArr = ot9VarArr2;
                            if (iArr[i2] != iArr2[i2] || fArr[i2] != fArr3[i2]) {
                                break;
                            }
                            i2++;
                            ot9VarArr2 = ot9VarArr;
                        } else {
                            ot9VarArr = ot9VarArr2;
                            if (ot9VarArr[0].b(ot9VarArr3[0]) && ot9VarArr[1].b(ot9VarArr3[1])) {
                                return;
                            }
                        }
                    }
                }
            }
            ot9VarArr = ot9VarArr2;
        } else {
            ot9VarArr = ot9VarArr2;
            r17 = 1;
        }
        int i3 = 0;
        while (true) {
            float[] fArr5 = this.i;
            if (i3 < 2) {
                ot9 ot9Var = ot9VarArr3[i3];
                int i4 = i3;
                Path path = this.g[i4];
                nt9.a((ot9Var.e * f3) + f, (ot9Var.f * f3) + f2, ot9Var.g * f3, ot9Var.h, fArr5);
                g(fArr5, path);
                i3 = i4 + 1;
                ot9VarArr3 = ot9VarArr3;
            } else {
                ot9[] ot9VarArr4 = ot9VarArr3;
                float f4 = f3 / 2.0f;
                nt9.a(f + f4, f2 + f4, f3, fArr4, fArr5);
                g(fArr5, this.h);
                System.arraycopy(fArr4, 0, fArr2, 0, fArr2.length);
                ot9VarArr[0].c(ot9VarArr4[0]);
                ot9VarArr[r17].c(ot9VarArr4[r17]);
                System.arraycopy(iArr2, 0, iArr, 0, 3);
                System.arraycopy(fArr3, 0, fArr, 0, 3);
                pt9Var.e = pt9Var2.e;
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
        ss9 ss9Var = this.j;
        ss9Var.a(fArr, f, f2, f3, f4);
        return ss9Var.a;
    }

    public final Path e(float f, float f2, float f3) {
        c(f, f2, f3);
        return this.h;
    }

    public final void f(st9 st9Var, long j) {
        pt9 pt9Var = this.a;
        if (st9Var == null) {
            ot9[] ot9VarArr = pt9Var.b;
            float[] fArr = pt9Var.a;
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
                    ot9 ot9Var = ot9VarArr[0];
                    ot9Var.b = 0.0f;
                    ot9Var.a = 0.0f;
                    ot9Var.d = 1.0f;
                    ot9Var.c = 1.0f;
                    ot9Var.f = 0.5f;
                    ot9Var.e = 0.5f;
                    ot9Var.g = 1.0f;
                    ot9Var.i = 0.0f;
                    System.arraycopy(fArr, 0, ot9Var.h, 0, fArr.length);
                    ot9 ot9Var2 = ot9VarArr[1];
                    ot9Var2.d = 0.0f;
                    ot9Var2.c = 0.0f;
                    ot9Var2.b = 0.0f;
                    ot9Var2.a = 0.0f;
                    ot9Var2.g = 0.0f;
                    ot9Var2.i = 0.0f;
                    pt9Var.e = 0;
                    pt9Var.a(1.0f, 0);
                    return;
                }
            }
        } else {
            st9Var.e(Math.max(0L, j), pt9Var);
        }
    }

    public final void h(float f, float f2, float f3, float f4, float f5, Path path) {
        float[] fArr = this.a.a;
        ss9 ss9Var = this.k;
        ss9Var.a(fArr, f, f2, f3, f4);
        float[] fArr2 = ss9Var.b;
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
            float A = of4.A(fArr2[i6], f7, f6, f7);
            float f8 = fArr2[i5 + 1];
            path.lineTo(A, of4.A(fArr2[i6 + 1], f8, f6, f8));
        }
    }
}
