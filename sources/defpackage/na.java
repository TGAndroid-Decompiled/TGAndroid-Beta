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
    public final js5 p;
    public final rmb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public eq6 v;

    public na(r7c r7cVar, int[] iArr, kc3 kc3Var, long j, long j2, long j3, js5 js5Var) {
        super(0, r7cVar, iArr);
        if (j3 < j) {
            bmd.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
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
        this.p = js5.q(js5Var);
        this.q = rmb.a;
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
            gs5 gs5Var = (gs5) arrayList.get(i);
            if (gs5Var != null) {
                gs5Var.c(new ma(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            eq6 eq6Var = (eq6) ywe.b(list);
            long j = eq6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = eq6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, fq6[] fq6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < fq6VarArr.length && fq6VarArr[i].next()) {
            fq6 fq6Var = fq6VarArr[this.s];
            y = fq6Var.i() - fq6Var.a();
        } else {
            int length = fq6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    fq6 fq6Var2 = fq6VarArr[i2];
                    if (fq6Var2.next()) {
                        y = fq6Var2.i() - fq6Var2.a();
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
            e = e(((eq6) ywe.b(list)).d);
        }
        if (e != -1) {
            i3 = ((eq6) ywe.b(list)).e;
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
        eq6 eq6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((eq6) ywe.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            eq6Var = null;
        } else {
            eq6Var = (eq6) ywe.b(list);
        }
        this.v = eq6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = hic.H(((eq6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            dr4 dr4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                eq6 eq6Var2 = (eq6) list.get(i3);
                dr4 dr4Var2 = eq6Var2.d;
                if (hic.H(eq6Var2.h - j, this.r) >= j3 && dr4Var2.k < dr4Var.k && (i = dr4Var2.B) != -1 && i <= this.m && (i2 = dr4Var2.A) != -1 && i2 <= this.l && i < dr4Var.B) {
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
        dr4[] dr4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            dr4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                dr4 dr4Var = dr4VarArr[i3];
                int max = Math.max(dr4Var.A, dr4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    dr4 dr4Var2 = dr4VarArr[num.intValue()];
                    boolean z = dr4Var2.o;
                    if ((!z || dr4Var.o) && ((!z && dr4Var.o) || dr4Var.k < dr4Var2.k)) {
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
                if (dr4VarArr[intValue].o) {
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
            dr4 dr4Var3 = dr4VarArr[i2];
            int i7 = dr4Var3.k;
            if (!dr4Var3.o) {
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
        js5 js5Var = this.p;
        if (js5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < js5Var.size() - 1 && ((ma) js5Var.get(i)).a < b) {
            i++;
        }
        ma maVar = (ma) js5Var.get(i - 1);
        ma maVar2 = (ma) js5Var.get(i);
        long j3 = maVar.a;
        return maVar.b + ((((float) (b - j3)) / ((float) (maVar2.a - j3))) * ((float) (maVar2.b - j2)));
    }
}
