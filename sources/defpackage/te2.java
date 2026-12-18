package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class te2 extends ze2 {
    public final boolean d;
    public final bf2 e;

    public te2(bf2 bf2Var, int i) {
        this.e = bf2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        mg7 mg7Var;
        hf2 hf2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        bf2 bf2Var = this.e;
        int[] iArr = bf2Var.O2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                ug7 ug7Var = bf2Var.W5;
                if (ug7Var != null && ug7Var.T3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!bf2Var.H2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = bf2.ne;
                            int i5 = i4 << 1;
                            float M = cm.M(hwa.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((bf2Var.I6 && bf2Var.O == null) || bf2Var.I) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = bf2.ne;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (bf2Var.I) {
                                i2 = Math.min(5, hwa.U0);
                            } else {
                                i2 = hwa.U0;
                            }
                            float M2 = cm.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = bf2.ne;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !bf2Var.M && (mg7Var = bf2Var.O) == null && (mg7Var == null || ((hf2Var = bf2Var.A2) != null && hf2Var.b))) {
                    this.c.moveTo(rectF.left + cm.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + cm.M(6.0f), (rectF.bottom - cm.M(6.0f)) - cm.M(5.0f));
                    RectF rectF2 = cm.P;
                    rectF2.set(rectF.left + cm.M(-7.0f), rectF.bottom - cm.M(23.0f), rectF.left + cm.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = bf2.ne;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, bf2.ne, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = cm.M(6.0f);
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
        path.addCircle(centerX, centerY, cm.M(f), Path.Direction.CW);
    }
}
