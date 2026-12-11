package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class pa extends fi0 {
    public final sc3 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final bu5 p;
    public final epb q;
    public float r;
    public int s;
    public int t;
    public long u;
    public as6 v;

    public pa(z9c z9cVar, int[] iArr, sc3 sc3Var, long j, long j2, long j3, bu5 bu5Var) {
        super(0, z9cVar, iArr);
        if (j3 < j) {
            hod.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.h = sc3Var;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j3 * 1000;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = bu5.q(bu5Var);
        this.q = epb.a;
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
            yt5 yt5Var = (yt5) arrayList.get(i);
            if (yt5Var != null) {
                yt5Var.c(new oa(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            as6 as6Var = (as6) eze.b(list);
            long j = as6Var.h;
            if (j != -9223372036854775807L) {
                long j2 = as6Var.n;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void b(long j, long j2, long j3, List list, bs6[] bs6VarArr) {
        long y;
        int e;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        if (i < bs6VarArr.length && bs6VarArr[i].next()) {
            bs6 bs6Var = bs6VarArr[this.s];
            y = bs6Var.c() - bs6Var.a();
        } else {
            int length = bs6VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    bs6 bs6Var2 = bs6VarArr[i2];
                    if (bs6Var2.next()) {
                        y = bs6Var2.c() - bs6Var2.a();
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
            e = e(((as6) eze.b(list)).d);
        }
        if (e != -1) {
            i3 = ((as6) eze.b(list)).e;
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
        as6 as6Var;
        int i;
        int i2;
        this.q.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((as6) eze.b(list)).equals(this.v))) {
            return list.size();
        }
        this.u = elapsedRealtime;
        if (list.isEmpty()) {
            as6Var = null;
        } else {
            as6Var = (as6) eze.b(list);
        }
        this.v = as6Var;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long H = nkc.H(((as6) list.get(size - 1)).h - j, this.r);
        long j3 = this.k;
        if (H >= j3) {
            sr4 sr4Var = this.d[w(elapsedRealtime, -1, x(y(list)))];
            for (int i3 = 0; i3 < size; i3++) {
                as6 as6Var2 = (as6) list.get(i3);
                sr4 sr4Var2 = as6Var2.d;
                if (nkc.H(as6Var2.h - j, this.r) >= j3 && sr4Var2.k < sr4Var.k && (i = sr4Var2.B) != -1 && i <= this.m && (i2 = sr4Var2.A) != -1 && i2 <= this.l && i < sr4Var.B) {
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
        sr4[] sr4VarArr;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            sr4VarArr = this.d;
            if (i3 >= i4) {
                break;
            }
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                sr4 sr4Var = sr4VarArr[i3];
                int max = Math.max(sr4Var.A, sr4Var.B);
                if (!hashMap.containsKey(Integer.valueOf(max))) {
                    hashMap.put(Integer.valueOf(max), Integer.valueOf(i3));
                    arrayList.add(Integer.valueOf(i3));
                } else {
                    Integer num = (Integer) hashMap.get(Integer.valueOf(max));
                    sr4 sr4Var2 = sr4VarArr[num.intValue()];
                    boolean z = sr4Var2.o;
                    if ((!z || sr4Var.o) && ((!z && sr4Var.o) || sr4Var.k < sr4Var2.k)) {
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
                if (sr4VarArr[intValue].o) {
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
            sr4 sr4Var3 = sr4VarArr[i2];
            int i7 = sr4Var3.k;
            if (!sr4Var3.o) {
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
        bu5 bu5Var = this.p;
        if (bu5Var.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < bu5Var.size() - 1 && ((oa) bu5Var.get(i)).a < b) {
            i++;
        }
        oa oaVar = (oa) bu5Var.get(i - 1);
        oa oaVar2 = (oa) bu5Var.get(i);
        long j3 = oaVar.a;
        return oaVar.b + ((((float) (b - j3)) / ((float) (oaVar2.a - j3))) * ((float) (oaVar2.b - j2)));
    }
}
