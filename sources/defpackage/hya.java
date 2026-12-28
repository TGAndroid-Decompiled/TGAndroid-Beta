package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
public final class hya extends nh0 {
    public long[] H1;

    public hya(Context context, wie wieVar) {
        super(context, wieVar);
        this.A0 = true;
        this.B0 = true;
    }

    @Override
    public final void C(int i, int i2) {
        float f;
        int b;
        dm1 dm1Var = this.l0;
        if (dm1Var != null) {
            int i3 = this.w0;
            float f2 = this.K0;
            float f3 = (this.k0.k * f2) - nh0.o1;
            gya gyaVar = (gya) dm1Var;
            float[] fArr = gyaVar.b;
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
                b = gyaVar.a.length - 1;
                this.w0 = b;
            } else {
                b = gyaVar.b(f4, this.J, this.K);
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
                lh0 lh0Var = this.U0;
                if (lh0Var != null) {
                    getSelectedDate();
                    k9b k9bVar = (k9b) ((saa) lh0Var).b;
                    k9bVar.f();
                    k9bVar.b.x0.d(false, false);
                }
                invalidate();
                B();
            }
        }
    }

    @Override
    public final void K() {
        if (nh0.F1) {
            int length = ((gya) this.l0).a.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = 0;
            for (int i = 0; i < length; i++) {
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    iya iyaVar = (iya) arrayList.get(i2);
                    if (iyaVar.n) {
                        j2 += iyaVar.a.a[i];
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
                    ValueAnimator e = nh0.e(this.n0, this.p0, new bg0(this, (byte) 13));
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
    public final jb6 h(cm1 cm1Var) {
        return new iya(cm1Var, this.a1);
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
        dm1 dm1Var = this.l0;
        if (dm1Var == null) {
            return;
        }
        float f7 = this.J0;
        jm1 jm1Var = this.k0;
        float f8 = jm1Var.l;
        float f9 = jm1Var.k;
        float f10 = f7 / (f8 - f9);
        float f11 = nh0.o1;
        float f12 = (f9 * f10) - f11;
        float[] fArr = ((gya) dm1Var).b;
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
        int min = Math.min(((gya) this.l0).b.length - 1, this.K + i4 + 2);
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((jb6) arrayList.get(i6)).j = 0;
            i6++;
        }
        canvas2.save();
        byte b = this.C0;
        float f15 = 0.0f;
        if (b == 2) {
            this.j0 = true;
            this.z0 = 0.0f;
            jye jyeVar = this.D0;
            float f16 = jyeVar.f;
            f4 = 1.0f - f16;
            f3 = 2.0f;
            canvas2.scale((f16 * 2.0f) + 1.0f, 1.0f, jyeVar.d, jyeVar.e);
        } else {
            f3 = 2.0f;
            if (b == 1) {
                jye jyeVar2 = this.D0;
                float f17 = jyeVar2.f;
                canvas2.scale(f17, 1.0f, jyeVar2.d, jyeVar2.e);
                f4 = f17;
            } else if (b == 3) {
                f4 = this.D0.f;
            } else {
                f4 = 1.0f;
            }
        }
        z = (this.w0 < 0 || !this.y0) ? false : false;
        while (true) {
            i = nh0.r1;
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
                    jb6 jb6Var = (jb6) arrayList.get(i7);
                    if (!jb6Var.n && jb6Var.o == f6) {
                        i2 = min;
                        i3 = max;
                    } else {
                        long[] jArr = jb6Var.a.a;
                        float f19 = (((f10 - f2) * ((gya) this.l0).b[max]) + (f2 / f3)) - f12;
                        i2 = min;
                        i3 = max;
                        float measuredHeight = (((float) jArr[i3]) / this.w) * ((getMeasuredHeight() - this.s) - i) * jb6Var.o;
                        float measuredHeight2 = (getMeasuredHeight() - this.s) - measuredHeight;
                        float[] fArr2 = jb6Var.k;
                        int i8 = jb6Var.j;
                        int i9 = i8 + 1;
                        jb6Var.j = i9;
                        fArr2[i8] = f19;
                        int i10 = i8 + 2;
                        jb6Var.j = i10;
                        fArr2[i9] = measuredHeight2 - f18;
                        int i11 = i8 + 3;
                        jb6Var.j = i11;
                        fArr2[i10] = f19;
                        jb6Var.j = i8 + 4;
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
            iya iyaVar = (iya) arrayList.get(i12);
            if (!z && !this.j0) {
                paint = iyaVar.c;
            } else {
                paint = iyaVar.q;
            }
            if (z) {
                f5 = 255.0f;
                iyaVar.q.setColor(ro2.f(this.z0, iyaVar.m, iyaVar.r));
            } else {
                f5 = 255.0f;
            }
            if (this.j0) {
                iyaVar.q.setColor(ro2.f(1.0f, iyaVar.m, iyaVar.r));
            }
            paint.setAlpha((int) (f4 * f5));
            paint.setStrokeWidth(f);
            canvas2.drawLines(iyaVar.k, 0, iyaVar.j, paint);
        }
        if (z) {
            int i13 = 0;
            float f21 = f20;
            while (i13 < arrayList.size()) {
                jb6 jb6Var2 = (jb6) arrayList.get(i13);
                boolean z2 = jb6Var2.n;
                Paint paint2 = jb6Var2.c;
                if (z2 || jb6Var2.o != f20) {
                    long[] jArr2 = jb6Var2.a.a;
                    float[] fArr3 = ((gya) this.l0).b;
                    int i14 = this.w0;
                    float f22 = (((f10 - f2) * fArr3[i14]) + (f2 / f3)) - f12;
                    float measuredHeight3 = (((float) jArr2[i14]) / this.w) * ((getMeasuredHeight() - this.s) - i) * jb6Var2.o;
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
        dm1 dm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        dm1 dm1Var2 = this.l0;
        if (dm1Var2 != null) {
            int length = ((gya) dm1Var2).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jb6) arrayList.get(i2)).j = 0;
            }
            char c2 = 1;
            int e = g59.e(length, 200.0f, 1);
            long[] jArr = this.H1;
            if (jArr == null || jArr.length < size) {
                this.H1 = new long[size];
            }
            int i3 = 0;
            while (true) {
                dm1Var = this.l0;
                if (i3 >= length) {
                    break;
                }
                float f5 = ((gya) dm1Var).b[i3] * this.G0;
                int i4 = i;
                while (true) {
                    f2 = 0.0f;
                    if (i4 >= size) {
                        break;
                    }
                    jb6 jb6Var = (jb6) arrayList.get(i4);
                    if (jb6Var.n || jb6Var.o != 0.0f) {
                        long j = jb6Var.a.a[i3];
                        long[] jArr2 = this.H1;
                        if (j > jArr2[i4]) {
                            jArr2[i4] = j;
                        }
                    }
                    i4++;
                }
                if (i3 % e == 0) {
                    int i5 = i;
                    float f6 = 0.0f;
                    while (i5 < size) {
                        jb6 jb6Var2 = (jb6) arrayList.get(i5);
                        if (!jb6Var2.n && jb6Var2.o == f2) {
                            c = c2;
                            f4 = f5;
                        } else {
                            if (nh0.F1) {
                                f3 = this.n0;
                            } else {
                                f3 = (float) ((gya) this.l0).e;
                            }
                            long[] jArr3 = this.H1;
                            char c3 = c2;
                            f4 = f5;
                            float f7 = (((float) jArr3[i5]) / f3) * jb6Var2.o;
                            float f8 = this.F0;
                            float f9 = f7 * f8;
                            float[] fArr = jb6Var2.k;
                            int i6 = jb6Var2.j;
                            c = c3;
                            int i7 = i6 + 1;
                            jb6Var2.j = i7;
                            fArr[i6] = f4;
                            int i8 = i6 + 2;
                            jb6Var2.j = i8;
                            fArr[i7] = (f8 - f9) - f6;
                            int i9 = i6 + 3;
                            jb6Var2.j = i9;
                            fArr[i8] = f4;
                            jb6Var2.j = i6 + 4;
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
            float[] fArr2 = ((gya) dm1Var).b;
            if (fArr2.length < 2) {
                f = 1.0f;
            } else {
                f = this.G0 * fArr2[c4];
            }
            for (int i10 = 0; i10 < size; i10++) {
                jb6 jb6Var3 = (jb6) arrayList.get(i10);
                Paint paint = jb6Var3.c;
                paint.setStrokeWidth(e * f);
                paint.setAlpha(255);
                canvas.drawLines(jb6Var3.k, 0, jb6Var3.j, paint);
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
                l(canvas, (gm1) arrayList.get(i2));
                p(canvas, (gm1) arrayList.get(this.r0));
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
        return ((gya) this.l0).m.l(i, i2);
    }

    @Override
    public final void u() {
        super.u();
        this.n0 = 0.0f;
        int length = ((gya) this.l0).a.length;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                iya iyaVar = (iya) arrayList.get(i2);
                if (iyaVar.n) {
                    j += iyaVar.a.a[i];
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
        int length = ((cm1) ((gya) this.l0).d.get(0)).a.length;
        int size = ((gya) this.l0).d.size();
        ((gya) this.l0).l = new long[length];
        int i = 0;
        while (true) {
            dm1 dm1Var = this.l0;
            if (i < length) {
                ((gya) dm1Var).l[i] = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (((iya) this.d.get(i2)).n) {
                        dm1 dm1Var2 = this.l0;
                        long[] jArr = ((gya) dm1Var2).l;
                        jArr[i] = jArr[i] + ((cm1) ((gya) dm1Var2).d.get(i2)).a[i];
                    }
                }
                i++;
            } else {
                ((gya) dm1Var).m = new ck9(((gya) dm1Var).l);
                super.z();
                return;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
    }
}
