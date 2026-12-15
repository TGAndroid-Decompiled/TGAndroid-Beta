package defpackage;
public abstract class g5f {
    public static jp a(s68 s68Var) {
        String str;
        int m = s68Var.m();
        if (s68Var.m() == 1684108385) {
            int m2 = s68Var.m();
            byte[] bArr = i01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                ct8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            s68Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            s68Var.k(0, i2, bArr2);
            return new jp(3, str, null, bArr2);
        }
        jqd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static nvb b(int i, s68 s68Var, String str) {
        int m = s68Var.m();
        if (s68Var.m() == 1684108385 && m >= 22) {
            s68Var.O(10);
            int H = s68Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = s68Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new nvb(str, null, yu5.u(valueOf));
            }
        }
        jqd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(v06.e(i)));
        return null;
    }

    public static int c(s68 s68Var) {
        int m = s68Var.m();
        if (s68Var.m() == 1684108385) {
            s68Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (s68Var.j() & 128) == 0) {
                            return s68Var.E();
                        }
                    } else {
                        return s68Var.D();
                    }
                } else {
                    return s68Var.H();
                }
            } else {
                return s68Var.A();
            }
        }
        jqd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static gs5 d(int i, String str, s68 s68Var, boolean z, boolean z2) {
        int c = c(s68Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new nvb(str, null, yu5.u(Integer.toString(c)));
            }
            return new pp2("und", str, Integer.toString(c));
        }
        jqd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(v06.e(i)));
        return null;
    }

    public static nvb e(int i, s68 s68Var, String str) {
        int m = s68Var.m();
        if (s68Var.m() == 1684108385) {
            s68Var.O(8);
            return new nvb(str, null, yu5.u(s68Var.w(m - 16)));
        }
        jqd.f("MetadataUtil", "Failed to parse text attribute: ".concat(v06.e(i)));
        return null;
    }

    public static void f(int i, km7 km7Var, gs4 gs4Var, km7 km7Var2, km7... km7VarArr) {
        im7[] im7VarArr;
        if (km7Var2 == null) {
            km7Var2 = new km7(new im7[0]);
        }
        if (km7Var != null) {
            vu5 p = yu5.p();
            for (im7 im7Var : km7Var.a) {
                if (ps6.class.isAssignableFrom(im7Var.getClass())) {
                    p.c((im7) ps6.class.cast(im7Var));
                }
            }
            wu5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                ps6 ps6Var = (ps6) listIterator.next();
                if (!ps6Var.a.equals("com.android.capture.fps") || i == 2) {
                    km7Var2 = km7Var2.a(ps6Var);
                }
            }
        }
        for (km7 km7Var3 : km7VarArr) {
            km7Var2 = km7Var2.b(km7Var3);
        }
        if (km7Var2.a.length > 0) {
            gs4Var.l = km7Var2;
        }
    }
}
