package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class da3 extends tb9 {
    public static final int x3 = 0;
    public boolean f3;
    public int g3;
    public final b86 h3;
    public final ba3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public ca3[] o3;
    public ca3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public aa3 v3;
    public final ga3 w3;

    public da3(ga3 ga3Var, Activity activity) {
        super(activity, null);
        k15 k15Var;
        this.w3 = ga3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        k15Var = ((e) ga3Var).glassEngine;
        k15Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        b86 b86Var = new b86();
        this.h3 = b86Var;
        setLayoutManager(b86Var);
        ba3 ba3Var = new ba3(this, (byte) 0);
        this.i3 = ba3Var;
        setAdapter(ba3Var);
        x1();
        setOnItemClickListener(new u(this, (byte) 19));
        fd3 fd3Var = new fd3();
        fd3Var.n(220L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        setItemAnimator(fd3Var);
        pg0.i(this, ga3Var.h, ga3Var.n, gl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long F1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ga3 ga3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ga3Var).currentAccount;
            return z6b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) ga3Var).currentAccount;
        long d = z6b.c(i3).d(0, i);
        i4 = ((e) ga3Var).currentAccount;
        i5 = ((e) ga3Var).currentAccount;
        return z6b.c(i5).d(2, i) + z6b.c(i4).d(1, i) + d;
    }

    public final long G1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        ga3 ga3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ga3Var).currentAccount;
            return z6b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) ga3Var).currentAccount;
        long j = z6b.c(i2).h[0];
        i3 = ((e) ga3Var).currentAccount;
        long j2 = z6b.c(i3).h[1];
        i4 = ((e) ga3Var).currentAccount;
        long[] jArr = {j, j2, z6b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ga3 ga3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ga3Var).currentAccount;
            return z6b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) ga3Var).currentAccount;
        long e = z6b.c(i3).e(0, i);
        i4 = ((e) ga3Var).currentAccount;
        i5 = ((e) ga3Var).currentAccount;
        return z6b.c(i5).e(2, i) + z6b.c(i4).e(1, i) + e;
    }

    public final void I1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this.r3 = F1(6) + H1(6);
        this.s3 = F1(6);
        this.t3 = H1(6);
        if (this.o3 == null) {
            this.o3 = new ca3[7];
        }
        if (this.p3 == null) {
            this.p3 = new ca3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ga3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long F1 = F1(i15) + H1(i15);
                ca3[] ca3VarArr = this.p3;
                ca3[] ca3VarArr2 = this.o3;
                long F12 = F1(iArr[i14]);
                long H1 = H1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.g3;
                ga3 ga3Var = this.w3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) ga3Var).currentAccount;
                        int i18 = z6b.c(i11).f[0][i16];
                        i12 = ((e) ga3Var).currentAccount;
                        int i19 = z6b.c(i12).f[1][i16] + i18;
                        i13 = ((e) ga3Var).currentAccount;
                        i3 = z6b.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.g3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) ga3Var).currentAccount;
                            i7 = z6b.c(i6).e[this.g3 - 1][i4];
                        } else {
                            i8 = ((e) ga3Var).currentAccount;
                            int i20 = z6b.c(i8).e[0][i4];
                            i9 = ((e) ga3Var).currentAccount;
                            int i21 = z6b.c(i9).e[1][i4] + i20;
                            i10 = ((e) ga3Var).currentAccount;
                            i7 = z6b.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = F1;
                        obj.b = true;
                        obj.e = F12;
                        obj.g = i3;
                        obj.f = H1;
                        obj.h = i7;
                        ca3VarArr2[i14] = obj;
                        ca3VarArr[i14] = obj;
                        fArr[i14] = ((float) F1) / ((float) this.r3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) ga3Var).currentAccount;
                i3 = z6b.c(i2).f[this.g3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.g3;
                if (i5 != 1) {
                }
                i6 = ((e) ga3Var).currentAccount;
                i7 = z6b.c(i6).e[this.g3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = F1;
                obj2.b = true;
                obj2.e = F12;
                obj2.g = i3;
                obj2.f = H1;
                obj2.h = i7;
                ca3VarArr2[i14] = obj2;
                ca3VarArr[i14] = obj2;
                fArr[i14] = ((float) F1) / ((float) this.r3);
                i14++;
            } else {
                Arrays.sort(this.o3, new i13((byte) 3));
                gl.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
        }
    }

    public final void J1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da3.J1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
