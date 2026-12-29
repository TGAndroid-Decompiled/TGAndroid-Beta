package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
public abstract class vi0 implements sa4 {
    public static final ua g = new ua((byte) 7);
    public final a0f a;
    public final int b;
    public final int[] c;
    public final et4[] d;
    public final long[] e;
    public int f;

    public vi0(int i, a0f a0fVar, int[] iArr) {
        boolean z;
        et4[] et4VarArr;
        int i2 = 0;
        if (iArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        a0fVar.getClass();
        this.a = a0fVar;
        int length = iArr.length;
        this.b = length;
        this.d = new et4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            et4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            et4VarArr[i3] = a0fVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(et4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 < i4) {
                this.c[i2] = a0fVar.a(this.d[i2]);
                i2++;
            } else {
                this.e = new long[i4];
                return;
            }
        }
    }

    @Override
    public final boolean a(int i, long j) {
        if (this.e[i] > j) {
            return true;
        }
        return false;
    }

    @Override
    public final a0f c() {
        return this.a;
    }

    @Override
    public final int e(et4 et4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == et4Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vi0 vi0Var = (vi0) obj;
            if (this.a.equals(vi0Var.a) && Arrays.equals(this.c, vi0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override
    public final boolean g(long j, mj2 mj2Var, List list) {
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
            this.f = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override
    public final et4 i(int i) {
        return this.d[i];
    }

    @Override
    public final int j(int i) {
        return this.c[i];
    }

    @Override
    public int k(long j, List list) {
        return list.size();
    }

    @Override
    public final int length() {
        return this.c.length;
    }

    @Override
    public final int m() {
        return this.c[d()];
    }

    @Override
    public final et4 n() {
        return this.d[d()];
    }

    @Override
    public final boolean p(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean a = a(i, elapsedRealtime);
        for (int i2 = 0; i2 < this.b && !a; i2++) {
            if (i2 != i && !a(i2, elapsedRealtime)) {
                a = true;
            } else {
                a = false;
            }
        }
        if (!a) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], lbf.a(elapsedRealtime, j));
        return true;
    }

    @Override
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override
    public void enable() {
    }

    @Override
    public void l() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public void q(float f) {
    }
}
