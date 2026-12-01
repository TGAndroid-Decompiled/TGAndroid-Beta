package defpackage;

import android.util.Pair;
public abstract class exb {
    public static final axb a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = mhc.a;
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
        if (obj == po6.h) {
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

    public final int d(int i, bxb bxbVar, dxb dxbVar, int i2, boolean z) {
        int i3 = f(i, bxbVar, false).c;
        if (m(i3, dxbVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, dxbVar, 0L).m;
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
                    rmb.c();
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
            if (obj instanceof exb) {
                exb exbVar = (exb) obj;
                if (exbVar.o() == o() && exbVar.h() == h()) {
                    dxb dxbVar = new dxb();
                    bxb bxbVar = new bxb();
                    dxb dxbVar2 = new dxb();
                    bxb bxbVar2 = new bxb();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, dxbVar, 0L).equals(exbVar.m(i, dxbVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, bxbVar, true).equals(exbVar.f(i2, bxbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == exbVar.a(true) && (c2 = c(true)) == exbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == exbVar.e(a2, 0, true)) {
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

    public bxb f(int i, bxb bxbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = po6.h;
        } else {
            num = null;
            obj = null;
        }
        da daVar = da.c;
        bxbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return bxbVar;
    }

    public bxb g(Object obj, bxb bxbVar) {
        return f(b(obj), bxbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        dxb dxbVar = new dxb();
        bxb bxbVar = new bxb();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, dxbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, bxbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(dxb dxbVar, bxb bxbVar, int i, long j) {
        Pair j2 = j(dxbVar, bxbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(dxb dxbVar, bxb bxbVar, int i, long j, long j2) {
        y1f.j(i, o());
        m(i, dxbVar, j2);
        if (j == -9223372036854775807L) {
            j = dxbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = dxbVar.m;
        f(i2, bxbVar, false);
        while (i2 < dxbVar.n && bxbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, bxbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, bxbVar, true);
        long j3 = j - bxbVar.e;
        long j4 = bxbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = bxbVar.b;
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
                    rmb.c();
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
        return po6.h;
    }

    public dxb m(int i, dxb dxbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, dxb dxbVar) {
        m(i, dxbVar, 0L);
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
