package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class dq3 extends pf0 {
    @Override
    public final void K() {
        if (pf0.C1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((r56) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r56 r56Var = (r56) obj;
                if (r56Var.n) {
                    long j2 = r56Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = ((float) j) * ((cq3) this.i0).l[1];
            }
            if (j > 0) {
                float f = (float) j;
                if (f != this.m0) {
                    this.m0 = f;
                    Animator animator = this.e0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = pf0.e(this.k0, this.m0, new ce0(this, (byte) 5));
                    this.e0 = e;
                    e.start();
                }
            }
        }
    }

    @Override
    public final tk1 f(long j, int i, long j2) {
        float[] fArr = ((cq3) this.i0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            char c = 0;
            if (fArr[0] == 1.0f) {
                c = 1;
            }
            f = fArr[c];
        }
        return new tk1(j, j2, this.Q0, f, i, this.O, this.P);
    }

    @Override
    public final r56 h(pk1 pk1Var) {
        return new r56(pk1Var, false, this.X0);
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
        int i5 = pf0.r1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.C0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.i0 != null) {
            int i7 = 0;
            while (i7 < size) {
                r56 r56Var = (r56) arrayList3.get(i7);
                boolean z2 = r56Var.n;
                float[] fArr = r56Var.l;
                Paint paint = r56Var.b;
                float f2 = 0.0f;
                if (!z2 && r56Var.o == 0.0f) {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                } else {
                    r56Var.e.reset();
                    int length = ((cq3) this.i0).b.length;
                    long[] jArr = r56Var.a.a;
                    r56Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = pf0.B1;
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
                            cq3 cq3Var = (cq3) this.i0;
                            i3 = i6;
                            float f4 = this.D0 * cq3Var.b[i8];
                            if (pf0.C1) {
                                arrayList2 = arrayList3;
                                f = this.k0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = (float) cq3Var.e;
                            }
                            float f5 = (1.0f - ((((float) j) * cq3Var.l[i7]) / f)) * (i3 - i4);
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
                                Path path = r56Var.e;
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
                    r56Var.j = i9;
                    if (r56Var.n || r56Var.o != f6) {
                        paint.setAlpha((int) (r56Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, r56Var.j, paint);
                        } else {
                            canvas.drawPath(r56Var.e, paint);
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
        int i = this.t0;
        if (i >= 0 && this.v0) {
            float f = this.G0;
            wk1 wk1Var = this.h0;
            float f2 = wk1Var.l;
            float f3 = wk1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (((cq3) this.i0).b[i] * f4) - ((f3 * f4) - pf0.l1);
            Paint paint = this.N;
            paint.setAlpha((int) (this.r * this.w0));
            canvas.drawLine(f5, 0.0f, f5, this.I0.bottom, paint);
            ArrayList arrayList = this.d;
            this.n0 = arrayList.size();
            int i2 = 0;
            while (true) {
                this.o0 = i2;
                int i3 = this.o0;
                if (i3 < this.n0) {
                    r56 r56Var = (r56) arrayList.get(i3);
                    boolean z = r56Var.n;
                    Paint paint2 = r56Var.d;
                    if (z || r56Var.o != 0.0f) {
                        float f6 = ((float) r56Var.a.a[this.t0]) * ((cq3) this.i0).l[this.o0];
                        float f7 = this.x;
                        float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - pf0.o1));
                        paint2.setAlpha((int) (r56Var.o * 255.0f * this.w0));
                        Paint paint3 = this.T;
                        paint3.setAlpha((int) (r56Var.o * 255.0f * this.w0));
                        canvas.drawPoint(f5, measuredHeight, paint2);
                        canvas.drawPoint(f5, measuredHeight, paint3);
                    }
                    i2 = this.o0 + 1;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void p(android.graphics.Canvas r22, defpackage.tk1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq3.p(android.graphics.Canvas, tk1):void");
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
            if (((r56) arrayList.get(i3)).n) {
                j = ((float) ((pk1) ((cq3) this.i0).d.get(i3)).b.v0(i, i2)) * ((cq3) this.i0).l[i3];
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
            if (((r56) arrayList.get(i3)).n) {
                j = (int) (((float) ((pk1) ((cq3) this.i0).d.get(i3)).b.B0(i, i2)) * ((cq3) this.i0).l[i3]);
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
        this.Q0 = true;
        super.t();
    }
}
