package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class eb3 extends ye9 {
    public static final int y3 = 0;
    public boolean g3;
    public int h3;
    public final pa6 i3;
    public final cb3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public db3[] p3;
    public db3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public bb3 w3;
    public final hb3 x3;

    public eb3(hb3 hb3Var, Activity activity) {
        super(activity, null);
        y35 y35Var;
        this.x3 = hb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        y35Var = ((e) hb3Var).glassEngine;
        y35Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        pa6 pa6Var = new pa6();
        this.i3 = pa6Var;
        setLayoutManager(pa6Var);
        cb3 cb3Var = new cb3(this, (byte) 0);
        this.j3 = cb3Var;
        setAdapter(cb3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        he3 he3Var = new he3();
        he3Var.n(220L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        setItemAnimator(he3Var);
        oh0.i(this, hb3Var.h, hb3Var.n, am.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        hb3 hb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) hb3Var).currentAccount;
            return gab.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) hb3Var).currentAccount;
        long d = gab.c(i3).d(0, i);
        i4 = ((e) hb3Var).currentAccount;
        i5 = ((e) hb3Var).currentAccount;
        return gab.c(i5).d(2, i) + gab.c(i4).d(1, i) + d;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        hb3 hb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) hb3Var).currentAccount;
            return gab.c(i).h[this.h3 - 1];
        }
        i2 = ((e) hb3Var).currentAccount;
        long j = gab.c(i2).h[0];
        i3 = ((e) hb3Var).currentAccount;
        long j2 = gab.c(i3).h[1];
        i4 = ((e) hb3Var).currentAccount;
        long[] jArr = {j, j2, gab.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        hb3 hb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) hb3Var).currentAccount;
            return gab.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) hb3Var).currentAccount;
        long e = gab.c(i3).e(0, i);
        i4 = ((e) hb3Var).currentAccount;
        i5 = ((e) hb3Var).currentAccount;
        return gab.c(i5).e(2, i) + gab.c(i4).e(1, i) + e;
    }

    public final void J1() {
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
        this.s3 = G1(6) + I1(6);
        this.t3 = G1(6);
        this.u3 = I1(6);
        if (this.p3 == null) {
            this.p3 = new db3[7];
        }
        if (this.q3 == null) {
            this.q3 = new db3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = hb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long G1 = G1(i15) + I1(i15);
                db3[] db3VarArr = this.q3;
                db3[] db3VarArr2 = this.p3;
                long G12 = G1(iArr[i14]);
                long I1 = I1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.h3;
                hb3 hb3Var = this.x3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) hb3Var).currentAccount;
                        int i18 = gab.c(i11).f[0][i16];
                        i12 = ((e) hb3Var).currentAccount;
                        int i19 = gab.c(i12).f[1][i16] + i18;
                        i13 = ((e) hb3Var).currentAccount;
                        i3 = gab.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.h3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) hb3Var).currentAccount;
                            i7 = gab.c(i6).e[this.h3 - 1][i4];
                        } else {
                            i8 = ((e) hb3Var).currentAccount;
                            int i20 = gab.c(i8).e[0][i4];
                            i9 = ((e) hb3Var).currentAccount;
                            int i21 = gab.c(i9).e[1][i4] + i20;
                            i10 = ((e) hb3Var).currentAccount;
                            i7 = gab.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = G1;
                        obj.b = true;
                        obj.e = G12;
                        obj.g = i3;
                        obj.f = I1;
                        obj.h = i7;
                        db3VarArr2[i14] = obj;
                        db3VarArr[i14] = obj;
                        fArr[i14] = ((float) G1) / ((float) this.s3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) hb3Var).currentAccount;
                i3 = gab.c(i2).f[this.h3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.h3;
                if (i5 != 1) {
                }
                i6 = ((e) hb3Var).currentAccount;
                i7 = gab.c(i6).e[this.h3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = G1;
                obj2.b = true;
                obj2.e = G12;
                obj2.g = i3;
                obj2.f = I1;
                obj2.h = i7;
                db3VarArr2[i14] = obj2;
                db3VarArr[i14] = obj2;
                fArr[i14] = ((float) G1) / ((float) this.s3);
                i14++;
            } else {
                Arrays.sort(this.p3, new j23((byte) 3));
                am.d3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
        }
    }

    public final void K1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb3.K1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
