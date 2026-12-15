package defpackage;

import android.util.Pair;
public abstract class a2c {
    public static final w1c a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = gmc.a;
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
        if (obj == as6.h) {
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

    public final int d(int i, x1c x1cVar, z1c z1cVar, int i2, boolean z) {
        int i3 = f(i, x1cVar, false).c;
        if (m(i3, z1cVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, z1cVar, 0L).m;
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
                    irb.a();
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
            if (obj instanceof a2c) {
                a2c a2cVar = (a2c) obj;
                if (a2cVar.o() == o() && a2cVar.h() == h()) {
                    z1c z1cVar = new z1c();
                    x1c x1cVar = new x1c();
                    z1c z1cVar2 = new z1c();
                    x1c x1cVar2 = new x1c();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, z1cVar, 0L).equals(a2cVar.m(i, z1cVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, x1cVar, true).equals(a2cVar.f(i2, x1cVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == a2cVar.a(true) && (c2 = c(true)) == a2cVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == a2cVar.e(a2, 0, true)) {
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

    public x1c f(int i, x1c x1cVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = as6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        x1cVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return x1cVar;
    }

    public x1c g(Object obj, x1c x1cVar) {
        return f(b(obj), x1cVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        z1c z1cVar = new z1c();
        x1c x1cVar = new x1c();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, z1cVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, x1cVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(z1c z1cVar, x1c x1cVar, int i, long j) {
        Pair j2 = j(z1cVar, x1cVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(z1c z1cVar, x1c x1cVar, int i, long j, long j2) {
        a7f.j(i, o());
        m(i, z1cVar, j2);
        if (j == -9223372036854775807L) {
            j = z1cVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = z1cVar.m;
        f(i2, x1cVar, false);
        while (i2 < z1cVar.n && x1cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, x1cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, x1cVar, true);
        long j3 = j - x1cVar.e;
        long j4 = x1cVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = x1cVar.b;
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
                    irb.a();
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
        return as6.h;
    }

    public z1c m(int i, z1c z1cVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, z1c z1cVar) {
        m(i, z1cVar, 0L);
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
