package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
public final class j9b extends gi0 {
    public long[] H1;

    public j9b(Context context, krd krdVar) {
        super(context, krdVar);
        this.A0 = true;
        this.B0 = true;
    }

    @Override
    public final void C(int i, int i2) {
        float f;
        int b;
        on1 on1Var = this.l0;
        if (on1Var != null) {
            int i3 = this.w0;
            float f2 = this.K0;
            float f3 = (this.k0.k * f2) - gi0.o1;
            i9b i9bVar = (i9b) on1Var;
            float[] fArr = i9bVar.b;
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
                b = i9bVar.a.length - 1;
                this.w0 = b;
            } else {
                b = i9bVar.b(f4, this.J, this.K);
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
                ei0 ei0Var = this.U0;
                if (ei0Var != null) {
                    getSelectedDate();
                    pkb pkbVar = (pkb) ((qha) ei0Var).b;
                    pkbVar.f();
                    pkbVar.b.x0.d(false, false);
                }
                invalidate();
                B();
            }
        }
    }

    @Override
    public final void K() {
        if (gi0.F1) {
            int length = ((i9b) this.l0).a.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = 0;
            for (int i = 0; i < length; i++) {
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    k9b k9bVar = (k9b) arrayList.get(i2);
                    if (k9bVar.n) {
                        j2 += k9bVar.a.a[i];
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
                    ValueAnimator e = gi0.e(this.n0, this.p0, new ug0(this, (byte) 13));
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
    public final nh6 h(nn1 nn1Var) {
        return new k9b(nn1Var, this.a1);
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
        on1 on1Var = this.l0;
        if (on1Var == null) {
            return;
        }
        float f7 = this.J0;
        un1 un1Var = this.k0;
        float f8 = un1Var.l;
        float f9 = un1Var.k;
        float f10 = f7 / (f8 - f9);
        float f11 = gi0.o1;
        float f12 = (f9 * f10) - f11;
        float[] fArr = ((i9b) on1Var).b;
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
        int min = Math.min(((i9b) this.l0).b.length - 1, this.K + i4 + 2);
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((nh6) arrayList.get(i6)).j = 0;
            i6++;
        }
        canvas2.save();
        byte b = this.C0;
        float f15 = 0.0f;
        if (b == 2) {
            this.j0 = true;
            this.z0 = 0.0f;
            h7e h7eVar = this.D0;
            float f16 = h7eVar.f;
            f4 = 1.0f - f16;
            f3 = 2.0f;
            canvas2.scale((f16 * 2.0f) + 1.0f, 1.0f, h7eVar.d, h7eVar.e);
        } else {
            f3 = 2.0f;
            if (b == 1) {
                h7e h7eVar2 = this.D0;
                float f17 = h7eVar2.f;
                canvas2.scale(f17, 1.0f, h7eVar2.d, h7eVar2.e);
                f4 = f17;
            } else if (b == 3) {
                f4 = this.D0.f;
            } else {
                f4 = 1.0f;
            }
        }
        z = (this.w0 < 0 || !this.y0) ? false : false;
        while (true) {
            i = gi0.r1;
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
                    nh6 nh6Var = (nh6) arrayList.get(i7);
                    if (!nh6Var.n && nh6Var.o == f6) {
                        i2 = min;
                        i3 = max;
                    } else {
                        long[] jArr = nh6Var.a.a;
                        float f19 = (((f10 - f2) * ((i9b) this.l0).b[max]) + (f2 / f3)) - f12;
                        i2 = min;
                        i3 = max;
                        float measuredHeight = (((float) jArr[i3]) / this.w) * ((getMeasuredHeight() - this.s) - i) * nh6Var.o;
                        float measuredHeight2 = (getMeasuredHeight() - this.s) - measuredHeight;
                        float[] fArr2 = nh6Var.k;
                        int i8 = nh6Var.j;
                        int i9 = i8 + 1;
                        nh6Var.j = i9;
                        fArr2[i8] = f19;
                        int i10 = i8 + 2;
                        nh6Var.j = i10;
                        fArr2[i9] = measuredHeight2 - f18;
                        int i11 = i8 + 3;
                        nh6Var.j = i11;
                        fArr2[i10] = f19;
                        nh6Var.j = i8 + 4;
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
            k9b k9bVar = (k9b) arrayList.get(i12);
            if (!z && !this.j0) {
                paint = k9bVar.c;
            } else {
                paint = k9bVar.q;
            }
            if (z) {
                f5 = 255.0f;
                k9bVar.q.setColor(gr2.f(this.z0, k9bVar.m, k9bVar.r));
            } else {
                f5 = 255.0f;
            }
            if (this.j0) {
                k9bVar.q.setColor(gr2.f(1.0f, k9bVar.m, k9bVar.r));
            }
            paint.setAlpha((int) (f4 * f5));
            paint.setStrokeWidth(f);
            canvas2.drawLines(k9bVar.k, 0, k9bVar.j, paint);
        }
        if (z) {
            int i13 = 0;
            float f21 = f20;
            while (i13 < arrayList.size()) {
                nh6 nh6Var2 = (nh6) arrayList.get(i13);
                boolean z2 = nh6Var2.n;
                Paint paint2 = nh6Var2.c;
                if (z2 || nh6Var2.o != f20) {
                    long[] jArr2 = nh6Var2.a.a;
                    float[] fArr3 = ((i9b) this.l0).b;
                    int i14 = this.w0;
                    float f22 = (((f10 - f2) * fArr3[i14]) + (f2 / f3)) - f12;
                    float measuredHeight3 = (((float) jArr2[i14]) / this.w) * ((getMeasuredHeight() - this.s) - i) * nh6Var2.o;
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
        on1 on1Var;
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        on1 on1Var2 = this.l0;
        if (on1Var2 != null) {
            int length = ((i9b) on1Var2).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((nh6) arrayList.get(i2)).j = 0;
            }
            char c2 = 1;
            int e = de9.e(length, 200.0f, 1);
            long[] jArr = this.H1;
            if (jArr == null || jArr.length < size) {
                this.H1 = new long[size];
            }
            int i3 = 0;
            while (true) {
                on1Var = this.l0;
                if (i3 >= length) {
                    break;
                }
                float f5 = ((i9b) on1Var).b[i3] * this.G0;
                int i4 = i;
                while (true) {
                    f2 = 0.0f;
                    if (i4 >= size) {
                        break;
                    }
                    nh6 nh6Var = (nh6) arrayList.get(i4);
                    if (nh6Var.n || nh6Var.o != 0.0f) {
                        long j = nh6Var.a.a[i3];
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
                        nh6 nh6Var2 = (nh6) arrayList.get(i5);
                        if (!nh6Var2.n && nh6Var2.o == f2) {
                            c = c2;
                            f4 = f5;
                        } else {
                            if (gi0.F1) {
                                f3 = this.n0;
                            } else {
                                f3 = (float) ((i9b) this.l0).e;
                            }
                            long[] jArr3 = this.H1;
                            char c3 = c2;
                            f4 = f5;
                            float f7 = (((float) jArr3[i5]) / f3) * nh6Var2.o;
                            float f8 = this.F0;
                            float f9 = f7 * f8;
                            float[] fArr = nh6Var2.k;
                            int i6 = nh6Var2.j;
                            c = c3;
                            int i7 = i6 + 1;
                            nh6Var2.j = i7;
                            fArr[i6] = f4;
                            int i8 = i6 + 2;
                            nh6Var2.j = i8;
                            fArr[i7] = (f8 - f9) - f6;
                            int i9 = i6 + 3;
                            nh6Var2.j = i9;
                            fArr[i8] = f4;
                            nh6Var2.j = i6 + 4;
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
            float[] fArr2 = ((i9b) on1Var).b;
            if (fArr2.length < 2) {
                f = 1.0f;
            } else {
                f = this.G0 * fArr2[c4];
            }
            for (int i10 = 0; i10 < size; i10++) {
                nh6 nh6Var3 = (nh6) arrayList.get(i10);
                Paint paint = nh6Var3.c;
                paint.setStrokeWidth(e * f);
                paint.setAlpha(255);
                canvas.drawLines(nh6Var3.k, 0, nh6Var3.j, paint);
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
                l(canvas, (rn1) arrayList.get(i2));
                p(canvas, (rn1) arrayList.get(this.r0));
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
        return ((i9b) this.l0).m.t(i, i2);
    }

    @Override
    public final void u() {
        super.u();
        this.n0 = 0.0f;
        int length = ((i9b) this.l0).a.length;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                k9b k9bVar = (k9b) arrayList.get(i2);
                if (k9bVar.n) {
                    j += k9bVar.a.a[i];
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
        int length = ((nn1) ((i9b) this.l0).d.get(0)).a.length;
        int size = ((i9b) this.l0).d.size();
        ((i9b) this.l0).l = new long[length];
        int i = 0;
        while (true) {
            on1 on1Var = this.l0;
            if (i < length) {
                ((i9b) on1Var).l[i] = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (((k9b) this.d.get(i2)).n) {
                        on1 on1Var2 = this.l0;
                        long[] jArr = ((i9b) on1Var2).l;
                        jArr[i] = jArr[i] + ((nn1) ((i9b) on1Var2).d.get(i2)).a[i];
                    }
                }
                i++;
            } else {
                ((i9b) on1Var).m = new ti4(((i9b) on1Var).l);
                super.z();
                return;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
    }
}
