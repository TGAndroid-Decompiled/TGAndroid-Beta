package defpackage;
public abstract class u0f {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return y3f.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return y3f.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        wd6.i(jl9.j(i2, "negative size: "));
        return null;
    }

    public static void b(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void c(int i, String str, boolean z) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, Integer.valueOf(i)));
    }

    public static void d(long j, String str, boolean z) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, Long.valueOf(j)));
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        wd6.i(str);
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        vd8.d();
    }

    public static void g(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void h(boolean z, String str, Comparable comparable) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, comparable));
    }

    public static void i(boolean z, String str, Object obj, Comparable comparable) {
        if (z) {
            return;
        }
        wd6.i(y3f.a(str, obj, comparable));
    }

    public static void j(int i, int i2) {
        String a;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                wd6.i(jl9.j(i2, "negative size: "));
                return;
            }
            a = y3f.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            a = y3f.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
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
        p4d.j(str);
    }

    public static void m(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return;
        }
        js3.g(a(i, i2, "index"));
    }

    public static void n(int i, int i2, int i3) {
        String a;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                a = y3f.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                a = a(i2, i3, "end index");
            }
        } else {
            a = a(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(a);
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        llb.g(str);
    }

    public static void p(boolean z) {
        if (z) {
            return;
        }
        llb.c();
    }
}
