package defpackage;

import android.util.Pair;
public abstract class h2c {
    public static final d2c a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = nmc.a;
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
        if (obj == cs6.h) {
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

    public final int d(int i, e2c e2cVar, g2c g2cVar, int i2, boolean z) {
        int i3 = f(i, e2cVar, false).c;
        if (m(i3, g2cVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, g2cVar, 0L).m;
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
                    prb.a();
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
            if (obj instanceof h2c) {
                h2c h2cVar = (h2c) obj;
                if (h2cVar.o() == o() && h2cVar.h() == h()) {
                    g2c g2cVar = new g2c();
                    e2c e2cVar = new e2c();
                    g2c g2cVar2 = new g2c();
                    e2c e2cVar2 = new e2c();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, g2cVar, 0L).equals(h2cVar.m(i, g2cVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, e2cVar, true).equals(h2cVar.f(i2, e2cVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == h2cVar.a(true) && (c2 = c(true)) == h2cVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == h2cVar.e(a2, 0, true)) {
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

    public e2c f(int i, e2c e2cVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = cs6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        e2cVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return e2cVar;
    }

    public e2c g(Object obj, e2c e2cVar) {
        return f(b(obj), e2cVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        g2c g2cVar = new g2c();
        e2c e2cVar = new e2c();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, g2cVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, e2cVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(g2c g2cVar, e2c e2cVar, int i, long j) {
        Pair j2 = j(g2cVar, e2cVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(g2c g2cVar, e2c e2cVar, int i, long j, long j2) {
        k7f.j(i, o());
        m(i, g2cVar, j2);
        if (j == -9223372036854775807L) {
            j = g2cVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = g2cVar.m;
        f(i2, e2cVar, false);
        while (i2 < g2cVar.n && e2cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, e2cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, e2cVar, true);
        long j3 = j - e2cVar.e;
        long j4 = e2cVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = e2cVar.b;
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
                    prb.a();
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
        return cs6.h;
    }

    public g2c m(int i, g2c g2cVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, g2c g2cVar) {
        m(i, g2cVar, 0L);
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
