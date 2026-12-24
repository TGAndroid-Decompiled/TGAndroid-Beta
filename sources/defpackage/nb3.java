package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class nb3 extends bi9 {
    public static final int x3 = 0;
    public boolean f3;
    public int g3;
    public final cc6 h3;
    public final lb3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public mb3[] o3;
    public mb3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public kb3 v3;
    public final qb3 w3;

    public nb3(qb3 qb3Var, Activity activity) {
        super(activity, null);
        x45 x45Var;
        this.w3 = qb3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        x45Var = ((e) qb3Var).glassEngine;
        x45Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        cc6 cc6Var = new cc6();
        this.h3 = cc6Var;
        setLayoutManager(cc6Var);
        lb3 lb3Var = new lb3(this, (byte) 0);
        this.i3 = lb3Var;
        setAdapter(lb3Var);
        z1();
        setOnItemClickListener(new u(this, (byte) 19));
        qe3 qe3Var = new qe3();
        qe3Var.n(220L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        setItemAnimator(qe3Var);
        oh0.i(this, qb3Var.h, qb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        qb3 qb3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) qb3Var).currentAccount;
            return tdb.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) qb3Var).currentAccount;
        long d = tdb.c(i3).d(0, i);
        i4 = ((e) qb3Var).currentAccount;
        i5 = ((e) qb3Var).currentAccount;
        return tdb.c(i5).d(2, i) + tdb.c(i4).d(1, i) + d;
    }

    public final long I1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        qb3 qb3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) qb3Var).currentAccount;
            return tdb.c(i).h[this.g3 - 1];
        }
        i2 = ((e) qb3Var).currentAccount;
        long j = tdb.c(i2).h[0];
        i3 = ((e) qb3Var).currentAccount;
        long j2 = tdb.c(i3).h[1];
        i4 = ((e) qb3Var).currentAccount;
        long[] jArr = {j, j2, tdb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long J1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        qb3 qb3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) qb3Var).currentAccount;
            return tdb.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) qb3Var).currentAccount;
        long e = tdb.c(i3).e(0, i);
        i4 = ((e) qb3Var).currentAccount;
        i5 = ((e) qb3Var).currentAccount;
        return tdb.c(i5).e(2, i) + tdb.c(i4).e(1, i) + e;
    }

    public final void K1() {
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
        this.r3 = H1(6) + J1(6);
        this.s3 = H1(6);
        this.t3 = J1(6);
        if (this.o3 == null) {
            this.o3 = new mb3[7];
        }
        if (this.p3 == null) {
            this.p3 = new mb3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = qb3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long H1 = H1(i15) + J1(i15);
                mb3[] mb3VarArr = this.p3;
                mb3[] mb3VarArr2 = this.o3;
                long H12 = H1(iArr[i14]);
                long J1 = J1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.g3;
                qb3 qb3Var = this.w3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) qb3Var).currentAccount;
                        int i18 = tdb.c(i11).f[0][i16];
                        i12 = ((e) qb3Var).currentAccount;
                        int i19 = tdb.c(i12).f[1][i16] + i18;
                        i13 = ((e) qb3Var).currentAccount;
                        i3 = tdb.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.g3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) qb3Var).currentAccount;
                            i7 = tdb.c(i6).e[this.g3 - 1][i4];
                        } else {
                            i8 = ((e) qb3Var).currentAccount;
                            int i20 = tdb.c(i8).e[0][i4];
                            i9 = ((e) qb3Var).currentAccount;
                            int i21 = tdb.c(i9).e[1][i4] + i20;
                            i10 = ((e) qb3Var).currentAccount;
                            i7 = tdb.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = H1;
                        obj.b = true;
                        obj.e = H12;
                        obj.g = i3;
                        obj.f = J1;
                        obj.h = i7;
                        mb3VarArr2[i14] = obj;
                        mb3VarArr[i14] = obj;
                        fArr[i14] = ((float) H1) / ((float) this.r3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) qb3Var).currentAccount;
                i3 = tdb.c(i2).f[this.g3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.g3;
                if (i5 != 1) {
                }
                i6 = ((e) qb3Var).currentAccount;
                i7 = tdb.c(i6).e[this.g3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = H1;
                obj2.b = true;
                obj2.e = H12;
                obj2.g = i3;
                obj2.f = J1;
                obj2.h = i7;
                mb3VarArr2[i14] = obj2;
                mb3VarArr[i14] = obj2;
                fArr[i14] = ((float) H1) / ((float) this.r3);
                i14++;
            } else {
                Arrays.sort(this.o3, new t23((byte) 3));
                bm.e3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
        }
    }

    public final void L1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb3.L1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
