package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bb3 extends ce9 {
    public static final int y3 = 0;
    public boolean g3;
    public int h3;
    public final l96 i3;
    public final za3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public ab3[] p3;
    public ab3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public ya3 w3;
    public final eb3 x3;

    public bb3(eb3 eb3Var, Activity activity) {
        super(activity, null);
        t25 t25Var;
        this.x3 = eb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        t25Var = ((e) eb3Var).glassEngine;
        t25Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        l96 l96Var = new l96();
        this.i3 = l96Var;
        setLayoutManager(l96Var);
        za3 za3Var = new za3(this, (byte) 0);
        this.j3 = za3Var;
        setAdapter(za3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        ee3 ee3Var = new ee3();
        ee3Var.n(220L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        setItemAnimator(ee3Var);
        hh0.i(this, eb3Var.h, eb3Var.n, ul.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        eb3 eb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) eb3Var).currentAccount;
            return p9b.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) eb3Var).currentAccount;
        long d = p9b.c(i3).d(0, i);
        i4 = ((e) eb3Var).currentAccount;
        i5 = ((e) eb3Var).currentAccount;
        return p9b.c(i5).d(2, i) + p9b.c(i4).d(1, i) + d;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        eb3 eb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) eb3Var).currentAccount;
            return p9b.c(i).h[this.h3 - 1];
        }
        i2 = ((e) eb3Var).currentAccount;
        long j = p9b.c(i2).h[0];
        i3 = ((e) eb3Var).currentAccount;
        long j2 = p9b.c(i3).h[1];
        i4 = ((e) eb3Var).currentAccount;
        long[] jArr = {j, j2, p9b.c(i4).h[2]};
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
        eb3 eb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) eb3Var).currentAccount;
            return p9b.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) eb3Var).currentAccount;
        long e = p9b.c(i3).e(0, i);
        i4 = ((e) eb3Var).currentAccount;
        i5 = ((e) eb3Var).currentAccount;
        return p9b.c(i5).e(2, i) + p9b.c(i4).e(1, i) + e;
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
            this.p3 = new ab3[7];
        }
        if (this.q3 == null) {
            this.q3 = new ab3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = eb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long G1 = G1(i15) + I1(i15);
                ab3[] ab3VarArr = this.q3;
                ab3[] ab3VarArr2 = this.p3;
                long G12 = G1(iArr[i14]);
                long I1 = I1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.h3;
                eb3 eb3Var = this.x3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) eb3Var).currentAccount;
                        int i18 = p9b.c(i11).f[0][i16];
                        i12 = ((e) eb3Var).currentAccount;
                        int i19 = p9b.c(i12).f[1][i16] + i18;
                        i13 = ((e) eb3Var).currentAccount;
                        i3 = p9b.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.h3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) eb3Var).currentAccount;
                            i7 = p9b.c(i6).e[this.h3 - 1][i4];
                        } else {
                            i8 = ((e) eb3Var).currentAccount;
                            int i20 = p9b.c(i8).e[0][i4];
                            i9 = ((e) eb3Var).currentAccount;
                            int i21 = p9b.c(i9).e[1][i4] + i20;
                            i10 = ((e) eb3Var).currentAccount;
                            i7 = p9b.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = G1;
                        obj.b = true;
                        obj.e = G12;
                        obj.g = i3;
                        obj.f = I1;
                        obj.h = i7;
                        ab3VarArr2[i14] = obj;
                        ab3VarArr[i14] = obj;
                        fArr[i14] = ((float) G1) / ((float) this.s3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) eb3Var).currentAccount;
                i3 = p9b.c(i2).f[this.h3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.h3;
                if (i5 != 1) {
                }
                i6 = ((e) eb3Var).currentAccount;
                i7 = p9b.c(i6).e[this.h3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = G1;
                obj2.b = true;
                obj2.e = G12;
                obj2.g = i3;
                obj2.f = I1;
                obj2.h = i7;
                ab3VarArr2[i14] = obj2;
                ab3VarArr[i14] = obj2;
                fArr[i14] = ((float) G1) / ((float) this.s3);
                i14++;
            } else {
                Arrays.sort(this.p3, new g23((byte) 3));
                ul.c3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
        }
    }

    public final void K1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb3.K1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
