package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class j93 extends ra9 {
    public static final int x3 = 0;
    public boolean f3;
    public int g3;
    public final e76 h3;
    public final h93 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public i93[] o3;
    public i93[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public g93 v3;
    public final m93 w3;

    public j93(m93 m93Var, Activity activity) {
        super(activity, null);
        n05 n05Var;
        this.w3 = m93Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        n05Var = ((e) m93Var).glassEngine;
        n05Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        e76 e76Var = new e76();
        this.h3 = e76Var;
        setLayoutManager(e76Var);
        h93 h93Var = new h93(this, (byte) 0);
        this.i3 = h93Var;
        setAdapter(h93Var);
        u1();
        setOnItemClickListener(new u(this, (byte) 19));
        lc3 lc3Var = new lc3();
        lc3Var.n(220L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        setItemAnimator(lc3Var);
        eg0.g(this, m93Var.h, m93Var.n, hl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long C1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        m93 m93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) m93Var).currentAccount;
            return u5b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) m93Var).currentAccount;
        long d = u5b.c(i3).d(0, i);
        i4 = ((e) m93Var).currentAccount;
        i5 = ((e) m93Var).currentAccount;
        return u5b.c(i5).d(2, i) + u5b.c(i4).d(1, i) + d;
    }

    public final long D1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        m93 m93Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) m93Var).currentAccount;
            return u5b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) m93Var).currentAccount;
        long j = u5b.c(i2).h[0];
        i3 = ((e) m93Var).currentAccount;
        long j2 = u5b.c(i3).h[1];
        i4 = ((e) m93Var).currentAccount;
        long[] jArr = {j, j2, u5b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long E1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        m93 m93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) m93Var).currentAccount;
            return u5b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) m93Var).currentAccount;
        long e = u5b.c(i3).e(0, i);
        i4 = ((e) m93Var).currentAccount;
        i5 = ((e) m93Var).currentAccount;
        return u5b.c(i5).e(2, i) + u5b.c(i4).e(1, i) + e;
    }

    public final void F1() {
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
        this.r3 = C1(6) + E1(6);
        this.s3 = C1(6);
        this.t3 = E1(6);
        if (this.o3 == null) {
            this.o3 = new i93[7];
        }
        if (this.p3 == null) {
            this.p3 = new i93[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = m93.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long C1 = C1(i15) + E1(i15);
                i93[] i93VarArr = this.p3;
                i93[] i93VarArr2 = this.o3;
                long C12 = C1(iArr[i14]);
                long E1 = E1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.g3;
                m93 m93Var = this.w3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) m93Var).currentAccount;
                        int i18 = u5b.c(i11).f[0][i16];
                        i12 = ((e) m93Var).currentAccount;
                        int i19 = u5b.c(i12).f[1][i16] + i18;
                        i13 = ((e) m93Var).currentAccount;
                        i3 = u5b.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.g3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) m93Var).currentAccount;
                            i7 = u5b.c(i6).e[this.g3 - 1][i4];
                        } else {
                            i8 = ((e) m93Var).currentAccount;
                            int i20 = u5b.c(i8).e[0][i4];
                            i9 = ((e) m93Var).currentAccount;
                            int i21 = u5b.c(i9).e[1][i4] + i20;
                            i10 = ((e) m93Var).currentAccount;
                            i7 = u5b.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = C1;
                        obj.b = true;
                        obj.e = C12;
                        obj.g = i3;
                        obj.f = E1;
                        obj.h = i7;
                        i93VarArr2[i14] = obj;
                        i93VarArr[i14] = obj;
                        fArr[i14] = ((float) C1) / ((float) this.r3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) m93Var).currentAccount;
                i3 = u5b.c(i2).f[this.g3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.g3;
                if (i5 != 1) {
                }
                i6 = ((e) m93Var).currentAccount;
                i7 = u5b.c(i6).e[this.g3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = C1;
                obj2.b = true;
                obj2.e = C12;
                obj2.g = i3;
                obj2.f = E1;
                obj2.h = i7;
                i93VarArr2[i14] = obj2;
                i93VarArr[i14] = obj2;
                fArr[i14] = ((float) C1) / ((float) this.r3);
                i14++;
            } else {
                Arrays.sort(this.o3, new p03((byte) 3));
                hl.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
        }
    }

    public final void G1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j93.G1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
