package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class oa extends vi0 {
    public final uc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final fv5 p;
    public final irb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public hu6 v;

    public oa(a0f a0fVar, int[] iArr, uc3 uc3Var, fv5 fv5Var) {
        super(0, a0fVar, iArr);
        this.h = uc3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = fv5.q(fv5Var);
        this.q = irb.a;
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
            dv5 dv5Var = (dv5) arrayList.get(i);
            if (dv5Var != null) {
                dv5Var.c(new na(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            hu6 hu6Var = (hu6) gth.c(list);
            long j = hu6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = hu6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, iu6[] iu6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < iu6VarArr.length && iu6VarArr[i].next()) {
            iu6 iu6Var = iu6VarArr[this.s];
            y = iu6Var.k() - iu6Var.i();
        } else {
            int length = iu6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    iu6 iu6Var2 = iu6VarArr[i2];
                    if (iu6Var2.next()) {
                        y = iu6Var2.k() - iu6Var2.i();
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
            e = e(((hu6) gth.c(list)).d);
        }
        if (e != -1) {
            i3 = ((hu6) gth.c(list)).e;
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
        hu6 hu6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((hu6) gth.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            hu6Var = null;
        } else {
            hu6Var = (hu6) gth.c(list);
        }
        this.v = hu6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = lbf.J(((hu6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            et4 et4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                hu6 hu6Var2 = (hu6) list.get(i3);
                et4 et4Var2 = hu6Var2.d;
                if (lbf.J(hu6Var2.h - j, this.r) >= j3 && et4Var2.k < et4Var.k && (i = et4Var2.B) != -1 && i <= this.m && (i2 = et4Var2.A) != -1 && i2 <= this.l && i < et4Var.B) {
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
        et4[] et4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            et4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                et4 et4Var = et4VarArr[i3];
                int max = Math.max(et4Var.A, et4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    et4 et4Var2 = et4VarArr[num.intValue()];
                    boolean z = et4Var2.o;
                    if ((!z || et4Var.o) && ((!z && et4Var.o) || et4Var.k < et4Var2.k)) {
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
                if (et4VarArr[intValue].o) {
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
            et4 et4Var3 = et4VarArr[i2];
            int i7 = et4Var3.k;
            if (!et4Var3.o) {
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
        fv5 fv5Var = this.p;
        if (fv5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < fv5Var.size() - 1 && ((na) fv5Var.get(i)).a < b) {
            i++;
        }
        na naVar = (na) fv5Var.get(i - 1);
        na naVar2 = (na) fv5Var.get(i);
        long j3 = naVar.a;
        return naVar.b + ((((float) (b - j3)) / ((float) (naVar2.a - j3))) * ((float) (naVar2.b - j2)));
    }
}
