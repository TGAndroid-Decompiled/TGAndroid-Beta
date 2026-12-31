package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
public final class kta extends hh0 {
    public long[] H1;

    public kta(Context context, wue wueVar) {
        super(context, wueVar);
        this.A0 = true;
        this.B0 = true;
    }

    @Override
    public final void C(int i, int i2) {
        float f;
        int b;
        ll1 ll1Var = this.l0;
        if (ll1Var != null) {
            int i3 = this.w0;
            float f2 = this.K0;
            float f3 = (this.k0.k * f2) - hh0.o1;
            jta jtaVar = (jta) ll1Var;
            float[] fArr = jtaVar.b;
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
                b = jtaVar.a.length - 1;
                this.w0 = b;
            } else {
                b = jtaVar.b(f4, this.J, this.K);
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
                fh0 fh0Var = this.U0;
                if (fh0Var != null) {
                    getSelectedDate();
                    f4b f4bVar = (f4b) ((uv9) fh0Var).b;
                    f4bVar.f();
                    f4bVar.b.x0.d(false, false);
                }
                invalidate();
                B();
            }
        }
    }

    @Override
    public final void K() {
        if (hh0.F1) {
            int length = ((jta) this.l0).a.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = 0;
            for (int i = 0; i < length; i++) {
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    lta ltaVar = (lta) arrayList.get(i2);
                    if (ltaVar.n) {
                        j2 += ltaVar.a.a[i];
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
                    ValueAnimator e = hh0.e(this.n0, this.p0, new vf0(this, (byte) 13));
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
    public final c86 h(kl1 kl1Var) {
        return new lta(kl1Var, this.a1);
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
        ll1 ll1Var = this.l0;
        if (ll1Var == null) {
            return;
        }
        float f7 = this.J0;
        rl1 rl1Var = this.k0;
        float f8 = rl1Var.l;
        float f9 = rl1Var.k;
        float f10 = f7 / (f8 - f9);
        float f11 = hh0.o1;
        float f12 = (f9 * f10) - f11;
        float[] fArr = ((jta) ll1Var).b;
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
        int min = Math.min(((jta) this.l0).b.length - 1, this.K + i4 + 2);
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((c86) arrayList.get(i6)).j = 0;
            i6++;
        }
        canvas2.save();
        byte b = this.C0;
        float f15 = 0.0f;
        if (b == 2) {
            this.j0 = true;
            this.z0 = 0.0f;
            w9f w9fVar = this.D0;
            float f16 = w9fVar.f;
            f4 = 1.0f - f16;
            f3 = 2.0f;
            canvas2.scale((f16 * 2.0f) + 1.0f, 1.0f, w9fVar.d, w9fVar.e);
        } else {
            f3 = 2.0f;
            if (b == 1) {
                w9f w9fVar2 = this.D0;
                float f17 = w9fVar2.f;
                canvas2.scale(f17, 1.0f, w9fVar2.d, w9fVar2.e);
                f4 = f17;
            } else if (b == 3) {
                f4 = this.D0.f;
            } else {
                f4 = 1.0f;
            }
        }
        z = (this.w0 < 0 || !this.y0) ? false : false;
        while (true) {
            i = hh0.r1;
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
                    c86 c86Var = (c86) arrayList.get(i7);
                    if (!c86Var.n && c86Var.o == f6) {
                        i2 = min;
                        i3 = max;
                    } else {
                        long[] jArr = c86Var.a.a;
                        float f19 = (((f10 - f2) * ((jta) this.l0).b[max]) + (f2 / f3)) - f12;
                        i2 = min;
                        i3 = max;
                        float measuredHeight = (((float) jArr[i3]) / this.w) * ((getMeasuredHeight() - this.s) - i) * c86Var.o;
                        float measuredHeight2 = (getMeasuredHeight() - this.s) - measuredHeight;
                        float[] fArr2 = c86Var.k;
                        int i8 = c86Var.j;
                        int i9 = i8 + 1;
                        c86Var.j = i9;
                        fArr2[i8] = f19;
                        int i10 = i8 + 2;
                        c86Var.j = i10;
                        fArr2[i9] = measuredHeight2 - f18;
                        int i11 = i8 + 3;
                        c86Var.j = i11;
                        fArr2[i10] = f19;
                        c86Var.j = i8 + 4;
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
            lta ltaVar = (lta) arrayList.get(i12);
            if (!z && !this.j0) {
                paint = ltaVar.c;
            } else {
                paint = ltaVar.q;
            }
            if (z) {
                f5 = 255.0f;
                ltaVar.q.setColor(en2.f(this.z0, ltaVar.m, ltaVar.r));
            } else {
                f5 = 255.0f;
            }
            if (this.j0) {
                ltaVar.q.setColor(en2.f(1.0f, ltaVar.m, ltaVar.r));
            }
            paint.setAlpha((int) (f4 * f5));
            paint.setStrokeWidth(f);
            canvas2.drawLines(ltaVar.k, 0, ltaVar.j, paint);
        }
        if (z) {
            int i13 = 0;
            float f21 = f20;
            while (i13 < arrayList.size()) {
                c86 c86Var2 = (c86) arrayList.get(i13);
                boolean z2 = c86Var2.n;
                Paint paint2 = c86Var2.c;
                if (z2 || c86Var2.o != f20) {
                    long[] jArr2 = c86Var2.a.a;
                    float[] fArr3 = ((jta) this.l0).b;
                    int i14 = this.w0;
                    float f22 = (((f10 - f2) * fArr3[i14]) + (f2 / f3)) - f12;
                    float measuredHeight3 = (((float) jArr2[i14]) / this.w) * ((getMeasuredHeight() - this.s) - i) * c86Var2.o;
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
        ll1 ll1Var;
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        ll1 ll1Var2 = this.l0;
        if (ll1Var2 != null) {
            int length = ((jta) ll1Var2).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((c86) arrayList.get(i2)).j = 0;
            }
            char c2 = 1;
            int h = loa.h(length, 200.0f, 1);
            long[] jArr = this.H1;
            if (jArr == null || jArr.length < size) {
                this.H1 = new long[size];
            }
            int i3 = 0;
            while (true) {
                ll1Var = this.l0;
                if (i3 >= length) {
                    break;
                }
                float f5 = ((jta) ll1Var).b[i3] * this.G0;
                int i4 = i;
                while (true) {
                    f2 = 0.0f;
                    if (i4 >= size) {
                        break;
                    }
                    c86 c86Var = (c86) arrayList.get(i4);
                    if (c86Var.n || c86Var.o != 0.0f) {
                        long j = c86Var.a.a[i3];
                        long[] jArr2 = this.H1;
                        if (j > jArr2[i4]) {
                            jArr2[i4] = j;
                        }
                    }
                    i4++;
                }
                if (i3 % h == 0) {
                    int i5 = i;
                    float f6 = 0.0f;
                    while (i5 < size) {
                        c86 c86Var2 = (c86) arrayList.get(i5);
                        if (!c86Var2.n && c86Var2.o == f2) {
                            c = c2;
                            f4 = f5;
                        } else {
                            if (hh0.F1) {
                                f3 = this.n0;
                            } else {
                                f3 = (float) ((jta) this.l0).e;
                            }
                            long[] jArr3 = this.H1;
                            char c3 = c2;
                            f4 = f5;
                            float f7 = (((float) jArr3[i5]) / f3) * c86Var2.o;
                            float f8 = this.F0;
                            float f9 = f7 * f8;
                            float[] fArr = c86Var2.k;
                            int i6 = c86Var2.j;
                            c = c3;
                            int i7 = i6 + 1;
                            c86Var2.j = i7;
                            fArr[i6] = f4;
                            int i8 = i6 + 2;
                            c86Var2.j = i8;
                            fArr[i7] = (f8 - f9) - f6;
                            int i9 = i6 + 3;
                            c86Var2.j = i9;
                            fArr[i8] = f4;
                            c86Var2.j = i6 + 4;
                            fArr[i9] = f8 - f6;
                            f6 += f9;
                            jArr3[i5] = 0;
                        }
                        i5++;
                        f5 = f4;
                        c2 = c;
                        f2 = 0.0f;
                    }
                }
                i3++;
                c2 = c2;
                i = 0;
            }
            char c4 = c2;
            float[] fArr2 = ((jta) ll1Var).b;
            if (fArr2.length < 2) {
                f = 1.0f;
            } else {
                f = this.G0 * fArr2[c4];
            }
            for (int i10 = 0; i10 < size; i10++) {
                c86 c86Var3 = (c86) arrayList.get(i10);
                Paint paint = c86Var3.c;
                paint.setStrokeWidth(h * f);
                paint.setAlpha(255);
                canvas.drawLines(c86Var3.k, 0, c86Var3.j, paint);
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
                l(canvas, (ol1) arrayList.get(i2));
                p(canvas, (ol1) arrayList.get(this.r0));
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
        return ((jta) this.l0).m.a0(i, i2);
    }

    @Override
    public final void u() {
        super.u();
        this.n0 = 0.0f;
        int length = ((jta) this.l0).a.length;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                lta ltaVar = (lta) arrayList.get(i2);
                if (ltaVar.n) {
                    j += ltaVar.a.a[i];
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
        int length = ((kl1) ((jta) this.l0).d.get(0)).a.length;
        int size = ((jta) this.l0).d.size();
        ((jta) this.l0).l = new long[length];
        int i = 0;
        while (true) {
            ll1 ll1Var = this.l0;
            if (i < length) {
                ((jta) ll1Var).l[i] = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (((lta) this.d.get(i2)).n) {
                        ll1 ll1Var2 = this.l0;
                        long[] jArr = ((jta) ll1Var2).l;
                        jArr[i] = jArr[i] + ((kl1) ((jta) ll1Var2).d.get(i2)).a[i];
                    }
                }
                i++;
            } else {
                ((jta) ll1Var).m = new k49(((jta) ll1Var).l);
                super.z();
                return;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
    }
}
