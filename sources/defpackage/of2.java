package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class of2 extends tf2 {
    public final boolean d;
    public final wf2 e;

    public of2(wf2 wf2Var, int i) {
        this.e = wf2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        nh7 nh7Var;
        cg2 cg2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        wf2 wf2Var = this.e;
        int[] iArr = wf2Var.O2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                vh7 vh7Var = wf2Var.W5;
                if (vh7Var != null && vh7Var.a4()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!wf2Var.H2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = wf2.Ee;
                            int i5 = i4 << 1;
                            float M = an.M(pxa.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((wf2Var.I6 && wf2Var.O == null) || wf2Var.I) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = wf2.Ee;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (wf2Var.I) {
                                i2 = Math.min(5, pxa.U0);
                            } else {
                                i2 = pxa.U0;
                            }
                            float M2 = an.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = wf2.Ee;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !wf2Var.M && (nh7Var = wf2Var.O) == null && (nh7Var == null || ((cg2Var = wf2Var.A2) != null && cg2Var.b))) {
                    this.c.moveTo(rectF.left + an.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + an.M(6.0f), (rectF.bottom - an.M(6.0f)) - an.M(5.0f));
                    RectF rectF2 = an.P;
                    rectF2.set(rectF.left + an.M(-7.0f), rectF.bottom - an.M(23.0f), rectF.left + an.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = wf2.Ee;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, wf2.Ee, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = an.M(6.0f);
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
        path.addCircle(centerX, centerY, an.M(f), Path.Direction.CW);
    }
}
