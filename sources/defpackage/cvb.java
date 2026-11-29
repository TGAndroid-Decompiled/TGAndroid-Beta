package defpackage;

import android.util.Pair;
public abstract class cvb {
    public static final yub a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ifc.a;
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
        if (obj == jn6.h) {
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

    public final int d(int i, zub zubVar, bvb bvbVar, int i2, boolean z) {
        int i3 = f(i, zubVar, false).c;
        if (m(i3, bvbVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, bvbVar, 0L).m;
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
                    okb.c();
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
            if (obj instanceof cvb) {
                cvb cvbVar = (cvb) obj;
                if (cvbVar.o() == o() && cvbVar.h() == h()) {
                    bvb bvbVar = new bvb();
                    zub zubVar = new zub();
                    bvb bvbVar2 = new bvb();
                    zub zubVar2 = new zub();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, bvbVar, 0L).equals(cvbVar.m(i, bvbVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, zubVar, true).equals(cvbVar.f(i2, zubVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == cvbVar.a(true) && (c2 = c(true)) == cvbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == cvbVar.e(a2, 0, true)) {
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

    public zub f(int i, zub zubVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = jn6.h;
        } else {
            num = null;
            obj = null;
        }
        ea eaVar = ea.c;
        zubVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return zubVar;
    }

    public zub g(Object obj, zub zubVar) {
        return f(b(obj), zubVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        bvb bvbVar = new bvb();
        zub zubVar = new zub();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, bvbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, zubVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(bvb bvbVar, zub zubVar, int i, long j) {
        Pair j2 = j(bvbVar, zubVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(bvb bvbVar, zub zubVar, int i, long j, long j2) {
        kze.j(i, o());
        m(i, bvbVar, j2);
        if (j == -9223372036854775807L) {
            j = bvbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = bvbVar.m;
        f(i2, zubVar, false);
        while (i2 < bvbVar.n && zubVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, zubVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, zubVar, true);
        long j3 = j - zubVar.e;
        long j4 = zubVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = zubVar.b;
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
                    okb.c();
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
        return jn6.h;
    }

    public bvb m(int i, bvb bvbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, bvb bvbVar) {
        m(i, bvbVar, 0L);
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
