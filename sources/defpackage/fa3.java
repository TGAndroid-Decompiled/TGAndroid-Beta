package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fa3 extends u99 {
    public static final int x3 = 0;
    public boolean f3;
    public int g3;
    public final v66 h3;
    public final da3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public ea3[] o3;
    public ea3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public ca3 v3;
    public final ia3 w3;

    public fa3(ia3 ia3Var, Activity activity) {
        super(activity, null);
        o05 o05Var;
        this.w3 = ia3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        o05Var = ((e) ia3Var).glassEngine;
        o05Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        v66 v66Var = new v66();
        this.h3 = v66Var;
        setLayoutManager(v66Var);
        da3 da3Var = new da3(this, (byte) 0);
        this.i3 = da3Var;
        setAdapter(da3Var);
        t1();
        setOnItemClickListener(new u(this, (byte) 20));
        hd3 hd3Var = new hd3();
        hd3Var.n(220L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        setItemAnimator(hd3Var);
        fh0.g(this, ia3Var.h, ia3Var.n, hm.L(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long B1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ia3 ia3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ia3Var).currentAccount;
            return u4b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) ia3Var).currentAccount;
        long d = u4b.c(i3).d(0, i);
        i4 = ((e) ia3Var).currentAccount;
        i5 = ((e) ia3Var).currentAccount;
        return u4b.c(i5).d(2, i) + u4b.c(i4).d(1, i) + d;
    }

    public final long C1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        ia3 ia3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ia3Var).currentAccount;
            return u4b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) ia3Var).currentAccount;
        long j = u4b.c(i2).h[0];
        i3 = ((e) ia3Var).currentAccount;
        long j2 = u4b.c(i3).h[1];
        i4 = ((e) ia3Var).currentAccount;
        long[] jArr = {j, j2, u4b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long D1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ia3 ia3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ia3Var).currentAccount;
            return u4b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) ia3Var).currentAccount;
        long e = u4b.c(i3).e(0, i);
        i4 = ((e) ia3Var).currentAccount;
        i5 = ((e) ia3Var).currentAccount;
        return u4b.c(i5).e(2, i) + u4b.c(i4).e(1, i) + e;
    }

    public final void E1() {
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
        this.r3 = B1(6) + D1(6);
        this.s3 = B1(6);
        this.t3 = D1(6);
        if (this.o3 == null) {
            this.o3 = new ea3[7];
        }
        if (this.p3 == null) {
            this.p3 = new ea3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ia3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long B1 = B1(i15) + D1(i15);
                ea3[] ea3VarArr = this.p3;
                ea3[] ea3VarArr2 = this.o3;
                long B12 = B1(iArr[i14]);
                long D1 = D1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.g3;
                ia3 ia3Var = this.w3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) ia3Var).currentAccount;
                        int i18 = u4b.c(i11).f[0][i16];
                        i12 = ((e) ia3Var).currentAccount;
                        int i19 = u4b.c(i12).f[1][i16] + i18;
                        i13 = ((e) ia3Var).currentAccount;
                        i3 = u4b.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.g3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) ia3Var).currentAccount;
                            i7 = u4b.c(i6).e[this.g3 - 1][i4];
                        } else {
                            i8 = ((e) ia3Var).currentAccount;
                            int i20 = u4b.c(i8).e[0][i4];
                            i9 = ((e) ia3Var).currentAccount;
                            int i21 = u4b.c(i9).e[1][i4] + i20;
                            i10 = ((e) ia3Var).currentAccount;
                            i7 = u4b.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = B1;
                        obj.b = true;
                        obj.e = B12;
                        obj.g = i3;
                        obj.f = D1;
                        obj.h = i7;
                        ea3VarArr2[i14] = obj;
                        ea3VarArr[i14] = obj;
                        fArr[i14] = ((float) B1) / ((float) this.r3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) ia3Var).currentAccount;
                i3 = u4b.c(i2).f[this.g3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.g3;
                if (i5 != 1) {
                }
                i6 = ((e) ia3Var).currentAccount;
                i7 = u4b.c(i6).e[this.g3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = B1;
                obj2.b = true;
                obj2.e = B12;
                obj2.g = i3;
                obj2.f = D1;
                obj2.h = i7;
                ea3VarArr2[i14] = obj2;
                ea3VarArr[i14] = obj2;
                fArr[i14] = ((float) B1) / ((float) this.r3);
                i14++;
            } else {
                Arrays.sort(this.o3, new k13((byte) 3));
                hm.a3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
        }
    }

    public final void F1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa3.F1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
