package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class qa extends ri0 {
    public final ve3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final uz5 p;
    public final dzb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public vy6 v;

    public qa(nkc nkcVar, int[] iArr, ve3 ve3Var, uz5 uz5Var) {
        super(0, nkcVar, iArr);
        this.h = ve3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = uz5.q(uz5Var);
        this.q = dzb.a;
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
            sz5 sz5Var = (sz5) arrayList.get(i);
            if (sz5Var != null) {
                sz5Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            vy6 vy6Var = (vy6) kcf.c(list);
            long j = vy6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = vy6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, wy6[] wy6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < wy6VarArr.length && wy6VarArr[i].next()) {
            wy6 wy6Var = wy6VarArr[this.s];
            y = wy6Var.n0() - wy6Var.B();
        } else {
            int length = wy6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    wy6 wy6Var2 = wy6VarArr[i2];
                    if (wy6Var2.next()) {
                        y = wy6Var2.n0() - wy6Var2.B();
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
            e = e(((vy6) kcf.c(list)).d);
        }
        if (e != -1) {
            i3 = ((vy6) kcf.c(list)).e;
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
        vy6 vy6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((vy6) kcf.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            vy6Var = null;
        } else {
            vy6Var = (vy6) kcf.c(list);
        }
        this.v = vy6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = ovc.J(((vy6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            ew4 ew4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                vy6 vy6Var2 = (vy6) list.get(i3);
                ew4 ew4Var2 = vy6Var2.d;
                if (ovc.J(vy6Var2.h - j, this.r) >= j3 && ew4Var2.k < ew4Var.k && (i = ew4Var2.B) != -1 && i <= this.m && (i2 = ew4Var2.A) != -1 && i2 <= this.l && i < ew4Var.B) {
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
        ew4[] ew4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            ew4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                ew4 ew4Var = ew4VarArr[i3];
                int max = Math.max(ew4Var.A, ew4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    ew4 ew4Var2 = ew4VarArr[num.intValue()];
                    boolean z = ew4Var2.o;
                    if ((!z || ew4Var.o) && ((!z && ew4Var.o) || ew4Var.k < ew4Var2.k)) {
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
                if (ew4VarArr[intValue].o) {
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
            ew4 ew4Var3 = ew4VarArr[i2];
            int i7 = ew4Var3.k;
            if (!ew4Var3.o) {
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
        uz5 uz5Var = this.p;
        if (uz5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < uz5Var.size() - 1 && ((pa) uz5Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) uz5Var.get(i - 1);
        pa paVar2 = (pa) uz5Var.get(i);
        long j3 = paVar.a;
        return paVar.b + ((((float) (b - j3)) / ((float) (paVar2.a - j3))) * ((float) (paVar2.b - j2)));
    }
}
