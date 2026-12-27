package defpackage;

import android.util.Pair;
public abstract class awd {
    public static final wvd a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ghe.a;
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
        if (obj == cz6.h) {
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

    public final int d(int i, xvd xvdVar, zvd zvdVar, int i2, boolean z) {
        int i3 = f(i, xvdVar, false).c;
        if (m(i3, zvdVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, zvdVar, 0L).m;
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
                    dld.a();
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
            if (obj instanceof awd) {
                awd awdVar = (awd) obj;
                if (awdVar.o() == o() && awdVar.h() == h()) {
                    zvd zvdVar = new zvd();
                    xvd xvdVar = new xvd();
                    zvd zvdVar2 = new zvd();
                    xvd xvdVar2 = new xvd();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, zvdVar, 0L).equals(awdVar.m(i, zvdVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, xvdVar, true).equals(awdVar.f(i2, xvdVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == awdVar.a(true) && (c2 = c(true)) == awdVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == awdVar.e(a2, 0, true)) {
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

    public xvd f(int i, xvd xvdVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = cz6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        xvdVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return xvdVar;
    }

    public xvd g(Object obj, xvd xvdVar) {
        return f(b(obj), xvdVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        zvd zvdVar = new zvd();
        xvd xvdVar = new xvd();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, zvdVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, xvdVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(zvd zvdVar, xvd xvdVar, int i, long j) {
        Pair j2 = j(zvdVar, xvdVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(zvd zvdVar, xvd xvdVar, int i, long j, long j2) {
        i4h.j(i, o());
        m(i, zvdVar, j2);
        if (j == -9223372036854775807L) {
            j = zvdVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = zvdVar.m;
        f(i2, xvdVar, false);
        while (i2 < zvdVar.n && xvdVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, xvdVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, xvdVar, true);
        long j3 = j - xvdVar.e;
        long j4 = xvdVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = xvdVar.b;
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
                    dld.a();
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
        return cz6.h;
    }

    public zvd m(int i, zvd zvdVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, zvd zvdVar) {
        m(i, zvdVar, 0L);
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
