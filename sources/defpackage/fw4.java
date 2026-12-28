package defpackage;

import android.util.SparseArray;
public final class fw4 implements f7a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public fw4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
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
    public final e7a f(long j) {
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
            int f = t7f.f(jArr, j, true);
            h7a h7aVar = new h7a(jArr[f], jArr2[f]);
            return new e7a(h7aVar, h7aVar);
        }
        h7a h7aVar2 = new h7a(0L, this.d);
        return new e7a(h7aVar2, h7aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }
}
