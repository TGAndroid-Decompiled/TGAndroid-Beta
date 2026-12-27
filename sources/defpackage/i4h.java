package defpackage;
public abstract class i4h {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return h7h.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return h7h.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        po6.j(ayb.i(i2, "negative size: "));
        return null;
    }

    public static void b(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void c(int i, String str, boolean z) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, Integer.valueOf(i)));
    }

    public static void d(long j, String str, boolean z) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, Long.valueOf(j)));
    }

    public static void e(Object obj, boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        lf8.d();
    }

    public static void g(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void h(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, obj));
    }

    public static void i(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        po6.j(h7h.a(str, obj, obj2));
    }

    public static void j(int i, int i2) {
        String a;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                po6.j(ayb.i(i2, "negative size: "));
                return;
            }
            a = h7h.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a = h7h.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(a);
    }

    public static void k(Object obj) {
        obj.getClass();
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        yaf.i(str);
    }

    public static void m(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return;
        }
        bv3.d(a(i, i2, "index"));
    }

    public static void n(int i, int i2, int i3) {
        String a;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                a = h7h.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                a = a(i2, i3, "end index");
            }
        } else {
            a = a(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(a);
    }

    public static void o(int i, String str, boolean z) {
        if (z) {
            return;
        }
        dld.b(h7h.a(str, Integer.valueOf(i)));
    }

    public static void p(Object obj, boolean z) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    public static void q(boolean z) {
        if (z) {
            return;
        }
        dld.a();
    }

    public static void r(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        dld.b(h7h.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void s(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        dld.b(h7h.a(str, obj));
    }
}
