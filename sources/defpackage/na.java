package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class na extends th0 {
    public final kc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final is5 p;
    public final qmb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public dq6 v;

    public na(q7c q7cVar, int[] iArr, kc3 kc3Var, long j, long j2, long j3, is5 is5Var) {
        super(0, q7cVar, iArr);
        if (j3 < j) {
            amd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = kc3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = is5.q(is5Var);
        this.q = qmb.a;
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
            fs5 fs5Var = (fs5) arrayList.get(i);
            if (fs5Var != null) {
                fs5Var.c(new ma(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            dq6 dq6Var = (dq6) xwe.b(list);
            long j = dq6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = dq6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, eq6[] eq6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < eq6VarArr.length && eq6VarArr[i].next()) {
            eq6 eq6Var = eq6VarArr[this.s];
            y = eq6Var.i() - eq6Var.a();
        } else {
            int length = eq6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    eq6 eq6Var2 = eq6VarArr[i2];
                    if (eq6Var2.next()) {
                        y = eq6Var2.i() - eq6Var2.a();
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
            e = e(((dq6) xwe.b(list)).d);
        }
        if (e != -1) {
            i3 = ((dq6) xwe.b(list)).e;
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
        dq6 dq6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((dq6) xwe.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            dq6Var = null;
        } else {
            dq6Var = (dq6) xwe.b(list);
        }
        this.v = dq6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = gic.H(((dq6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            cr4 cr4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                dq6 dq6Var2 = (dq6) list.get(i3);
                cr4 cr4Var2 = dq6Var2.d;
                if (gic.H(dq6Var2.h - j, this.r) >= j3 && cr4Var2.k < cr4Var.k && (i = cr4Var2.B) != -1 && i <= this.m && (i2 = cr4Var2.A) != -1 && i2 <= this.l && i < cr4Var.B) {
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
        cr4[] cr4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            cr4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                cr4 cr4Var = cr4VarArr[i3];
                int max = Math.max(cr4Var.A, cr4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    cr4 cr4Var2 = cr4VarArr[num.intValue()];
                    boolean z = cr4Var2.o;
                    if ((!z || cr4Var.o) && ((!z && cr4Var.o) || cr4Var.k < cr4Var2.k)) {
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
                if (cr4VarArr[intValue].o) {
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
            cr4 cr4Var3 = cr4VarArr[i2];
            int i7 = cr4Var3.k;
            if (!cr4Var3.o) {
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
        is5 is5Var = this.p;
        if (is5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < is5Var.size() - 1 && ((ma) is5Var.get(i)).a < b) {
            i++;
        }
        ma maVar = (ma) is5Var.get(i - 1);
        ma maVar2 = (ma) is5Var.get(i);
        long j3 = maVar.a;
        return maVar.b + ((((float) (b - j3)) / ((float) (maVar2.a - j3))) * ((float) (maVar2.b - j2)));
    }
}
