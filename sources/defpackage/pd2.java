package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class pd2 extends vd2 {
    public final boolean d;
    public final yd2 e;

    public pd2(yd2 yd2Var, int i) {
        this.e = yd2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        xb7 xb7Var;
        ee2 ee2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        yd2 yd2Var = this.e;
        int[] iArr = yd2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                fc7 fc7Var = yd2Var.T5;
                if (fc7Var != null && fc7Var.Y3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!yd2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = yd2.ve;
                            int i5 = i4 << 1;
                            float M = bm.M(hqa.V0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((yd2Var.F6 && yd2Var.L == null) || yd2Var.F) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = yd2.ve;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (yd2Var.F) {
                                i2 = Math.min(5, hqa.V0);
                            } else {
                                i2 = hqa.V0;
                            }
                            float M2 = bm.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = yd2.ve;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !yd2Var.J && (xb7Var = yd2Var.L) == null && (xb7Var == null || ((ee2Var = yd2Var.x2) != null && ee2Var.b))) {
                    this.c.moveTo(rectF.left + bm.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + bm.M(6.0f), (rectF.bottom - bm.M(6.0f)) - bm.M(5.0f));
                    RectF rectF2 = bm.P;
                    rectF2.set(rectF.left + bm.M(-7.0f), rectF.bottom - bm.M(23.0f), rectF.left + bm.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = yd2.ve;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, yd2.ve, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = bm.M(6.0f);
            }
            this.c.addRoundRect(rectF, f2, f2, Path.Direction.CW);
            return;
        }
        Path path = this.c;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        if (iArr[z2 ? 1 : 0] == 3) {
            f = 16.0f;
        } else {
            f = 20.0f;
        }
        path.addCircle(centerX, centerY, bm.M(f), Path.Direction.CW);
    }
}
