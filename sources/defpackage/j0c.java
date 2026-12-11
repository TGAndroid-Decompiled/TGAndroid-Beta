package defpackage;

import android.util.Pair;
public abstract class j0c {
    public static final f0c a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = nkc.a;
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
        if (obj == gr6.h) {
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

    public final int d(int i, g0c g0cVar, i0c i0cVar, int i2, boolean z) {
        int i3 = f(i, g0cVar, false).c;
        if (m(i3, i0cVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, i0cVar, 0L).m;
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
                    xpb.b();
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
            if (obj instanceof j0c) {
                j0c j0cVar = (j0c) obj;
                if (j0cVar.o() == o() && j0cVar.h() == h()) {
                    i0c i0cVar = new i0c();
                    g0c g0cVar = new g0c();
                    i0c i0cVar2 = new i0c();
                    g0c g0cVar2 = new g0c();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, i0cVar, 0L).equals(j0cVar.m(i, i0cVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, g0cVar, true).equals(j0cVar.f(i2, g0cVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == j0cVar.a(true) && (c2 = c(true)) == j0cVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == j0cVar.e(a2, 0, true)) {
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

    public g0c f(int i, g0c g0cVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = gr6.h;
        } else {
            num = null;
            obj = null;
        }
        ga gaVar = ga.c;
        g0cVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return g0cVar;
    }

    public g0c g(Object obj, g0c g0cVar) {
        return f(b(obj), g0cVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        i0c i0cVar = new i0c();
        g0c g0cVar = new g0c();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, i0cVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, g0cVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(i0c i0cVar, g0c g0cVar, int i, long j) {
        Pair j2 = j(i0cVar, g0cVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(i0c i0cVar, g0c g0cVar, int i, long j, long j2) {
        g5f.j(i, o());
        m(i, i0cVar, j2);
        if (j == -9223372036854775807L) {
            j = i0cVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = i0cVar.m;
        f(i2, g0cVar, false);
        while (i2 < i0cVar.n && g0cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, g0cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, g0cVar, true);
        long j3 = j - g0cVar.e;
        long j4 = g0cVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = g0cVar.b;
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
                    xpb.b();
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
        return gr6.h;
    }

    public i0c m(int i, i0c i0cVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, i0c i0cVar) {
        m(i, i0cVar, 0L);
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
