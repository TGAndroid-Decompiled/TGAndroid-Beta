package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
public final class hd2 extends md2 {
    public final boolean d;
    public final pd2 e;

    public hd2(pd2 pd2Var, int i) {
        this.e = pd2Var;
        this.d = i;
    }

    @Override
    public final void a() {
        float f;
        boolean z;
        ub7 ub7Var;
        vd2 vd2Var;
        int i;
        int i2;
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.c.rewind();
        pd2 pd2Var = this.e;
        int[] iArr = pd2Var.O2;
        boolean z2 = this.d;
        int i3 = iArr[z2 ? 1 : 0];
        if (i3 != 3 && i3 != 4) {
            float f2 = 0.0f;
            if (i3 == 2) {
                dc7 dc7Var = pd2Var.W5;
                if (dc7Var != null && dc7Var.c4()) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i4 = 0; i4 < 4; i4++) {
                    if (!pd2Var.H2) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (i4 == i) {
                            float[] fArr = pd2.Se;
                            int i5 = i4 << 1;
                            float M = nm.M(apa.U0);
                            fArr[i5 + 1] = M;
                            fArr[i5] = M;
                        } else if (((pd2Var.I6 && pd2Var.O == null) || pd2Var.I) && (i4 == 2 || i4 == 3)) {
                            float[] fArr2 = pd2.Se;
                            int i6 = i4 << 1;
                            int i7 = i6 + 1;
                            if (pd2Var.I) {
                                i2 = Math.min(5, apa.U0);
                            } else {
                                i2 = apa.U0;
                            }
                            float M2 = nm.M(i2);
                            fArr2[i7] = M2;
                            fArr2[i6] = M2;
                        }
                    }
                    float[] fArr3 = pd2.Se;
                    int i8 = i4 << 1;
                    fArr3[i8 + 1] = 0.0f;
                    fArr3[i8] = 0.0f;
                }
                if (!z && !pd2Var.M && (ub7Var = pd2Var.O) == null && (ub7Var == null || ((vd2Var = pd2Var.A2) != null && vd2Var.b))) {
                    this.c.moveTo(rectF.left + nm.M(6.0f), rectF.top);
                    this.c.lineTo(rectF.left + nm.M(6.0f), (rectF.bottom - nm.M(6.0f)) - nm.M(5.0f));
                    RectF rectF2 = nm.P;
                    rectF2.set(rectF.left + nm.M(-7.0f), rectF.bottom - nm.M(23.0f), rectF.left + nm.M(6.0f), rectF.bottom);
                    this.c.arcTo(rectF2, 0.0f, 83.0f, false);
                    float f3 = rectF.right;
                    float[] fArr4 = pd2.Se;
                    float f4 = rectF.bottom;
                    rectF2.set(f3 - (fArr4[4] * 2.0f), f4 - (fArr4[5] * 2.0f), f3, f4);
                    this.c.arcTo(rectF2, 90.0f, -90.0f, false);
                    this.c.lineTo(rectF.right, rectF.top);
                    this.c.close();
                } else {
                    this.c.addRoundRect(rectF, pd2.Se, Path.Direction.CW);
                }
                this.c.close();
                return;
            }
            if (i3 == 0) {
                f2 = nm.M(6.0f);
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
        path.addCircle(centerX, centerY, nm.M(f), Path.Direction.CW);
    }
}
