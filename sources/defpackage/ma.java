package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class ma extends wg0 {
    public final ua3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final op5 p;
    public final ljb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public kn6 v;

    public ma(k4c k4cVar, int[] iArr, ua3 ua3Var, long j, long j2, long j3, op5 op5Var) {
        super(0, k4cVar, iArr);
        if (j3 < j) {
            bid.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = ua3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = op5.q(op5Var);
        this.q = ljb.a;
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
            lp5 lp5Var = (lp5) arrayList.get(i);
            if (lp5Var != null) {
                lp5Var.c(new la(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            kn6 kn6Var = (kn6) ate.b(list);
            long j = kn6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = kn6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, ln6[] ln6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < ln6VarArr.length && ln6VarArr[i].next()) {
            ln6 ln6Var = ln6VarArr[this.s];
            y = ln6Var.g() - ln6Var.a();
        } else {
            int length = ln6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ln6 ln6Var2 = ln6VarArr[i2];
                    if (ln6Var2.next()) {
                        y = ln6Var2.g() - ln6Var2.a();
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
            e = e(((kn6) ate.b(list)).d);
        }
        if (e != -1) {
            i3 = ((kn6) ate.b(list)).e;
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
        kn6 kn6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((kn6) ate.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            kn6Var = null;
        } else {
            kn6Var = (kn6) ate.b(list);
        }
        this.v = kn6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = xec.H(((kn6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            ip4 ip4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                kn6 kn6Var2 = (kn6) list.get(i3);
                ip4 ip4Var2 = kn6Var2.d;
                if (xec.H(kn6Var2.h - j, this.r) >= j3 && ip4Var2.k < ip4Var.k && (i = ip4Var2.B) != -1 && i <= this.m && (i2 = ip4Var2.A) != -1 && i2 <= this.l && i < ip4Var.B) {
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
        ip4[] ip4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            ip4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                ip4 ip4Var = ip4VarArr[i3];
                int max = Math.max(ip4Var.A, ip4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    ip4 ip4Var2 = ip4VarArr[num.intValue()];
                    boolean z = ip4Var2.o;
                    if ((!z || ip4Var.o) && ((!z && ip4Var.o) || ip4Var.k < ip4Var2.k)) {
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
                if (ip4VarArr[intValue].o) {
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
            ip4 ip4Var3 = ip4VarArr[i2];
            int i7 = ip4Var3.k;
            if (!ip4Var3.o) {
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
        op5 op5Var = this.p;
        if (op5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < op5Var.size() - 1 && ((la) op5Var.get(i)).a < b) {
            i++;
        }
        la laVar = (la) op5Var.get(i - 1);
        la laVar2 = (la) op5Var.get(i);
        long j3 = laVar.a;
        return laVar.b + ((((float) (b - j3)) / ((float) (laVar2.a - j3))) * ((float) (laVar2.b - j2)));
    }
}
