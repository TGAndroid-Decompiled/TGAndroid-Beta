package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class qa extends ei0 {
    public final uc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final cu5 p;
    public final ipb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public bs6 v;

    public qa(fac facVar, int[] iArr, uc3 uc3Var, long j, long j2, long j3, cu5 cu5Var) {
        super(0, facVar, iArr);
        if (j3 < j) {
            ood.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = uc3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = cu5.q(cu5Var);
        this.q = ipb.a;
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
            zt5 zt5Var = (zt5) arrayList.get(i);
            if (zt5Var != null) {
                zt5Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            bs6 bs6Var = (bs6) nze.b(list);
            long j = bs6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = bs6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, cs6[] cs6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < cs6VarArr.length && cs6VarArr[i].next()) {
            cs6 cs6Var = cs6VarArr[this.s];
            y = cs6Var.i() - cs6Var.a();
        } else {
            int length = cs6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    cs6 cs6Var2 = cs6VarArr[i2];
                    if (cs6Var2.next()) {
                        y = cs6Var2.i() - cs6Var2.a();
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
            e = e(((bs6) nze.b(list)).d);
        }
        if (e != -1) {
            i3 = ((bs6) nze.b(list)).e;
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
        bs6 bs6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((bs6) nze.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            bs6Var = null;
        } else {
            bs6Var = (bs6) nze.b(list);
        }
        this.v = bs6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = wkc.H(((bs6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            ur4 ur4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                bs6 bs6Var2 = (bs6) list.get(i3);
                ur4 ur4Var2 = bs6Var2.d;
                if (wkc.H(bs6Var2.h - j, this.r) >= j3 && ur4Var2.k < ur4Var.k && (i = ur4Var2.B) != -1 && i <= this.m && (i2 = ur4Var2.A) != -1 && i2 <= this.l && i < ur4Var.B) {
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
        ur4[] ur4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            ur4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                ur4 ur4Var = ur4VarArr[i3];
                int max = Math.max(ur4Var.A, ur4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    ur4 ur4Var2 = ur4VarArr[num.intValue()];
                    boolean z = ur4Var2.o;
                    if ((!z || ur4Var.o) && ((!z && ur4Var.o) || ur4Var.k < ur4Var2.k)) {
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
                if (ur4VarArr[intValue].o) {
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
            ur4 ur4Var3 = ur4VarArr[i2];
            int i7 = ur4Var3.k;
            if (!ur4Var3.o) {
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
        cu5 cu5Var = this.p;
        if (cu5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < cu5Var.size() - 1 && ((pa) cu5Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) cu5Var.get(i - 1);
        pa paVar2 = (pa) cu5Var.get(i);
        long j3 = paVar.a;
        return paVar.b + ((((float) (b - j3)) / ((float) (paVar2.a - j3))) * ((float) (paVar2.b - j2)));
    }
}
