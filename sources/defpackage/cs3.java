package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
public final class cs3 extends xg0 {
    @Override
    public final void K() {
        if (xg0.C1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((ga6) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ga6 ga6Var = (ga6) obj;
                if (ga6Var.n) {
                    long j2 = ga6Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = ((float) j) * ((bs3) this.i0).l[1];
            }
            if (j > 0) {
                float f = (float) j;
                if (f != this.m0) {
                    this.m0 = f;
                    Animator animator = this.e0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = xg0.e(this.k0, this.m0, new kf0(this, (byte) 5));
                    this.e0 = e;
                    e.start();
                }
            }
        }
    }

    @Override
    public final am1 f(long j, int i, long j2) {
        float[] fArr = ((bs3) this.i0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            char c = 0;
            if (fArr[0] == 1.0f) {
                c = 1;
            }
            f = fArr[c];
        }
        return new am1(j, j2, this.Q0, f, i, this.O, this.P);
    }

    @Override
    public final ga6 h(wl1 wl1Var) {
        return new ga6(wl1Var, false, this.X0);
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
        int i5 = xg0.r1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.C0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.i0 != null) {
            int i7 = 0;
            while (i7 < size) {
                ga6 ga6Var = (ga6) arrayList3.get(i7);
                boolean z2 = ga6Var.n;
                float[] fArr = ga6Var.l;
                Paint paint = ga6Var.b;
                float f2 = 0.0f;
                if (!z2 && ga6Var.o == 0.0f) {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                } else {
                    ga6Var.e.reset();
                    int length = ((bs3) this.i0).b.length;
                    long[] jArr = ga6Var.a.a;
                    ga6Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = xg0.B1;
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
                            bs3 bs3Var = (bs3) this.i0;
                            i3 = i6;
                            float f4 = this.D0 * bs3Var.b[i8];
                            if (xg0.C1) {
                                arrayList2 = arrayList3;
                                f = this.k0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = (float) bs3Var.e;
                            }
                            float f5 = (1.0f - ((((float) j) * bs3Var.l[i7]) / f)) * (i3 - i4);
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
                                Path path = ga6Var.e;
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
                    ga6Var.j = i9;
                    if (ga6Var.n || ga6Var.o != f6) {
                        paint.setAlpha((int) (ga6Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, ga6Var.j, paint);
                        } else {
                            canvas.drawPath(ga6Var.e, paint);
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
            dm1 dm1Var = this.h0;
            float f2 = dm1Var.l;
            float f3 = dm1Var.k;
            float f4 = f / (f2 - f3);
            float f5 = (((bs3) this.i0).b[i] * f4) - ((f3 * f4) - xg0.l1);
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
                    ga6 ga6Var = (ga6) arrayList.get(i3);
                    boolean z = ga6Var.n;
                    Paint paint2 = ga6Var.d;
                    if (z || ga6Var.o != 0.0f) {
                        float f6 = ((float) ga6Var.a.a[this.t0]) * ((bs3) this.i0).l[this.o0];
                        float f7 = this.x;
                        float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - xg0.o1));
                        paint2.setAlpha((int) (ga6Var.o * 255.0f * this.w0));
                        Paint paint3 = this.T;
                        paint3.setAlpha((int) (ga6Var.o * 255.0f * this.w0));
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
    public final void p(android.graphics.Canvas r22, defpackage.am1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs3.p(android.graphics.Canvas, am1):void");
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
            if (((ga6) arrayList.get(i3)).n) {
                j = ((float) ((wl1) ((bs3) this.i0).d.get(i3)).b.J(i, i2)) * ((bs3) this.i0).l[i3];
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
            if (((ga6) arrayList.get(i3)).n) {
                j = (int) (((float) ((wl1) ((bs3) this.i0).d.get(i3)).b.N(i, i2)) * ((bs3) this.i0).l[i3]);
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
