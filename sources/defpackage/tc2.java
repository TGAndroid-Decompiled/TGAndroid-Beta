package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class tc2 extends zc2 {
    public final boolean d;
    public final bd2 e;

    public tc2(bd2 bd2Var, int i) {
        this.e = bd2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        k67 k67Var;
        hd2 hd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        bd2 bd2Var = this.e;
        int[] iArr = bd2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                s67 s67Var = bd2Var.Q5;
                if (s67Var != null && s67Var.O3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!bd2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = bd2.Jd;
                            int i5 = i4 << 1;
                            float L = hm.L(rha.U0);
                            fArr[i5 + 1] = L;
                            fArr[i5] = L;
                        } else if (((bd2Var.C6 && bd2Var.M == null) || bd2Var.G) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = bd2.Jd;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (bd2Var.G) {
                                i2 = Math.min(5, rha.U0);
                            } else {
                                i2 = rha.U0;
                            }
                            float L2 = hm.L(i2);
                            fArr2[i7] = L2;
                            fArr2[i6] = L2;
                        }
                    }
                    float[] fArr3 = bd2.Jd;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !bd2Var.K && (k67Var = bd2Var.M) == null && (k67Var == null || ((hd2Var = bd2Var.x2) != null && hd2Var.b))) {
                    this.c.moveTo(rectF.left + hm.L(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + hm.L(6.0f), (rectF.bottom - hm.L(6.0f)) - hm.L(5.0f));
                    RectF rectF2 = hm.P;
                    rectF2.set(rectF.left + hm.L(-7.0f), rectF.bottom - hm.L(23.0f), rectF.left + hm.L(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = bd2.Jd;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, bd2.Jd, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = hm.L(6.0f);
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
        path.addCircle(centerX, centerY, hm.L(f), Path.Direction.CW);
    }
}
