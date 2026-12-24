package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ce3 extends uo9 {
    public static final int A3 = 0;
    public boolean i3;
    public int j3;
    public final di6 k3;
    public final ae3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public be3[] r3;
    public be3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public zd3 y3;
    public final fe3 z3;

    public ce3(fe3 fe3Var, Activity activity) {
        super(activity, null);
        ka5 ka5Var;
        this.z3 = fe3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        ka5Var = ((e) fe3Var).glassEngine;
        ka5Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        di6 di6Var = new di6();
        this.k3 = di6Var;
        setLayoutManager(di6Var);
        ae3 ae3Var = new ae3(this, (byte) 0);
        this.l3 = ae3Var;
        setAdapter(ae3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        th3 th3Var = new th3();
        th3Var.n(220L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        setItemAnimator(th3Var);
        zi0.i(this, fe3Var.h, fe3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        fe3 fe3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) fe3Var).currentAccount;
            return plb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) fe3Var).currentAccount;
        long d = plb.c(i3).d(0, i);
        i4 = ((e) fe3Var).currentAccount;
        i5 = ((e) fe3Var).currentAccount;
        return plb.c(i5).d(2, i) + plb.c(i4).d(1, i) + d;
    }

    public final long I1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        fe3 fe3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) fe3Var).currentAccount;
            return plb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) fe3Var).currentAccount;
        long j = plb.c(i2).h[0];
        i3 = ((e) fe3Var).currentAccount;
        long j2 = plb.c(i3).h[1];
        i4 = ((e) fe3Var).currentAccount;
        long[] jArr = {j, j2, plb.c(i4).h[2]};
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
        int i6 = this.j3;
        fe3 fe3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) fe3Var).currentAccount;
            return plb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) fe3Var).currentAccount;
        long e = plb.c(i3).e(0, i);
        i4 = ((e) fe3Var).currentAccount;
        i5 = ((e) fe3Var).currentAccount;
        return plb.c(i5).e(2, i) + plb.c(i4).e(1, i) + e;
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
        this.u3 = H1(6) + J1(6);
        this.v3 = H1(6);
        this.w3 = J1(6);
        if (this.r3 == null) {
            this.r3 = new be3[7];
        }
        if (this.s3 == null) {
            this.s3 = new be3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = fe3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long H1 = H1(i15) + J1(i15);
                be3[] be3VarArr = this.s3;
                be3[] be3VarArr2 = this.r3;
                long H12 = H1(iArr[i14]);
                long J1 = J1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.j3;
                fe3 fe3Var = this.z3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) fe3Var).currentAccount;
                        int i18 = plb.c(i11).f[0][i16];
                        i12 = ((e) fe3Var).currentAccount;
                        int i19 = plb.c(i12).f[1][i16] + i18;
                        i13 = ((e) fe3Var).currentAccount;
                        i3 = plb.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.j3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) fe3Var).currentAccount;
                            i7 = plb.c(i6).e[this.j3 - 1][i4];
                        } else {
                            i8 = ((e) fe3Var).currentAccount;
                            int i20 = plb.c(i8).e[0][i4];
                            i9 = ((e) fe3Var).currentAccount;
                            int i21 = plb.c(i9).e[1][i4] + i20;
                            i10 = ((e) fe3Var).currentAccount;
                            i7 = plb.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = H1;
                        obj.b = true;
                        obj.e = H12;
                        obj.g = i3;
                        obj.f = J1;
                        obj.h = i7;
                        be3VarArr2[i14] = obj;
                        be3VarArr[i14] = obj;
                        fArr[i14] = ((float) H1) / ((float) this.u3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) fe3Var).currentAccount;
                i3 = plb.c(i2).f[this.j3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.j3;
                if (i5 != 1) {
                }
                i6 = ((e) fe3Var).currentAccount;
                i7 = plb.c(i6).e[this.j3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = H1;
                obj2.b = true;
                obj2.e = H12;
                obj2.g = i3;
                obj2.f = J1;
                obj2.h = i7;
                be3VarArr2[i14] = obj2;
                be3VarArr[i14] = obj2;
                fArr[i14] = ((float) H1) / ((float) this.u3);
                i14++;
            } else {
                Arrays.sort(this.r3, new d53((byte) 3));
                cn.e3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
        }
    }

    public final void L1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce3.L1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
