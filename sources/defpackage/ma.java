package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class ma extends gh0 {
    public final rb3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final pr5 p;
    public final xlb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public lp6 v;

    public ma(w6c w6cVar, int[] iArr, rb3 rb3Var, long j, long j2, long j3, pr5 pr5Var) {
        super(0, w6cVar, iArr);
        if (j3 < j) {
            ald.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = rb3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = pr5.q(pr5Var);
        this.q = xlb.a;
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
            mr5 mr5Var = (mr5) arrayList.get(i);
            if (mr5Var != null) {
                mr5Var.c(new la(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            lp6 lp6Var = (lp6) zve.b(list);
            long j = lp6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = lp6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, mp6[] mp6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < mp6VarArr.length && mp6VarArr[i].next()) {
            mp6 mp6Var = mp6VarArr[this.s];
            y = mp6Var.i() - mp6Var.a();
        } else {
            int length = mp6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    mp6 mp6Var2 = mp6VarArr[i2];
                    if (mp6Var2.next()) {
                        y = mp6Var2.i() - mp6Var2.a();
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
            e = e(((lp6) zve.b(list)).d);
        }
        if (e != -1) {
            i3 = ((lp6) zve.b(list)).e;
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
        lp6 lp6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((lp6) zve.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            lp6Var = null;
        } else {
            lp6Var = (lp6) zve.b(list);
        }
        this.v = lp6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = jhc.H(((lp6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            kq4 kq4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                lp6 lp6Var2 = (lp6) list.get(i3);
                kq4 kq4Var2 = lp6Var2.d;
                if (jhc.H(lp6Var2.h - j, this.r) >= j3 && kq4Var2.k < kq4Var.k && (i = kq4Var2.B) != -1 && i <= this.m && (i2 = kq4Var2.A) != -1 && i2 <= this.l && i < kq4Var.B) {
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
        kq4[] kq4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            kq4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                kq4 kq4Var = kq4VarArr[i3];
                int max = Math.max(kq4Var.A, kq4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    kq4 kq4Var2 = kq4VarArr[num.intValue()];
                    boolean z = kq4Var2.o;
                    if ((!z || kq4Var.o) && ((!z && kq4Var.o) || kq4Var.k < kq4Var2.k)) {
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
                if (kq4VarArr[intValue].o) {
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
            kq4 kq4Var3 = kq4VarArr[i2];
            int i7 = kq4Var3.k;
            if (!kq4Var3.o) {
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
        pr5 pr5Var = this.p;
        if (pr5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < pr5Var.size() - 1 && ((la) pr5Var.get(i)).a < b) {
            i++;
        }
        la laVar = (la) pr5Var.get(i - 1);
        la laVar2 = (la) pr5Var.get(i);
        long j3 = laVar.a;
        return laVar.b + ((((float) (b - j3)) / ((float) (laVar2.a - j3))) * ((float) (laVar2.b - j2)));
    }
}
