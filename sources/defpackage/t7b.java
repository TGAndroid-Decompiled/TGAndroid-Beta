package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
public final class t7b extends ih0 {
    public long[] H1;

    public t7b(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.A0 = true;
        this.B0 = true;
    }

    @Override
    public final void C(int i, int i2) {
        float f;
        int b;
        wm1 wm1Var = this.l0;
        if (wm1Var != null) {
            int i3 = this.w0;
            float f2 = this.K0;
            float f3 = (this.k0.k * f2) - ih0.o1;
            s7b s7bVar = (s7b) wm1Var;
            float[] fArr = s7bVar.b;
            if (fArr.length < 2) {
                f = 1.0f;
            } else {
                f = fArr[1] * f2;
            }
            float f4 = (i + f3) / (f2 - f);
            if (f4 < 0.0f) {
                this.w0 = 0;
                b = 0;
            } else if (f4 > 1.0f) {
                b = s7bVar.a.length - 1;
                this.w0 = b;
            } else {
                b = s7bVar.b(f4, this.J, this.K);
                this.w0 = b;
                int i4 = this.K;
                if (b > i4) {
                    this.w0 = i4;
                    b = i4;
                }
                int i5 = this.J;
                if (b < i5) {
                    this.w0 = i5;
                    b = i5;
                }
            }
            if (i3 != b) {
                this.y0 = true;
                c(true);
                x(f3);
                gh0 gh0Var = this.U0;
                if (gh0Var != null) {
                    getSelectedDate();
                    yib yibVar = (yib) ((uva) gh0Var).b;
                    yibVar.f();
                    yibVar.b.x0.d(false, false);
                }
                invalidate();
                B();
            }
        }
    }

