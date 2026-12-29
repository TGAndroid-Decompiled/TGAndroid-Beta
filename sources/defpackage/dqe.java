package defpackage;

import android.util.Pair;
public abstract class dqe {
    public static final zpe a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = lbf.a;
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
        if (obj == lt6.h) {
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

    public final int d(int i, aqe aqeVar, cqe cqeVar, int i2, boolean z) {
        int i3 = f(i, aqeVar, false).c;
        if (m(i3, cqeVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, cqeVar, 0L).m;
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
                    rfe.a();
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
            if (obj instanceof dqe) {
                dqe dqeVar = (dqe) obj;
                if (dqeVar.o() == o() && dqeVar.h() == h()) {
                    cqe cqeVar = new cqe();
                    aqe aqeVar = new aqe();
                    cqe cqeVar2 = new cqe();
                    aqe aqeVar2 = new aqe();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, cqeVar, 0L).equals(dqeVar.m(i, cqeVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, aqeVar, true).equals(dqeVar.f(i2, aqeVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == dqeVar.a(true) && (c2 = c(true)) == dqeVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == dqeVar.e(a2, 0, true)) {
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

    public aqe f(int i, aqe aqeVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = lt6.h;
        } else {
            num = null;
            obj = null;
        }
        fa faVar = fa.c;
        aqeVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return aqeVar;
    }

    public aqe g(Object obj, aqe aqeVar) {
        return f(b(obj), aqeVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        cqe cqeVar = new cqe();
        aqe aqeVar = new aqe();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, cqeVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, aqeVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(cqe cqeVar, aqe aqeVar, int i, long j) {
        Pair j2 = j(cqeVar, aqeVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(cqe cqeVar, aqe aqeVar, int i, long j, long j2) {
        wyh.j(i, o());
        m(i, cqeVar, j2);
        if (j == -9223372036854775807L) {
            j = cqeVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cqeVar.m;
        f(i2, aqeVar, false);
        while (i2 < cqeVar.n && aqeVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, aqeVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, aqeVar, true);
        long j3 = j - aqeVar.e;
        long j4 = aqeVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = aqeVar.b;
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
                    rfe.a();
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
        return lt6.h;
    }

    public cqe m(int i, cqe cqeVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, cqe cqeVar) {
        m(i, cqeVar, 0L);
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
