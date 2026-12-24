package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
public final class tc5 {
    public final bi9 a;
    public final pc5 b;
    public final sc5 c;
    public boolean d;
    public final float[] e = new float[2];
    public final float[] f = new float[4];
    public final float[] g = new float[3];
    private Path h;
    public int i;
    public Paint j;
    public Paint k;

    public tc5(bi9 bi9Var, pc5 pc5Var, sc5 sc5Var) {
        this.a = bi9Var;
        this.b = pc5Var;
        this.c = sc5Var;
    }

    public final void a(Canvas canvas, RectF rectF, long j) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        float f2;
        char c;
        float f3;
        float f4;
        float f5;
        float f6;
        sc5 sc5Var;
        float f7;
        float height;
        Canvas canvas2;
        int i5;
        int i6;
        int i7;
        char c2;
        float f8;
        float f9;
        float f10;
        tc5 tc5Var = this;
        RectF rectF2 = rectF;
        pc5 pc5Var = tc5Var.b;
        rc5 rc5Var = pc5Var.c;
        if (pc5Var.g()) {
            pc5Var.n();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = 1;
                if (i9 <= 1) {
                    int i11 = 1;
                    while (i11 <= 3) {
                        rc5Var.getClass();
                        if (i11 != i10) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    f = 0.0f;
                                } else {
                                    f = rc5Var.G;
                                }
                            } else {
                                f = 1.0f - rc5Var.G;
                            }
                        } else {
                            f = 1.0f;
                        }
                        if (f > 0.0f) {
                            float f11 = rc5Var.B;
                            float f12 = rc5Var.C;
                            boolean z = rc5Var.j;
                            float[] fArr = tc5Var.e;
                            if (z && rc5Var.d(i9, -1) == i11 && rc5Var.l(i9, -1, fArr)) {
                                f3 = fArr[i8];
                                f5 = fArr[i10];
                                f4 = f3 + f11;
                                f2 = 1.0f;
                                c = 2;
                                f6 = (rc5Var.C * 2.0f) + rc5Var.D + f5;
                            } else {
                                f2 = 1.0f;
                                c = 2;
                                f3 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                f5 = Float.MAX_VALUE;
                                f6 = -3.4028235E38f;
                            }
                            bi9 bi9Var = tc5Var.a;
                            int i12 = i8;
                            int childCount = bi9Var.getChildCount();
                            float f13 = f5;
                            boolean z2 = i10;
                            float f14 = f13;
                            float f15 = f;
                            float f16 = f4;
                            int i13 = i12;
                            while (true) {
                                sc5Var = tc5Var.c;
                                if (i13 >= childCount) {
                                    break;
                                }
                                float f17 = f11;
                                View childAt = bi9Var.getChildAt(i13);
                                int d = sc5Var.d(childAt);
                                if (d != Integer.MIN_VALUE && d != -1 && rc5Var.d(i9, d) == i11 && rc5Var.l(i9, d, fArr)) {
                                    if (d == -2) {
                                        c2 = z2 ? 1 : 0;
                                    } else {
                                        c2 = i12;
                                    }
                                    if (c2 != 0) {
                                        f8 = 0.0f;
                                    } else {
                                        f8 = fArr[i12];
                                    }
                                    float min = Math.min(f3, f8);
                                    f14 = Math.min(f14, fArr[z2 ? 1 : 0]);
                                    if (c2 != 0) {
                                        f9 = bi9Var.getWidth();
                                    } else {
                                        f9 = fArr[i12] + f17;
                                    }
                                    f16 = Math.max(f16, f9);
                                    float f18 = fArr[z2 ? 1 : 0];
                                    if (c2 != 0) {
                                        f10 = childAt.getHeight();
                                    } else {
                                        f10 = f12;
                                    }
                                    f6 = Math.max(f6, f18 + f10);
                                    f3 = min;
                                }
                                i13++;
                                f11 = f17;
                            }
                            float max = Math.max(f3, 0.0f);
                            float[] fArr2 = tc5Var.f;
                            fArr2[i12] = max;
                            if (rectF2 != null) {
                                f7 = rectF2.top;
                            } else {
                                f7 = 0.0f;
                            }
                            fArr2[z2 ? 1 : 0] = Math.max(f14, f7);
                            fArr2[c] = Math.min(f16, bi9Var.getWidth());
                            if (rectF2 != null) {
                                height = rectF2.bottom;
                            } else {
                                height = bi9Var.getHeight();
                            }
                            float min2 = Math.min(f6, height);
                            fArr2[3] = min2;
                            if (fArr2[i12] < fArr2[c] && fArr2[z2 ? 1 : 0] < min2) {
                                int saveCount = canvas.getSaveCount();
                                if (f15 < f2) {
                                    canvas2 = canvas;
                                    canvas2.saveLayerAlpha(fArr2[i12], fArr2[z2 ? 1 : 0], fArr2[c], fArr2[3], (int) (255.0f * f15));
                                    i2 = i9;
                                    i4 = i11;
                                    tc5Var.c(canvas2, j, i2, i4, rectF2);
                                    tc5Var.b(canvas2, z2, i2);
                                    i3 = z2 ? 1 : 0;
                                } else {
                                    canvas2 = canvas;
                                    int i14 = i9;
                                    i4 = i11;
                                    if (sc5Var.j() == 0) {
                                        int A = sc5Var.A();
                                        if (A > 0) {
                                            float[] fArr3 = tc5Var.g;
                                            rc5Var.e(i14, fArr3);
                                            float f19 = fArr3[z2 ? 1 : 0];
                                            float f20 = fArr2[3];
                                            if (f19 < f20) {
                                                float f21 = fArr2[z2 ? 1 : 0];
                                                if (A + f19 > f21) {
                                                    float max2 = Math.max(f21, f19);
                                                    float min3 = Math.min(f20, fArr3[z2 ? 1 : 0] + sc5Var.A());
                                                    if (f21 >= max2) {
                                                        i5 = i14;
                                                    } else {
                                                        canvas2.save();
                                                        canvas2.clipRect(fArr2[i12], f21, fArr2[c], max2);
                                                        i5 = i14;
                                                        tc5Var.c(canvas2, j, i5, i4, rectF);
                                                        canvas2.restore();
                                                    }
                                                    if (min3 >= f20) {
                                                        i6 = i5;
                                                        i7 = i4;
                                                    } else {
                                                        canvas2.save();
                                                        canvas2.clipRect(fArr2[i12], min3, fArr2[c], f20);
                                                        c(canvas2, j, i5, i4, rectF);
                                                        i6 = i5;
                                                        i7 = i4;
                                                        canvas2.restore();
                                                    }
                                                    int save = canvas2.save();
                                                    canvas2.clipRect(fArr2[i12], max2, fArr2[c], min3);
                                                    canvas.saveLayerAlpha(fArr2[i12], max2, fArr2[c], min3, 255);
                                                    canvas2 = canvas;
                                                    i2 = i6;
                                                    i4 = i7;
                                                    tc5Var = this;
                                                    tc5Var.c(canvas2, j, i2, i4, rectF);
                                                    i3 = 1;
                                                    tc5Var.b(canvas2, true, i2);
                                                    canvas2.restoreToCount(save);
                                                }
                                            }
                                        }
                                        i2 = i14;
                                        i3 = z2 ? 1 : 0;
                                    } else {
                                        i3 = z2 ? 1 : 0;
                                        i2 = i14;
                                    }
                                    tc5Var.c(canvas2, j, i2, i4, rectF);
                                    i = i12;
                                    tc5Var.b(canvas2, i, i2);
                                    canvas2.restoreToCount(saveCount);
                                }
                                i = i12;
                                canvas2.restoreToCount(saveCount);
                            } else {
                                i2 = i9;
                                i4 = i11;
                                i3 = z2 ? 1 : 0;
                                i = i12;
                            }
                        } else {
                            i = i8;
                            i2 = i9;
                            i3 = i10;
                            i4 = i11;
                        }
                        i11 = i4 + 1;
                        i8 = i;
                        i9 = i2;
                        i10 = i3;
                        rectF2 = rectF;
                    }
                    i9++;
                    rectF2 = rectF;
                } else {
                    return;
                }
            }
        }
    }

    public final void b(Canvas canvas, boolean z, int i) {
        Paint paint;
        sc5 sc5Var = this.c;
        int A = sc5Var.A();
        if (A > 0) {
            rc5 rc5Var = this.b.c;
            float[] fArr = this.g;
            rc5Var.e(i, fArr);
            float f = fArr[1];
            float f2 = A;
            if (f + f2 >= 0.0f && f <= this.a.getHeight()) {
                if (this.h == null || this.i != A) {
                    this.i = A;
                    Path path = new Path();
                    this.h = path;
                    path.moveTo(0.0f, 0.0f);
                    this.h.lineTo(f2, 0.0f);
                    float f3 = A << 1;
                    this.h.arcTo(new RectF(0.0f, 0.0f, f3, f3), 270.0f, -90.0f, false);
                    this.h.close();
                }
                if (z) {
                    if (this.k == null) {
                        Paint paint2 = new Paint(1);
                        this.k = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paint = this.k;
                } else {
                    paint = this.j;
                    if (paint == null) {
                        paint = new Paint(1);
                        this.j = paint;
                    }
                    paint.setColor(sc5Var.j());
                }
                float f4 = rc5Var.f();
                int[] iArr = rc5Var.h;
                float i2 = rc5.i(iArr[rc5Var.v], iArr[rc5Var.w], rc5Var.G) + f4;
                float max = Math.max(fArr[0], f4);
                float min = Math.min(fArr[2], i2);
                canvas.save();
                canvas.translate(max, f);
                canvas.drawPath(this.h, paint);
                canvas.restore();
                canvas.save();
                canvas.translate(min, f);
                canvas.scale(-1.0f, 1.0f);
                canvas.drawPath(this.h, paint);
                canvas.restore();
            }
        }
    }

    public final void c(android.graphics.Canvas r26, long r27, int r29, int r30, android.graphics.RectF r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc5.c(android.graphics.Canvas, long, int, int, android.graphics.RectF):void");
    }
}
