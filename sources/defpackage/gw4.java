package defpackage;

import android.util.SparseArray;
public final class gw4 implements b9a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public gw4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final a9a f(long j) {
        SparseArray sparseArray = this.a;
        int i = this.e;
        long[] jArr = (long[]) sparseArray.get(i);
        SparseArray sparseArray2 = this.b;
        long[] jArr2 = (long[]) sparseArray2.get(i);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i);
            jArr2 = (long[]) sparseArray2.get(i);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length != 0 && j >= jArr[0]) {
            int f = lbf.f(jArr, j, true);
            d9a d9aVar = new d9a(jArr[f], jArr2[f]);
            return new a9a(d9aVar, d9aVar);
        }
        d9a d9aVar2 = new d9a(0L, this.d);
        return new a9a(d9aVar2, d9aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }
}
