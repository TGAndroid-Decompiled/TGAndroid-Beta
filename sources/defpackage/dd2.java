package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class dd2 extends jd2 {
    public final boolean d;
    public final ld2 e;

    public dd2(ld2 ld2Var, int i) {
        this.e = ld2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        l87 l87Var;
        rd2 rd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        ld2 ld2Var = this.e;
        int[] iArr = ld2Var.L2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                t87 t87Var = ld2Var.T5;
                if (t87Var != null && t87Var.O3()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!ld2Var.E2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = ld2.Md;
                            int i5 = i4 << 1;
                            float M = ol.M(mka.T0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((ld2Var.F6 && ld2Var.M == null) || ld2Var.G) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = ld2.Md;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (ld2Var.G) {
                                i2 = Math.min(5, mka.T0);
                            } else {
                                i2 = mka.T0;
                            }
                            float M2 = ol.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = ld2.Md;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !ld2Var.K && (l87Var = ld2Var.M) == null && (l87Var == null || ((rd2Var = ld2Var.x2) != null && rd2Var.b))) {
                    this.c.moveTo(rectF.left + ol.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + ol.M(6.0f), (rectF.bottom - ol.M(6.0f)) - ol.M(5.0f));
                    RectF rectF2 = ol.P;
                    rectF2.set(rectF.left + ol.M(-7.0f), rectF.bottom - ol.M(23.0f), rectF.left + ol.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = ld2.Md;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, ld2.Md, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = ol.M(6.0f);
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
        path.addCircle(centerX, centerY, ol.M(f), Path.Direction.CW);
    }
}
