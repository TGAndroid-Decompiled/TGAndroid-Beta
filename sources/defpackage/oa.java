package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class oa extends vi0 {
    public final tc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final dv5 p;
    public final apb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public at6 v;

    public oa(wwe wweVar, int[] iArr, tc3 tc3Var, dv5 dv5Var) {
        super(0, wweVar, iArr);
        this.h = tc3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = dv5.q(dv5Var);
        this.q = apb.a;
        this.r = 1.0f;
        this.t = 0;
        this.u = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bv5 bv5Var = (bv5) arrayList.get(i);
            if (bv5Var != null) {
                bv5Var.c(new na(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            at6 at6Var = (at6) pph.c(list);
            long j = at6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = at6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, bt6[] bt6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < bt6VarArr.length && bt6VarArr[i].next()) {
            bt6 bt6Var = bt6VarArr[this.s];
            y = bt6Var.k() - bt6Var.i();
        } else {
            int length = bt6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    bt6 bt6Var2 = bt6VarArr[i2];
                    if (bt6Var2.next()) {
                        y = bt6Var2.k() - bt6Var2.i();
                        break;
                    }
                    i2++;
                } else {
                    y = y(list);
                    break;
                }
            }
        }
        long j4 = y;
        long x = x(j4);
        int i3 = this.t;
        if (i3 == 0) {
            this.t = 1;
            this.s = w(elapsedRealtime, 0, x);
            return;
        }
        int i4 = this.s;
        if (list.isEmpty()) {
            e = -1;
        } else {
            e = e(((at6) pph.c(list)).d);
        }
        if (e != -1) {
            i3 = ((at6) pph.c(list)).e;
            i4 = e;
        }
        int w = w(elapsedRealtime, 1, x);
        if (w != i4 && !a(i4, elapsedRealtime)) {
            int i5 = (j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1));
            long j5 = this.i;
            if (i5 != 0) {
                if (j4 != -9223372036854775807L) {
                    j3 -= j4;
                }
                j5 = Math.min(((float) j3) * this.o, j5);
            }
            if ((w < i4 && j2 < j5) || (w > i4 && j2 >= this.j)) {
                w = i4;
            }
        }
        if (w != i4) {
            i3 = 3;
        }
        this.t = i3;
        this.s = w;
    }

    @Override
    public final int d() {
        return this.s;
    }

    @Override
    public final void enable() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override
    public final int k(long j, List list) {
        at6 at6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((at6) pph.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            at6Var = null;
        } else {
            at6Var = (at6) pph.c(list);
        }
        this.v = at6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = t7f.J(((at6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            dt4 dt4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                at6 at6Var2 = (at6) list.get(i3);
                dt4 dt4Var2 = at6Var2.d;
                if (t7f.J(at6Var2.h - j, this.r) >= j3 && dt4Var2.k < dt4Var.k && (i = dt4Var2.B) != -1 && i <= this.m && (i2 = dt4Var2.A) != -1 && i2 <= this.l && i < dt4Var.B) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override
    public final void l() {
        this.v = null;
    }

    @Override
    public final int o() {
        return this.t;
    }

    @Override
    public final void q(float f) {
        this.r = f;
    }

    @Override
    public final Object r() {
        return null;
    }

    public final int w(long j, int i, long j2) {
        dt4[] dt4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            dt4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                dt4 dt4Var = dt4VarArr[i3];
                int max = Math.max(dt4Var.A, dt4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    dt4 dt4Var2 = dt4VarArr[num.intValue()];
                    boolean z = dt4Var2.o;
                    if ((!z || dt4Var.o) && ((!z && dt4Var.o) || dt4Var.k < dt4Var2.k)) {
                        hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                        arrayList.remove(num);
                        arrayList.add(Integer.valueOf(i3));
                    }
                }
            }
            i3++;
        }
        if (i == 0) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                int intValue = ((Integer) obj).intValue();
                if (dt4VarArr[intValue].o) {
                    return intValue;
                }
            }
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            i2 = ((Integer) obj2).intValue();
            dt4 dt4Var3 = dt4VarArr[i2];
            int i7 = dt4Var3.k;
            if (!dt4Var3.o) {
                if (i7 <= j2) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2;
    }

    public final long x(long j) {
        long j2;
        long b = (((float) this.h.b()) * this.n) / this.r;
        dv5 dv5Var = this.p;
        if (dv5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < dv5Var.size() - 1 && ((na) dv5Var.get(i)).a < b) {
            i++;
        }
        na naVar = (na) dv5Var.get(i - 1);
        na naVar2 = (na) dv5Var.get(i);
        long j3 = naVar.a;
        return naVar.b + ((((float) (b - j3)) / ((float) (naVar2.a - j3))) * ((float) (naVar2.b - j2)));
    }
}
