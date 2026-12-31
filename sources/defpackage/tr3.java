package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class tr3 extends hh0 {
    @Override
    public final void K() {
        if (hh0.F1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((c86) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c86 c86Var = (c86) obj;
                if (c86Var.n) {
                    long j2 = c86Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = ((float) j) * ((sr3) this.l0).l[1];
            }
            if (j > 0) {
                float f = (float) j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = hh0.e(this.n0, this.p0, new vf0(this, (byte) 4));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override
    public final ol1 f(long j, int i, long j2) {
        float[] fArr = ((sr3) this.l0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            char c = 0;
            if (fArr[0] == 1.0f) {
                c = 1;
            }
            f = fArr[c];
        }
        return new ol1(j, j2, this.T0, f, i, this.R, this.S);
    }

    @Override
    public final c86 h(kl1 kl1Var) {
        return new c86(kl1Var, false, this.a1);
    }

    @Override
    public final void n(Canvas canvas) {
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f;
        int measuredHeight = getMeasuredHeight();
        int i5 = hh0.u1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i7 = 0;
            while (i7 < size) {
                c86 c86Var = (c86) arrayList3.get(i7);
                boolean z2 = c86Var.n;
                float[] fArr = c86Var.l;
                Paint paint = c86Var.b;
                float f2 = 0.0f;
                if (!z2 && c86Var.o == 0.0f) {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                } else {
                    c86Var.e.reset();
                    int length = ((sr3) this.l0).b.length;
                    long[] jArr = c86Var.a.a;
                    c86Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = hh0.E1;
                        if (i8 >= length) {
                            break;
                        }
                        float f3 = f2;
                        long[] jArr2 = jArr;
                        long j = jArr2[i8];
                        if (j < 0) {
                            i3 = i6;
                            arrayList2 = arrayList3;
                            i4 = measuredHeight2;
                        } else {
                            sr3 sr3Var = (sr3) this.l0;
                            i3 = i6;
                            float f4 = this.G0 * sr3Var.b[i8];
                            if (hh0.F1) {
                                arrayList2 = arrayList3;
                                f = this.n0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = (float) sr3Var.e;
                            }
                            float f5 = (1.0f - ((((float) j) * sr3Var.l[i7]) / f)) * (i3 - i4);
                            if (z) {
                                int i10 = i9 + 1;
                                if (i9 == 0) {
                                    fArr[i9] = f4;
                                    i9 += 2;
                                    fArr[i10] = f5;
                                } else {
                                    fArr[i9] = f4;
                                    fArr[i10] = f5;
                                    int i11 = i9 + 3;
                                    fArr[i9 + 2] = f4;
                                    i9 += 4;
                                    fArr[i11] = f5;
                                }
                            } else {
                                Path path = c86Var.e;
                                if (i8 == 0) {
                                    path.moveTo(f4, f5);
                                } else {
                                    path.lineTo(f4, f5);
                                }
                            }
                        }
                        i8++;
                        f2 = f3;
                        jArr = jArr2;
                        i6 = i3;
                        arrayList3 = arrayList2;
                        measuredHeight2 = i4;
                    }
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                    float f6 = f2;
                    c86Var.j = i9;
                    if (c86Var.n || c86Var.o != f6) {
                        paint.setAlpha((int) (c86Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, c86Var.j, paint);
                        } else {
                            canvas.drawPath(c86Var.e, paint);
                        }
                    }
                }
                i7++;
                i6 = i;
                arrayList3 = arrayList;
                measuredHeight2 = i2;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
        int i = this.w0;
        if (i >= 0 && this.y0) {
            float f = this.J0;
            rl1 rl1Var = this.k0;
            float f2 = rl1Var.l;
            float f3 = rl1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (((sr3) this.l0).b[i] * f4) - ((f3 * f4) - hh0.o1);
            Paint paint = this.Q;
            paint.setAlpha((int) (this.r * this.z0));
            canvas.drawLine(f5, 0.0f, f5, this.L0.bottom, paint);
            ArrayList arrayList = this.d;
            this.q0 = arrayList.size();
            int i2 = 0;
            while (true) {
                this.r0 = i2;
                int i3 = this.r0;
                if (i3 < this.q0) {
                    c86 c86Var = (c86) arrayList.get(i3);
                    boolean z = c86Var.n;
                    Paint paint2 = c86Var.d;
                    if (z || c86Var.o != 0.0f) {
                        float f6 = ((float) c86Var.a.a[this.w0]) * ((sr3) this.l0).l[this.r0];
                        float f7 = this.x;
                        float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - hh0.r1));
                        paint2.setAlpha((int) (c86Var.o * 255.0f * this.z0));
                        Paint paint3 = this.W;
                        paint3.setAlpha((int) (c86Var.o * 255.0f * this.z0));
                        canvas.drawPoint(f5, measuredHeight, paint2);
                        canvas.drawPoint(f5, measuredHeight, paint3);
                    }
                    i2 = this.r0 + 1;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void p(android.graphics.Canvas r22, defpackage.ol1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr3.p(android.graphics.Canvas, ol1):void");
    }

    @Override
    public final long r(int i, int i2) {
        long j;
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (((c86) arrayList.get(i3)).n) {
                j = ((float) ((kl1) ((sr3) this.l0).d.get(i3)).b.a0(i, i2)) * ((sr3) this.l0).l[i3];
            } else {
                j = 0;
            }
            if (j > j2) {
                j2 = j;
            }
        }
        return j2;
    }

    @Override
    public final long s(int i, int i2) {
        long j;
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j2 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            if (((c86) arrayList.get(i3)).n) {
                j = (int) (((float) ((kl1) ((sr3) this.l0).d.get(i3)).b.l0(i, i2)) * ((sr3) this.l0).l[i3]);
            } else {
                j = 2147483647L;
            }
            if (j < j2) {
                j2 = j;
            }
        }
        return j2;
    }

    @Override
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
