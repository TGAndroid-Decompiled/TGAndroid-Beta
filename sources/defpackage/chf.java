package defpackage;
public abstract class chf {
    public static kq a(yd8 yd8Var) {
        String str;
        int m = yd8Var.m();
        if (yd8Var.m() == 1684108385) {
            int m2 = yd8Var.m();
            byte[] bArr = v11.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                k09.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            yd8Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            yd8Var.k(0, i2, bArr2);
            return new kq(3, str, null, bArr2);
        }
        b2e.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static n4c b(int i, yd8 yd8Var, String str) {
        int m = yd8Var.m();
        if (yd8Var.m() == 1684108385 && m >= 22) {
            yd8Var.O(10);
            int H = yd8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = yd8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new n4c(str, null, x06.u(valueOf));
            }
        }
        b2e.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(g76.e(i)));
        return null;
    }

    public static int c(yd8 yd8Var) {
        int m = yd8Var.m();
        if (yd8Var.m() == 1684108385) {
            yd8Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (yd8Var.j() & 128) == 0) {
                            return yd8Var.E();
                        }
                    } else {
                        return yd8Var.D();
                    }
                } else {
                    return yd8Var.H();
                }
            } else {
                return yd8Var.A();
            }
        }
        b2e.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static ey5 d(int i, String str, yd8 yd8Var, boolean z, boolean z2) {
        int c = c(yd8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new n4c(str, null, x06.u(Integer.toString(c)));
            }
            return new ur2("und", str, Integer.toString(c));
        }
        b2e.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(g76.e(i)));
        return null;
    }

    public static n4c e(int i, yd8 yd8Var, String str) {
        int m = yd8Var.m();
        if (yd8Var.m() == 1684108385) {
            yd8Var.O(8);
            return new n4c(str, null, x06.u(yd8Var.w(m - 16)));
        }
        b2e.g("MetadataUtil", "Failed to parse text attribute: ".concat(g76.e(i)));
        return null;
    }

    public static void f(int i, ct7 ct7Var, fx4 fx4Var, ct7 ct7Var2, ct7... ct7VarArr) {
        at7[] at7VarArr;
        if (ct7Var2 == null) {
            ct7Var2 = new ct7(new at7[0]);
        }
        if (ct7Var != null) {
            v06 p = x06.p();
            for (at7 at7Var : ct7Var.a) {
                if (kz6.class.isAssignableFrom(at7Var.getClass())) {
                    p.c((at7) kz6.class.cast(at7Var));
                }
            }
            zv4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                kz6 kz6Var = (kz6) listIterator.next();
                if (!kz6Var.a.equals("com.android.capture.fps") || i == 2) {
                    ct7Var2 = ct7Var2.a(kz6Var);
                }
            }
        }
        for (ct7 ct7Var3 : ct7VarArr) {
            ct7Var2 = ct7Var2.b(ct7Var3);
        }
        if (ct7Var2.a.length > 0) {
            fx4Var.l = ct7Var2;
        }
    }
}
