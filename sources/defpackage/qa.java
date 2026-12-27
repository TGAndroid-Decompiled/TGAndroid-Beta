package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class qa extends oj0 {
    public final qf3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final t06 p;
    public final y0c q;
    public float r;
    public int s;
    public int t;
    public long u;
    public yz6 v;

    public qa(v5e v5eVar, int[] iArr, qf3 qf3Var, t06 t06Var) {
        super(0, v5eVar, iArr);
        this.h = qf3Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = t06.q(t06Var);
        this.q = y0c.a;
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
            r06 r06Var = (r06) arrayList.get(i);
            if (r06Var != null) {
                r06Var.c(new pa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            yz6 yz6Var = (yz6) hyg.c(list);
            long j = yz6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = yz6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, zz6[] zz6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < zz6VarArr.length && zz6VarArr[i].next()) {
            zz6 zz6Var = zz6VarArr[this.s];
            y = zz6Var.j0() - zz6Var.y();
        } else {
            int length = zz6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    zz6 zz6Var2 = zz6VarArr[i2];
                    if (zz6Var2.next()) {
                        y = zz6Var2.j0() - zz6Var2.y();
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
            e = e(((yz6) hyg.c(list)).d);
        }
        if (e != -1) {
            i3 = ((yz6) hyg.c(list)).e;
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
        yz6 yz6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((yz6) hyg.c(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            yz6Var = null;
        } else {
            yz6Var = (yz6) hyg.c(list);
        }
        this.v = yz6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long J = ghe.J(((yz6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (J >= j3) {
            cx4 cx4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                yz6 yz6Var2 = (yz6) list.get(i3);
                cx4 cx4Var2 = yz6Var2.d;
                if (ghe.J(yz6Var2.h - j, this.r) >= j3 && cx4Var2.k < cx4Var.k && (i = cx4Var2.B) != -1 && i <= this.m && (i2 = cx4Var2.A) != -1 && i2 <= this.l && i < cx4Var.B) {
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
        cx4[] cx4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            cx4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                cx4 cx4Var = cx4VarArr[i3];
                int max = Math.max(cx4Var.A, cx4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    cx4 cx4Var2 = cx4VarArr[num.intValue()];
                    boolean z = cx4Var2.o;
                    if ((!z || cx4Var.o) && ((!z && cx4Var.o) || cx4Var.k < cx4Var2.k)) {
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
                if (cx4VarArr[intValue].o) {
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
            cx4 cx4Var3 = cx4VarArr[i2];
            int i7 = cx4Var3.k;
            if (!cx4Var3.o) {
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
        t06 t06Var = this.p;
        if (t06Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < t06Var.size() - 1 && ((pa) t06Var.get(i)).a < b) {
            i++;
        }
        pa paVar = (pa) t06Var.get(i - 1);
        pa paVar2 = (pa) t06Var.get(i);
        long j3 = paVar.a;
        return paVar.b + ((((float) (b - j3)) / ((float) (paVar2.a - j3))) * ((float) (paVar2.b - j2)));
    }
}
