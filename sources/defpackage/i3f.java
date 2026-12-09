package defpackage;
public abstract class i3f {
    public static ip a(z58 z58Var) {
        String str;
        int m = z58Var.m();
        if (z58Var.m() == 1684108385) {
            int m2 = z58Var.m();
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
                k10.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            z58Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            z58Var.k(0, i2, bArr2);
            return new ip(3, str, null, bArr2);
        }
        ood.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static xtb b(int i, z58 z58Var, String str) {
        int m = z58Var.m();
        if (z58Var.m() == 1684108385 && m >= 22) {
            z58Var.O(10);
            int H = z58Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = z58Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new xtb(str, null, cu5.u(valueOf));
            }
        }
        ood.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(zz5.e(i)));
        return null;
    }

    public static int c(z58 z58Var) {
        int m = z58Var.m();
        if (z58Var.m() == 1684108385) {
            z58Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (z58Var.j() & 128) == 0) {
                            return z58Var.E();
                        }
                    } else {
                        return z58Var.D();
                    }
                } else {
                    return z58Var.H();
                }
            } else {
                return z58Var.A();
            }
        }
        ood.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static kr5 d(int i, String str, z58 z58Var, boolean z, boolean z2) {
        int c = c(z58Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new xtb(str, null, cu5.u(Integer.toString(c)));
            }
            return new dp2("und", str, Integer.toString(c));
        }
        ood.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zz5.e(i)));
        return null;
    }

    public static xtb e(int i, z58 z58Var, String str) {
        int m = z58Var.m();
        if (z58Var.m() == 1684108385) {
            z58Var.O(8);
            return new xtb(str, null, cu5.u(z58Var.w(m - 16)));
        }
        ood.f("MetadataUtil", "Failed to parse text attribute: ".concat(zz5.e(i)));
        return null;
    }

    public static void f(int i, xl7 xl7Var, tr4 tr4Var, xl7 xl7Var2, xl7... xl7VarArr) {
        vl7[] vl7VarArr;
        if (xl7Var2 == null) {
            xl7Var2 = new xl7(new vl7[0]);
        }
        if (xl7Var != null) {
            zt5 p = cu5.p();
            for (vl7 vl7Var : xl7Var.a) {
                if (ur6.class.isAssignableFrom(vl7Var.getClass())) {
                    p.c((vl7) ur6.class.cast(vl7Var));
                }
            }
            au5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                ur6 ur6Var = (ur6) listIterator.next();
                if (!ur6Var.a.equals("com.android.capture.fps") || i == 2) {
                    xl7Var2 = xl7Var2.a(ur6Var);
                }
            }
        }
        for (xl7 xl7Var3 : xl7VarArr) {
            xl7Var2 = xl7Var2.b(xl7Var3);
        }
        if (xl7Var2.a.length > 0) {
            tr4Var.l = xl7Var2;
        }
    }
}
