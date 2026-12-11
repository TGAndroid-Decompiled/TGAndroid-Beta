package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class ld2 extends rd2 {
    public final boolean d;
    public final td2 e;

    public ld2(td2 td2Var, int i) {
        this.e = td2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        u97 u97Var;
        zd2 zd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        td2 td2Var = this.e;
        int[] iArr = td2Var.K2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                ca7 ca7Var = td2Var.S5;
                if (ca7Var != null && ca7Var.P3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!td2Var.D2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = td2.Vd;
                            int i5 = i4 << 1;
                            float M = am.M(uma.T0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((td2Var.E6 && td2Var.L == null) || td2Var.F) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = td2.Vd;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (td2Var.F) {
                                i2 = Math.min(5, uma.T0);
                            } else {
                                i2 = uma.T0;
                            }
                            float M2 = am.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = td2.Vd;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !td2Var.J && (u97Var = td2Var.L) == null && (u97Var == null || ((zd2Var = td2Var.w2) != null && zd2Var.b))) {
                    this.c.moveTo(rectF.left + am.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + am.M(6.0f), (rectF.bottom - am.M(6.0f)) - am.M(5.0f));
                    RectF rectF2 = am.P;
                    rectF2.set(rectF.left + am.M(-7.0f), rectF.bottom - am.M(23.0f), rectF.left + am.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = td2.Vd;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, td2.Vd, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = am.M(6.0f);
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
        path.addCircle(centerX, centerY, am.M(f), Path.Direction.CW);
    }
}
