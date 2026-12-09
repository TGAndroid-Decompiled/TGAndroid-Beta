package defpackage;

import android.util.Pair;
public abstract class o0c {
    public static final k0c a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = wkc.a;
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
        if (obj == hr6.h) {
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

    public final int d(int i, l0c l0cVar, n0c n0cVar, int i2, boolean z) {
        int i3 = f(i, l0cVar, false).c;
        if (m(i3, n0cVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, n0cVar, 0L).m;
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
                    bqb.b();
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
            if (obj instanceof o0c) {
                o0c o0cVar = (o0c) obj;
                if (o0cVar.o() == o() && o0cVar.h() == h()) {
                    n0c n0cVar = new n0c();
                    l0c l0cVar = new l0c();
                    n0c n0cVar2 = new n0c();
                    l0c l0cVar2 = new l0c();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, n0cVar, 0L).equals(o0cVar.m(i, n0cVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, l0cVar, true).equals(o0cVar.f(i2, l0cVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == o0cVar.a(true) && (c2 = c(true)) == o0cVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == o0cVar.e(a2, 0, true)) {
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

    public l0c f(int i, l0c l0cVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = hr6.h;
        } else {
            num = null;
            obj = null;
        }
        ga gaVar = ga.c;
        l0cVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return l0cVar;
    }

    public l0c g(Object obj, l0c l0cVar) {
        return f(b(obj), l0cVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        n0c n0cVar = new n0c();
        l0c l0cVar = new l0c();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, n0cVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, l0cVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(n0c n0cVar, l0c l0cVar, int i, long j) {
        Pair j2 = j(n0cVar, l0cVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(n0c n0cVar, l0c l0cVar, int i, long j, long j2) {
        p5f.j(i, o());
        m(i, n0cVar, j2);
        if (j == -9223372036854775807L) {
            j = n0cVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = n0cVar.m;
        f(i2, l0cVar, false);
        while (i2 < n0cVar.n && l0cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, l0cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, l0cVar, true);
        long j3 = j - l0cVar.e;
        long j4 = l0cVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = l0cVar.b;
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
                    bqb.b();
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
        return hr6.h;
    }

    public n0c m(int i, n0c n0cVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, n0c n0cVar) {
        m(i, n0cVar, 0L);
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
