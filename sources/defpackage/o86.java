package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class o86 extends ng0 {
    @Override
    public final n86 h(pl1 pl1Var) {
        return new n86(pl1Var, true, null);
    }

    @Override
    public final void k(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o86.k(android.graphics.Canvas):void");
    }

    @Override
    public final void n(Canvas canvas) {
        float f;
        boolean z;
        ArrayList arrayList;
        int i;
        int i2;
        float f2;
        ArrayList arrayList2;
        int i3;
        float f3;
        float f4;
        getMeasuredHeight();
        getMeasuredHeight();
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        ql1 ql1Var = this.i0;
        if (ql1Var != null) {
            float[] fArr = ql1Var.b;
            if (fArr.length < 2) {
                f = 1.0f;
            } else {
                f = fArr[1] * this.D0;
            }
            int i4 = 0;
            while (i4 < size) {
                n86 n86Var = (n86) arrayList3.get(i4);
                boolean z2 = n86Var.n;
                Paint paint = n86Var.b;
                float[] fArr2 = n86Var.l;
                float f5 = 0.0f;
                if (!z2 && n86Var.o == 0.0f) {
                    arrayList = arrayList3;
                    i = size;
                    i2 = i4;
                } else {
                    n86Var.e.reset();
                    int length = this.i0.b.length;
                    long[] jArr = n86Var.a.a;
                    n86Var.f.reset();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        z = ng0.B1;
                        if (i5 >= length) {
                            break;
                        }
                        int i7 = i4;
                        long j = jArr[i5];
                        if (j < 0) {
                            arrayList2 = arrayList3;
                            i3 = size;
                            f2 = f5;
                        } else {
                            f2 = f5;
                            ql1 ql1Var2 = this.i0;
                            arrayList2 = arrayList3;
                            float f6 = ql1Var2.b[i5] * this.D0;
                            if (ng0.C1) {
                                f4 = this.k0;
                                f3 = this.l0;
                                i3 = size;
                            } else {
                                i3 = size;
                                float f7 = (float) ql1Var2.e;
                                f3 = (float) ql1Var2.f;
                                f4 = f7;
                            }
                            float f8 = (1.0f - ((((float) j) - f3) / (f4 - f3))) * this.C0;
                            if (z) {
                                if (i6 == 0) {
                                    float f9 = f / 2.0f;
                                    fArr2[i6] = f6 - f9;
                                    fArr2[i6 + 1] = f8;
                                    float f10 = f6 + f9;
                                    fArr2[i6 + 2] = f10;
                                    fArr2[i6 + 3] = f8;
                                    int i8 = i6 + 5;
                                    fArr2[i6 + 4] = f10;
                                    i6 += 6;
                                    fArr2[i8] = f8;
                                } else if (i5 == length - 1) {
                                    float f11 = f / 2.0f;
                                    float f12 = f6 - f11;
                                    fArr2[i6] = f12;
                                    fArr2[i6 + 1] = f8;
                                    fArr2[i6 + 2] = f12;
                                    fArr2[i6 + 3] = f8;
                                    float f13 = f6 + f11;
                                    fArr2[i6 + 4] = f13;
                                    fArr2[i6 + 5] = f8;
                                    fArr2[i6 + 6] = f13;
                                    fArr2[i6 + 7] = f8;
                                    int i9 = i6 + 9;
                                    fArr2[i6 + 8] = f13;
                                    i6 += 10;
                                    fArr2[i9] = f2;
                                } else {
                                    float f14 = f / 2.0f;
                                    float f15 = f6 - f14;
                                    fArr2[i6] = f15;
                                    fArr2[i6 + 1] = f8;
                                    fArr2[i6 + 2] = f15;
                                    fArr2[i6 + 3] = f8;
                                    float f16 = f6 + f14;
                                    fArr2[i6 + 4] = f16;
                                    fArr2[i6 + 5] = f8;
                                    int i10 = i6 + 7;
                                    fArr2[i6 + 6] = f16;
                                    i6 += 8;
                                    fArr2[i10] = f8;
                                }
                            } else {
                                Path path = n86Var.e;
                                float f17 = f6 - (f / 2.0f);
                                if (i5 == 0) {
                                    path.moveTo(f17, f8);
                                } else {
                                    path.lineTo(f17, f8);
                                }
                                n86Var.e.lineTo((f / 2.0f) + f6, f8);
                            }
                        }
                        i5++;
                        i4 = i7;
                        f5 = f2;
                        arrayList3 = arrayList2;
                        size = i3;
                    }
                    arrayList = arrayList3;
                    i = size;
                    i2 = i4;
                    float f18 = f5;
                    n86Var.j = i6;
                    if (n86Var.n || n86Var.o != f18) {
                        paint.setAlpha((int) (n86Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr2, 0, n86Var.j, paint);
                        } else {
                            canvas.drawPath(n86Var.e, paint);
                        }
                    }
                }
                i4 = i2 + 1;
                arrayList3 = arrayList;
                size = i;
            }
        }
    }

    @Override
    public final void t() {
        this.Q0 = true;
        super.t();
    }
}
