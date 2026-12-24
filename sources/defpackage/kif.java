package defpackage;
public abstract class kif {
    public static kq a(ye8 ye8Var) {
        String str;
        int m = ye8Var.m();
        if (ye8Var.m() == 1684108385) {
            int m2 = ye8Var.m();
            byte[] bArr = x11.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                j19.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            ye8Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            ye8Var.k(0, i2, bArr2);
            return new kq(3, str, null, bArr2);
        }
        j3e.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static t5c b(int i, ye8 ye8Var, String str) {
        int m = ye8Var.m();
        if (ye8Var.m() == 1684108385 && m >= 22) {
            ye8Var.O(10);
            int H = ye8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = ye8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new t5c(str, null, b16.u(valueOf));
            }
        }
        j3e.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(j76.e(i)));
        return null;
    }

    public static int c(ye8 ye8Var) {
        int m = ye8Var.m();
        if (ye8Var.m() == 1684108385) {
            ye8Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (ye8Var.j() & 128) == 0) {
                            return ye8Var.E();
                        }
                    } else {
                        return ye8Var.D();
                    }
                } else {
                    return ye8Var.H();
                }
            } else {
                return ye8Var.A();
            }
        }
        j3e.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static iy5 d(int i, String str, ye8 ye8Var, boolean z, boolean z2) {
        int c = c(ye8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new t5c(str, null, b16.u(Integer.toString(c)));
            }
            return new wr2("und", str, Integer.toString(c));
        }
        j3e.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(j76.e(i)));
        return null;
    }

    public static t5c e(int i, ye8 ye8Var, String str) {
        int m = ye8Var.m();
        if (ye8Var.m() == 1684108385) {
            ye8Var.O(8);
            return new t5c(str, null, b16.u(ye8Var.w(m - 16)));
        }
        j3e.g("MetadataUtil", "Failed to parse text attribute: ".concat(j76.e(i)));
        return null;
    }

    public static void f(int i, qt7 qt7Var, hx4 hx4Var, qt7 qt7Var2, qt7... qt7VarArr) {
        ot7[] ot7VarArr;
        if (qt7Var2 == null) {
            qt7Var2 = new qt7(new ot7[0]);
        }
        if (qt7Var != null) {
            z06 p = b16.p();
            for (ot7 ot7Var : qt7Var.a) {
                if (zz6.class.isAssignableFrom(ot7Var.getClass())) {
                    p.c((ot7) zz6.class.cast(ot7Var));
                }
            }
            bw4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                zz6 zz6Var = (zz6) listIterator.next();
                if (!zz6Var.a.equals("com.android.capture.fps") || i == 2) {
                    qt7Var2 = qt7Var2.a(zz6Var);
                }
            }
        }
        for (qt7 qt7Var3 : qt7VarArr) {
            qt7Var2 = qt7Var2.b(qt7Var3);
        }
        if (qt7Var2.a.length > 0) {
            hx4Var.l = qt7Var2;
        }
    }
}
