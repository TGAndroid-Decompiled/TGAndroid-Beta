package defpackage;

import android.util.Pair;
public abstract class nzb {
    public static final jzb a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = wjc.a;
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
        if (obj == up6.h) {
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

    public final int d(int i, kzb kzbVar, mzb mzbVar, int i2, boolean z) {
        int i3 = f(i, kzbVar, false).c;
        if (m(i3, mzbVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, mzbVar, 0L).m;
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
                    xob.b();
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
            if (obj instanceof nzb) {
                nzb nzbVar = (nzb) obj;
                if (nzbVar.o() == o() && nzbVar.h() == h()) {
                    mzb mzbVar = new mzb();
                    kzb kzbVar = new kzb();
                    mzb mzbVar2 = new mzb();
                    kzb kzbVar2 = new kzb();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, mzbVar, 0L).equals(nzbVar.m(i, mzbVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, kzbVar, true).equals(nzbVar.f(i2, kzbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == nzbVar.a(true) && (c2 = c(true)) == nzbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == nzbVar.e(a2, 0, true)) {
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

    public kzb f(int i, kzb kzbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = up6.h;
        } else {
            num = null;
            obj = null;
        }
        ea eaVar = ea.c;
        kzbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return kzbVar;
    }

    public kzb g(Object obj, kzb kzbVar) {
        return f(b(obj), kzbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        mzb mzbVar = new mzb();
        kzb kzbVar = new kzb();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, mzbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, kzbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(mzb mzbVar, kzb kzbVar, int i, long j) {
        Pair j2 = j(mzbVar, kzbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(mzb mzbVar, kzb kzbVar, int i, long j, long j2) {
        q4f.j(i, o());
        m(i, mzbVar, j2);
        if (j == -9223372036854775807L) {
            j = mzbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = mzbVar.m;
        f(i2, kzbVar, false);
        while (i2 < mzbVar.n && kzbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, kzbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, kzbVar, true);
        long j3 = j - kzbVar.e;
        long j4 = kzbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = kzbVar.b;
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
                    xob.b();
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
        return up6.h;
    }

    public mzb m(int i, mzb mzbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, mzb mzbVar) {
        m(i, mzbVar, 0L);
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
