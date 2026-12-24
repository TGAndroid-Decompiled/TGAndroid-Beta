package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class qa extends rj0 {
    public final yf3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final b16 p;
    public final f1c q;
    public float r;
    public int s;
    public int t;
    public long u;
    public g07 v;

    public qa(rmc rmcVar, int[] iArr, yf3 yf3Var, b16 b16Var) {
        super(0, rmcVar, iArr);
        this.h = yf3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = b16.q(b16Var);
        this.q = f1c.a;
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
            z06 z06Var = (z06) arrayList.get(i);
            if (z06Var != null) {
                z06Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            g07 g07Var = (g07) xef.c(list);
            long j = g07Var.h;
            if (j != -9223372036854775807L) {
                long j2 = g07Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, h07[] h07VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < h07VarArr.length && h07VarArr[i].next()) {
            h07 h07Var = h07VarArr[this.s];
            y = h07Var.u0() - h07Var.B();
        } else {
            int length = h07VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    h07 h07Var2 = h07VarArr[i2];
                    if (h07Var2.next()) {
                        y = h07Var2.u0() - h07Var2.B();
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
            e = e(((g07) xef.c(list)).d);
        }
        if (e != -1) {
            i3 = ((g07) xef.c(list)).e;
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
        g07 g07Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((g07) xef.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            g07Var = null;
        } else {
            g07Var = (g07) xef.c(list);
        }
        this.v = g07Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = ayc.J(((g07) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            ix4 ix4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                g07 g07Var2 = (g07) list.get(i3);
                ix4 ix4Var2 = g07Var2.d;
                if (ayc.J(g07Var2.h - j, this.r) >= j3 && ix4Var2.k < ix4Var.k && (i = ix4Var2.B) != -1 && i <= this.m && (i2 = ix4Var2.A) != -1 && i2 <= this.l && i < ix4Var.B) {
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
        ix4[] ix4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            ix4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                ix4 ix4Var = ix4VarArr[i3];
                int max = Math.max(ix4Var.A, ix4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    ix4 ix4Var2 = ix4VarArr[num.intValue()];
                    boolean z = ix4Var2.o;
                    if ((!z || ix4Var.o) && ((!z && ix4Var.o) || ix4Var.k < ix4Var2.k)) {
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
                if (ix4VarArr[intValue].o) {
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
            ix4 ix4Var3 = ix4VarArr[i2];
            int i7 = ix4Var3.k;
            if (!ix4Var3.o) {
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
        b16 b16Var = this.p;
        if (b16Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < b16Var.size() - 1 && ((pa) b16Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) b16Var.get(i - 1);
        pa paVar2 = (pa) b16Var.get(i);
        long j3 = paVar.a;
        return paVar.b + ((((float) (b - j3)) / ((float) (paVar2.a - j3))) * ((float) (paVar2.b - j2)));
    }
}
