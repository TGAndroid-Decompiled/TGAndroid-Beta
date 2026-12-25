package defpackage;

import android.util.Pair;
public abstract class lbc {
    public static final hbc a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = swc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        if (p()) {
            return -1;
        }
        return 0;
    }

    public int b(Object obj) {
        if (obj == vy6.h) {
            return 0;
        }
        return -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, ibc ibcVar, kbc kbcVar, int i2, boolean z) {
        int i3 = f(i, ibcVar, false).c;
        if (m(i3, kbcVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, kbcVar, 0L).m;
        }
        return i + 1;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == c(z)) {
                        return a(z);
                    }
                } else {
                    qac.e();
                    return 0;
                }
            } else {
                return i;
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof lbc) {
                lbc lbcVar = (lbc) obj;
                if (lbcVar.o() == o() && lbcVar.h() == h()) {
                    kbc kbcVar = new kbc();
                    ibc ibcVar = new ibc();
                    kbc kbcVar2 = new kbc();
                    ibc ibcVar2 = new ibc();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, kbcVar, 0L).equals(lbcVar.m(i, kbcVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, ibcVar, true).equals(lbcVar.f(i2, ibcVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == lbcVar.a(true) && (c2 = c(true)) == lbcVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == lbcVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public ibc f(int i, ibc ibcVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = vy6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        ibcVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return ibcVar;
    }

    public ibc g(Object obj, ibc ibcVar) {
        return f(b(obj), ibcVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        kbc kbcVar = new kbc();
        ibc ibcVar = new ibc();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, kbcVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, ibcVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(kbc kbcVar, ibc ibcVar, int i, long j) {
        Pair j2 = j(kbcVar, ibcVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(kbc kbcVar, ibc ibcVar, int i, long j, long j2) {
        tjf.j(i, o());
        m(i, kbcVar, j2);
        if (j == -9223372036854775807L) {
            j = kbcVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = kbcVar.m;
        f(i2, ibcVar, false);
        while (i2 < kbcVar.n && ibcVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, ibcVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, ibcVar, true);
        long j3 = j - ibcVar.e;
        long j4 = ibcVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = ibcVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == a(z)) {
                        return c(z);
                    }
                } else {
                    qac.e();
                    return 0;
                }
            } else {
                return i;
            }
        } else if (i == a(z)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return vy6.h;
    }

    public kbc m(int i, kbc kbcVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, kbc kbcVar) {
        m(i, kbcVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        if (o() == 0) {
            return true;
        }
        return false;
    }
}
