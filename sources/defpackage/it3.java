package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class it3 extends nh0 {
    @Override
    public final void K() {
        if (nh0.F1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((jb6) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jb6 jb6Var = (jb6) obj;
                if (jb6Var.n) {
                    long j2 = jb6Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = ((float) j) * ((ht3) this.l0).l[1];
            }
            if (j > 0) {
                float f = (float) j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = nh0.e(this.n0, this.p0, new bg0(this, (byte) 4));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override
    public final gm1 f(long j, int i, long j2) {
        float[] fArr = ((ht3) this.l0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            char c = 0;
            if (fArr[0] == 1.0f) {
                c = 1;
            }
            f = fArr[c];
        }
        return new gm1(j, j2, this.T0, f, i, this.R, this.S);
    }

    @Override
    public final jb6 h(cm1 cm1Var) {
        return new jb6(cm1Var, false, this.a1);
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
        int i5 = nh0.u1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i7 = 0;
            while (i7 < size) {
                jb6 jb6Var = (jb6) arrayList3.get(i7);
                boolean z2 = jb6Var.n;
                float[] fArr = jb6Var.l;
                Paint paint = jb6Var.b;
                float f2 = 0.0f;
                if (!z2 && jb6Var.o == 0.0f) {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                } else {
                    jb6Var.e.reset();
                    int length = ((ht3) this.l0).b.length;
                    long[] jArr = jb6Var.a.a;
                    jb6Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = nh0.E1;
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
                            ht3 ht3Var = (ht3) this.l0;
                            i3 = i6;
                            float f4 = this.G0 * ht3Var.b[i8];
                            if (nh0.F1) {
                                arrayList2 = arrayList3;
                                f = this.n0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = (float) ht3Var.e;
                            }
                            float f5 = (1.0f - ((((float) j) * ht3Var.l[i7]) / f)) * (i3 - i4);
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
                                Path path = jb6Var.e;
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
                    jb6Var.j = i9;
                    if (jb6Var.n || jb6Var.o != f6) {
                        paint.setAlpha((int) (jb6Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, jb6Var.j, paint);
                        } else {
                            canvas.drawPath(jb6Var.e, paint);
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
            jm1 jm1Var = this.k0;
            float f2 = jm1Var.l;
            float f3 = jm1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (((ht3) this.l0).b[i] * f4) - ((f3 * f4) - nh0.o1);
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
                    jb6 jb6Var = (jb6) arrayList.get(i3);
                    boolean z = jb6Var.n;
                    Paint paint2 = jb6Var.d;
                    if (z || jb6Var.o != 0.0f) {
                        float f6 = ((float) jb6Var.a.a[this.w0]) * ((ht3) this.l0).l[this.r0];
                        float f7 = this.x;
                        float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - nh0.r1));
                        paint2.setAlpha((int) (jb6Var.o * 255.0f * this.z0));
                        Paint paint3 = this.W;
                        paint3.setAlpha((int) (jb6Var.o * 255.0f * this.z0));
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
    public final void p(android.graphics.Canvas r22, defpackage.gm1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it3.p(android.graphics.Canvas, gm1):void");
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
            if (((jb6) arrayList.get(i3)).n) {
                j = ((float) ((cm1) ((ht3) this.l0).d.get(i3)).b.l(i, i2)) * ((ht3) this.l0).l[i3];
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
            if (((jb6) arrayList.get(i3)).n) {
                j = (int) (((float) ((cm1) ((ht3) this.l0).d.get(i3)).b.n(i, i2)) * ((ht3) this.l0).l[i3]);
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
