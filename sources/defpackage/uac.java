package defpackage;

import android.util.Pair;
public abstract class uac {
    public static final qac a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ovc.a;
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
        if (obj == zx6.h) {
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

    public final int d(int i, rac racVar, tac tacVar, int i2, boolean z) {
        int i3 = f(i, racVar, false).c;
        if (m(i3, tacVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, tacVar, 0L).m;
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
                    wzb.a();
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
            if (obj instanceof uac) {
                uac uacVar = (uac) obj;
                if (uacVar.o() == o() && uacVar.h() == h()) {
                    tac tacVar = new tac();
                    rac racVar = new rac();
                    tac tacVar2 = new tac();
                    rac racVar2 = new rac();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, tacVar, 0L).equals(uacVar.m(i, tacVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, racVar, true).equals(uacVar.f(i2, racVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == uacVar.a(true) && (c2 = c(true)) == uacVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == uacVar.e(a2, 0, true)) {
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

    public rac f(int i, rac racVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = zx6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        racVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return racVar;
    }

    public rac g(Object obj, rac racVar) {
        return f(b(obj), racVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        tac tacVar = new tac();
        rac racVar = new rac();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, tacVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, racVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(tac tacVar, rac racVar, int i, long j) {
        Pair j2 = j(tacVar, racVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(tac tacVar, rac racVar, int i, long j, long j2) {
        nif.j(i, o());
        m(i, tacVar, j2);
        if (j == -9223372036854775807L) {
            j = tacVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = tacVar.m;
        f(i2, racVar, false);
        while (i2 < tacVar.n && racVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, racVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, racVar, true);
        long j3 = j - racVar.e;
        long j4 = racVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = racVar.b;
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
                    wzb.a();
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
        return zx6.h;
    }

    public tac m(int i, tac tacVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, tac tacVar) {
        m(i, tacVar, 0L);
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