    @Override
    public final void K() {
        if (ih0.F1) {
            int length = ((s7b) this.l0).a.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = 0;
            for (int i = 0; i < length; i++) {
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    u7b u7bVar = (u7b) arrayList.get(i2);
                    if (u7bVar.n) {
                        j2 += u7bVar.a.a[i];
                    }
                }
                if (j2 > j) {
                    j = j2;
                }
            }
            if (j > 0) {
                float f = (float) j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = ih0.e(this.n0, this.p0, new wf0(this, (byte) 13));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override
    public float getMinDistance() {
        return 0.1f;
    }

    @Override
    public final lg6 h(vm1 vm1Var) {
        return new u7b(vm1Var, this.a1);
    }

    @Override
    public final void k(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        float f4;
        int i;
        Paint paint;
        float f5;
        float f6;
        int i2;
        int i3;
        Canvas canvas2 = canvas;
        wm1 wm1Var = this.l0;
        if (wm1Var == null) {
            return;
        }
        float f7 = this.J0;
        cn1 cn1Var = this.k0;
        float f8 = cn1Var.l;
        float f9 = cn1Var.k;
        float f10 = f7 / (f8 - f9);
        float f11 = ih0.o1;
        float f12 = (f9 * f10) - f11;
        float[] fArr = ((s7b) wm1Var).b;
        boolean z = true;
        if (fArr.length < 2) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            float f13 = fArr[1];
            float f14 = f13 * f10;
            f = (f10 - f14) * f13;
            f2 = f14;
        }
        int i4 = ((int) (f11 / f2)) + 1;
        int i5 = 0;
        int max = Math.max(0, (this.J - i4) - 2);
        int min = Math.min(((s7b) this.l0).b.length - 1, this.K + i4 + 2);
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((lg6) arrayList.get(i6)).j = 0;
            i6++;
        }
        canvas2.save();
        byte b = this.C0;
        float f15 = 0.0f;
        if (b == 2) {
            this.j0 = true;
            this.z0 = 0.0f;
            zlc zlcVar = this.D0;
            float f16 = zlcVar.f;
            f4 = 1.0f - f16;
            f3 = 2.0f;
            canvas2.scale((f16 * 2.0f) + 1.0f, 1.0f, zlcVar.d, zlcVar.e);
        } else {
            f3 = 2.0f;
            if (b == 1) {
                zlc zlcVar2 = this.D0;
                float f17 = zlcVar2.f;
                canvas2.scale(f17, 1.0f, zlcVar2.d, zlcVar2.e);
                f4 = f17;
            } else if (b == 3) {
                f4 = this.D0.f;
            } else {
                f4 = 1.0f;
            }
        }
        z = (this.w0 < 0 || !this.y0) ? false : false;
        while (true) {
            i = ih0.r1;
            if (max > min) {
                break;
            }
            if (this.w0 == max && z) {
                f6 = f15;
            } else {
                int i7 = i5;
                float f18 = f15;
                f6 = f18;
                while (i7 < arrayList.size()) {
                    lg6 lg6Var = (lg6) arrayList.get(i7);
                    if (!lg6Var.n && lg6Var.o == f6) {
                        i2 = min;
                        i3 = max;
                    } else {
                        long[] jArr = lg6Var.a.a;
                        float f19 = (((f10 - f2) * ((s7b) this.l0).b[max]) + (f2 / f3)) - f12;
                        i2 = min;
                        i3 = max;
                        float measuredHeight = (((float) jArr[i3]) / this.w) * ((getMeasuredHeight() - this.s) - i) * lg6Var.o;
                        float measuredHeight2 = (getMeasuredHeight() - this.s) - measuredHeight;
                        float[] fArr2 = lg6Var.k;
                        int i8 = lg6Var.j;
                        int i9 = i8 + 1;
                        lg6Var.j = i9;
                        fArr2[i8] = f19;
                        int i10 = i8 + 2;
                        lg6Var.j = i10;
                        fArr2[i9] = measuredHeight2 - f18;
                        int i11 = i8 + 3;
                        lg6Var.j = i11;
                        fArr2[i10] = f19;
                        lg6Var.j = i8 + 4;
                        fArr2[i11] = (getMeasuredHeight() - this.s) - f18;
                        f18 += measuredHeight;
                    }
                    i7++;
                    min = i2;
                    max = i3;
                }
            }
            max++;
            min = min;
            f15 = f6;
            i5 = 0;
        }
        float f20 = f15;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            u7b u7bVar = (u7b) arrayList.get(i12);
            if (!z && !this.j0) {
                paint = u7bVar.c;
            } else {
                paint = u7bVar.q;
            }
            if (z) {
                f5 = 255.0f;
                u7bVar.q.setColor(lq2.f(this.z0, u7bVar.m, u7bVar.r));
            } else {
                f5 = 255.0f;
            }
            if (this.j0) {
                u7bVar.q.setColor(lq2.f(1.0f, u7bVar.m, u7bVar.r));
            }
            paint.setAlpha((int) (f4 * f5));
            paint.setStrokeWidth(f);
            canvas2.drawLines(u7bVar.k, 0, u7bVar.j, paint);
        }
        if (z) {
            int i13 = 0;
            float f21 = f20;
            while (i13 < arrayList.size()) {
                lg6 lg6Var2 = (lg6) arrayList.get(i13);
                boolean z2 = lg6Var2.n;
                Paint paint2 = lg6Var2.c;
                if (z2 || lg6Var2.o != f20) {
                    long[] jArr2 = lg6Var2.a.a;
                    float[] fArr3 = ((s7b) this.l0).b;
                    int i14 = this.w0;
                    float f22 = (((f10 - f2) * fArr3[i14]) + (f2 / f3)) - f12;
                    float measuredHeight3 = (((float) jArr2[i14]) / this.w) * ((getMeasuredHeight() - this.s) - i) * lg6Var2.o;
                    paint2.setStrokeWidth(f);
                    paint2.setAlpha((int) (f4 * 255.0f));
                    canvas2.drawLine(f22, ((getMeasuredHeight() - this.s) - measuredHeight3) - f21, f22, (getMeasuredHeight() - this.s) - f21, paint2);
                    f21 += measuredHeight3;
                }
                i13++;
                canvas2 = canvas;
            }
        }
        canvas.restore();
    }

    @Override
    public final void n(Canvas canvas) {
        wm1 wm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        wm1 wm1Var2 = this.l0;
        if (wm1Var2 != null) {
            int length = ((s7b) wm1Var2).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((lg6) arrayList.get(i2)).j = 0;
            }
            char c2 = 1;
            int f5 = le9.f(length, 200.0f, 1);
            long[] jArr = this.H1;
            if (jArr == null || jArr.length < size) {
                this.H1 = new long[size];
            }
            int i3 = 0;
            while (true) {
                wm1Var = this.l0;
                if (i3 >= length) {
                    break;
                }
                float f6 = ((s7b) wm1Var).b[i3] * this.G0;
                int i4 = i;
                while (true) {
                    f2 = 0.0f;
                    if (i4 >= size) {
                        break;
                    }
                    lg6 lg6Var = (lg6) arrayList.get(i4);
                    if (lg6Var.n || lg6Var.o != 0.0f) {
                        long j = lg6Var.a.a[i3];
                        long[] jArr2 = this.H1;
                        if (j > jArr2[i4]) {
                            jArr2[i4] = j;
                        }
                    }
                    i4++;
                }
                if (i3 % f5 == 0) {
                    int i5 = i;
                    float f7 = 0.0f;
                    while (i5 < size) {
                        lg6 lg6Var2 = (lg6) arrayList.get(i5);
                        if (!lg6Var2.n && lg6Var2.o == f2) {
                            c = c2;
                            f4 = f6;
                        } else {
                            if (ih0.F1) {
                                f3 = this.n0;
                            } else {
                                f3 = (float) ((s7b) this.l0).e;
                            }
                            long[] jArr3 = this.H1;
                            char c3 = c2;
                            f4 = f6;
                            float f8 = (((float) jArr3[i5]) / f3) * lg6Var2.o;
                            float f9 = this.F0;
                            float f10 = f8 * f9;
                            float[] fArr = lg6Var2.k;
                            int i6 = lg6Var2.j;
                            c = c3;
                            int i7 = i6 + 1;
                            lg6Var2.j = i7;
                            fArr[i6] = f4;
                            int i8 = i6 + 2;
                            lg6Var2.j = i8;
                            fArr[i7] = (f9 - f10) - f7;
                            int i9 = i6 + 3;
                            lg6Var2.j = i9;
                            fArr[i8] = f4;
                            lg6Var2.j = i6 + 4;
                            fArr[i9] = f9 - f7;
                            f7 += f10;
                            jArr3[i5] = 0;
                        }
                        i5++;
                        f6 = f4;
                        c2 = c;
                        f2 = 0.0f;
                    }
                }
                i3++;
                c2 = c2;
                i = 0;
            }
            char c4 = c2;
            float[] fArr2 = ((s7b) wm1Var).b;
            if (fArr2.length < 2) {
                f = 1.0f;
            } else {
                f = this.G0 * fArr2[c4];
            }
            for (int i10 = 0; i10 < size; i10++) {
                lg6 lg6Var3 = (lg6) arrayList.get(i10);
                Paint paint = lg6Var3.c;
                paint.setStrokeWidth(f5 * f);
                paint.setAlpha(255);
                canvas.drawLines(lg6Var3.k, 0, lg6Var3.j, paint);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        F();
        k(canvas);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        while (true) {
            this.r0 = i;
            int i2 = this.r0;
            if (i2 < this.q0) {
                l(canvas, (zm1) arrayList.get(i2));
                p(canvas, (zm1) arrayList.get(this.r0));
                i = this.r0 + 1;
            } else {
                j(canvas);
                m(canvas);
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override
    public final long r(int i, int i2) {
        return ((s7b) this.l0).m.D(i, i2);
    }

    @Override
    public final void u() {
        super.u();
        this.n0 = 0.0f;
        int length = ((s7b) this.l0).a.length;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                u7b u7bVar = (u7b) arrayList.get(i2);
                if (u7bVar.n) {
                    j += u7bVar.a.a[i];
                }
            }
            float f = (float) j;
            if (f > this.n0) {
                this.n0 = f;
            }
        }
    }

    @Override
    public final void z() {
        int length = ((vm1) ((s7b) this.l0).d.get(0)).a.length;
        int size = ((s7b) this.l0).d.size();
        ((s7b) this.l0).l = new long[length];
        int i = 0;
        while (true) {
            wm1 wm1Var = this.l0;
            if (i < length) {
                ((s7b) wm1Var).l[i] = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (((u7b) this.d.get(i2)).n) {
                        wm1 wm1Var2 = this.l0;
                        long[] jArr = ((s7b) wm1Var2).l;
                        jArr[i] = jArr[i] + ((vm1) ((s7b) wm1Var2).d.get(i2)).a[i];
                    }
                }
                i++;
            } else {
                ((s7b) wm1Var).m = new iga(((s7b) wm1Var).l);
                super.z();
                return;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
    }
}
