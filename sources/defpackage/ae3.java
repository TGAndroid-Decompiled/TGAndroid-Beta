package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ae3 extends un9 {
    public static final int A3 = 0;
    public boolean i3;
    public int j3;
    public final bi6 k3;
    public final yd3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public zd3[] r3;
    public zd3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public xd3 y3;
    public final de3 z3;

    public ae3(de3 de3Var, Activity activity) {
        super(activity, null);
        ia5 ia5Var;
        this.z3 = de3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        ia5Var = ((e) de3Var).glassEngine;
        ia5Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        bi6 bi6Var = new bi6();
        this.k3 = bi6Var;
        setLayoutManager(bi6Var);
        yd3 yd3Var = new yd3(this, (byte) 0);
        this.l3 = yd3Var;
        setAdapter(yd3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        rh3 rh3Var = new rh3();
        rh3Var.n(220L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        setItemAnimator(rh3Var);
        zi0.i(this, de3Var.h, de3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        de3 de3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) de3Var).currentAccount;
            return qkb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) de3Var).currentAccount;
        long d = qkb.c(i3).d(0, i);
        i4 = ((e) de3Var).currentAccount;
        i5 = ((e) de3Var).currentAccount;
        return qkb.c(i5).d(2, i) + qkb.c(i4).d(1, i) + d;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        de3 de3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) de3Var).currentAccount;
            return qkb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) de3Var).currentAccount;
        long j = qkb.c(i2).h[0];
        i3 = ((e) de3Var).currentAccount;
        long j2 = qkb.c(i3).h[1];
        i4 = ((e) de3Var).currentAccount;
        long[] jArr = {j, j2, qkb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long K1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        de3 de3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) de3Var).currentAccount;
            return qkb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) de3Var).currentAccount;
        long e = qkb.c(i3).e(0, i);
        i4 = ((e) de3Var).currentAccount;
        i5 = ((e) de3Var).currentAccount;
        return qkb.c(i5).e(2, i) + qkb.c(i4).e(1, i) + e;
    }

    public final void L1() {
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
        this.u3 = I1(6) + K1(6);
        this.v3 = I1(6);
        this.w3 = K1(6);
        if (this.r3 == null) {
            this.r3 = new zd3[7];
        }
        if (this.s3 == null) {
            this.s3 = new zd3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = de3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long I1 = I1(i15) + K1(i15);
                zd3[] zd3VarArr = this.s3;
                zd3[] zd3VarArr2 = this.r3;
                long I12 = I1(iArr[i14]);
                long K1 = K1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.j3;
                de3 de3Var = this.z3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) de3Var).currentAccount;
                        int i18 = qkb.c(i11).f[0][i16];
                        i12 = ((e) de3Var).currentAccount;
                        int i19 = qkb.c(i12).f[1][i16] + i18;
                        i13 = ((e) de3Var).currentAccount;
                        i3 = qkb.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.j3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) de3Var).currentAccount;
                            i7 = qkb.c(i6).e[this.j3 - 1][i4];
                        } else {
                            i8 = ((e) de3Var).currentAccount;
                            int i20 = qkb.c(i8).e[0][i4];
                            i9 = ((e) de3Var).currentAccount;
                            int i21 = qkb.c(i9).e[1][i4] + i20;
                            i10 = ((e) de3Var).currentAccount;
                            i7 = qkb.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = I1;
                        obj.b = true;
                        obj.e = I12;
                        obj.g = i3;
                        obj.f = K1;
                        obj.h = i7;
                        zd3VarArr2[i14] = obj;
                        zd3VarArr[i14] = obj;
                        fArr[i14] = ((float) I1) / ((float) this.u3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) de3Var).currentAccount;
                i3 = qkb.c(i2).f[this.j3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.j3;
                if (i5 != 1) {
                }
                i6 = ((e) de3Var).currentAccount;
                i7 = qkb.c(i6).e[this.j3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = I1;
                obj2.b = true;
                obj2.e = I12;
                obj2.g = i3;
                obj2.f = K1;
                obj2.h = i7;
                zd3VarArr2[i14] = obj2;
                zd3VarArr[i14] = obj2;
                fArr[i14] = ((float) I1) / ((float) this.u3);
                i14++;
            } else {
                Arrays.sort(this.r3, new b53((byte) 3));
                cn.e3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
        }
    }

    public final void M1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae3.M1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
