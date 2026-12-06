package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class id2 extends od2 {
    public final boolean d;
    public final qd2 e;

    public id2(qd2 qd2Var, int i) {
        this.e = qd2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        c97 c97Var;
        wd2 wd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        qd2 qd2Var = this.e;
        int[] iArr = qd2Var.K2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                k97 k97Var = qd2Var.S5;
                if (k97Var != null && k97Var.P3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!qd2Var.D2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = qd2.Kd;
                            int i5 = i4 << 1;
                            float M = ul.M(fma.T0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((qd2Var.E6 && qd2Var.L == null) || qd2Var.F) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = qd2.Kd;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (qd2Var.F) {
                                i2 = Math.min(5, fma.T0);
                            } else {
                                i2 = fma.T0;
                            }
                            float M2 = ul.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = qd2.Kd;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !qd2Var.J && (c97Var = qd2Var.L) == null && (c97Var == null || ((wd2Var = qd2Var.w2) != null && wd2Var.b))) {
                    this.c.moveTo(rectF.left + ul.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + ul.M(6.0f), (rectF.bottom - ul.M(6.0f)) - ul.M(5.0f));
                    RectF rectF2 = ul.P;
                    rectF2.set(rectF.left + ul.M(-7.0f), rectF.bottom - ul.M(23.0f), rectF.left + ul.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = qd2.Kd;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, qd2.Kd, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = ul.M(6.0f);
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
        path.addCircle(centerX, centerY, ul.M(f), Path.Direction.CW);
    }
}
