package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class ed2 extends kd2 {
    public final boolean d;
    public final md2 e;

    public ed2(md2 md2Var, int i) {
        this.e = md2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        m87 m87Var;
        sd2 sd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        md2 md2Var = this.e;
        int[] iArr = md2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                u87 u87Var = md2Var.T5;
                if (u87Var != null && u87Var.P3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!md2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = md2.Md;
                            int i5 = i4 << 1;
                            float M = pl.M(mka.T0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((md2Var.F6 && md2Var.M == null) || md2Var.G) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = md2.Md;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (md2Var.G) {
                                i2 = Math.min(5, mka.T0);
                            } else {
                                i2 = mka.T0;
                            }
                            float M2 = pl.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = md2.Md;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !md2Var.K && (m87Var = md2Var.M) == null && (m87Var == null || ((sd2Var = md2Var.x2) != null && sd2Var.b))) {
                    this.c.moveTo(rectF.left + pl.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + pl.M(6.0f), (rectF.bottom - pl.M(6.0f)) - pl.M(5.0f));
                    RectF rectF2 = pl.P;
                    rectF2.set(rectF.left + pl.M(-7.0f), rectF.bottom - pl.M(23.0f), rectF.left + pl.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = md2.Md;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, md2.Md, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = pl.M(6.0f);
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
        path.addCircle(centerX, centerY, pl.M(f), Path.Direction.CW);
    }
}
