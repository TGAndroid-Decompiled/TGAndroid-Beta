package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class do0 {
    public int d;
    public boolean e;
    public int f;
    public float i;
    public float j;
    public float o;
    public float p;
    public float q;
    public float r;
    public float t;
    public float u;
    public float v;
    public float w;
    public long x;
    public final Rect a = new Rect();
    public final float[] b = new float[8];
    public final float[] c = new float[8];
    public float g = 0.75f;
    public final float h = 1.5f;
    final Path k = new Path();
    public boolean l = true;
    public final Rect m = new Rect();
    public int n = -1;
    public final RectF s = new RectF();
    public final Matrix y = new Matrix();
    public final RectF z = new RectF();
    public final float[] A = new float[4];

    public static long f(int i, long j) {
        return (j ^ i) * 1099511628211L;
    }

    public final void a() {
        boolean z;
        float width;
        float height;
        int i;
        float[] fArr;
        float f;
        float f2;
        float f3;
        float[] fArr2 = this.b;
        this.l = g5h.a(fArr2);
        Rect rect = this.a;
        Rect rect2 = this.m;
        rect2.set(rect);
        int i2 = this.d;
        rect2.inset(i2, i2);
        RectF rectF = this.s;
        rectF.set(rect2);
        this.k.rewind();
        if (e()) {
            int i3 = this.n;
            if (i3 != 0 && i3 != 2) {
                z = false;
            } else {
                z = true;
            }
            if (i3 == 0) {
                rectF.left += this.p;
            } else if (i3 == 1) {
                rectF.top += this.p;
            } else if (i3 != 2) {
                rectF.bottom -= this.p;
            } else {
                rectF.right -= this.p;
            }
            if (z) {
                width = rectF.height();
                height = rectF.width();
            } else {
                width = rectF.width();
                height = rectF.height();
            }
            int i4 = this.n;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
            } else {
                i = 3;
            }
            float max = Math.max(0.0f, Math.min(width, height) / 2.0f);
            int i5 = 0;
            while (true) {
                fArr = this.A;
                if (i5 >= 4) {
                    break;
                }
                fArr[i5] = Math.min(fArr2[((i + i5) % 4) << 1], max);
                i5++;
            }
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = fArr[2];
            float f7 = fArr[3];
            float f8 = this.p;
            float min = Math.min(this.q, f8);
            float f9 = this.r;
            float f10 = ayb.f(min, f9, 0.41421354f, f8);
            this.u = f10;
            int i6 = this.n;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        f = rectF.right;
                        f2 = this.o;
                    } else {
                        f = this.o;
                        f2 = rectF.top;
                    }
                } else {
                    f = this.o;
                    f2 = rectF.left;
                }
            } else {
                f = rectF.bottom;
                f2 = this.o;
            }
            float f11 = f - f2;
            float f12 = f4 + f10;
            float f13 = width - f5;
            float f14 = f13 - f10;
            if (f12 <= f14) {
                f3 = x0h.a(f11, f12, f14);
            } else {
                f3 = width / 2.0f;
            }
            this.t = f3;
            this.v = f3 - f4;
            this.w = f13 - f3;
            this.k.moveTo(f4, 0.0f);
            float f15 = this.u;
            float f16 = f3 - f15;
            float f17 = f16 - f9;
            float f18 = width;
            float f19 = f9 * (-2.0f);
            float f20 = f3;
            float f21 = f16 + f9;
            RectF rectF2 = this.z;
            rectF2.set(f17, f19, f21, 0.0f);
            float f22 = height;
            this.k.arcTo(rectF2, 90.0f, -45.0f, false);
            float f23 = -f8;
            rectF2.set(f20 - min, f23, f20 + min, (min * 2.0f) + f23);
            this.k.arcTo(rectF2, 225.0f, 90.0f, false);
            float f24 = f20 + f15;
            rectF2.set(f24 - f9, f19, f24 + f9, 0.0f);
            this.k.arcTo(rectF2, 135.0f, -45.0f, false);
            b(f18 - (f5 * 2.0f), 0.0f, f5, 270.0f);
            float f25 = f6 * 2.0f;
            b(f18 - f25, f22 - f25, f6, 0.0f);
            b(0.0f, f22 - (f7 * 2.0f), f7, 90.0f);
            b(0.0f, 0.0f, f4, 180.0f);
            int i7 = this.n;
            Matrix matrix = this.y;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        matrix.setRotate(180.0f);
                        matrix.postTranslate(rectF.right, rectF.bottom);
                    } else {
                        matrix.setRotate(90.0f);
                        matrix.postTranslate(rectF.right, rectF.top);
                    }
                } else {
                    matrix.setTranslate(rectF.left, rectF.top);
                }
            } else {
                matrix.setRotate(-90.0f);
                matrix.postTranslate(rectF.left, rectF.bottom);
            }
            this.k.transform(matrix);
            long f26 = f(Math.round(f9 * 4.0f), f(Math.round(min * 4.0f), f(Math.round(f8 * 4.0f), f(Math.round(f20 * 4.0f), f(Math.round(f22 * 4.0f), f(Math.round(f18 * 4.0f), f(this.n, -3750763034362895579L)))))));
            for (float f27 : fArr) {
                f26 = f(Math.round(f27 * 4.0f), f26);
            }
            this.x = f(Math.round((rectF.top - rect2.top) * 4.0f), f(Math.round((rectF.left - rect2.left) * 4.0f), f26));
        } else {
            this.k.addRoundRect(rect2.left, rect2.top, rect2.right, rect2.bottom, fArr2, Path.Direction.CW);
        }
        this.k.close();
    }

    public final void b(float f, float f2, float f3, float f4) {
        if (f3 <= 0.0f) {
            this.k.lineTo(f, f2);
            return;
        }
        float f5 = f3 * 2.0f;
        RectF rectF = this.z;
        rectF.set(f, f2, f + f5, f5 + f2);
        this.k.arcTo(rectF, f4, 90.0f, false);
    }

    public final void c(Canvas canvas, Paint paint) {
        if (this.l && !e()) {
            Rect rect = this.m;
            float f = this.b[0];
            canvas.drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, f, f, paint);
            return;
        }
        canvas.drawPath(this.k, paint);
    }

    public final void d(Canvas canvas, Paint paint, boolean z) {
        Rect rect;
        if (z && !e()) {
            float f = this.m.top;
            float[] fArr = this.b;
            float a = x0h.a((fArr[0] * 2.0f) + f, f, rect.bottom);
            canvas.save();
            Rect rect2 = this.a;
            canvas.clipRect(rect2.left, rect2.top, rect2.right, a);
            float f2 = fArr[0];
            canvas.drawRoundRect(rect.left, rect.top, rect.right, a, f2, f2, paint);
            canvas.restore();
            return;
        }
        c(canvas, paint);
    }

    public final boolean e() {
        if (this.n != -1 && this.p > 0.0f) {
            return true;
        }
        return false;
    }
}
