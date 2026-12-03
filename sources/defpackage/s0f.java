package defpackage;
public abstract class s0f {
    public static vo a(c38 c38Var) {
        String str;
        int m = c38Var.m();
        if (c38Var.m() == 1684108385) {
            int m2 = c38Var.m();
            byte[] bArr = xz0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                z00.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            c38Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            c38Var.k(0, i2, bArr2);
            return new vo(3, str, null, bArr2);
        }
        amd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static grb b(int i, c38 c38Var, String str) {
        int m = c38Var.m();
        if (c38Var.m() == 1684108385 && m >= 22) {
            c38Var.O(10);
            int H = c38Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = c38Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new grb(str, null, is5.u(valueOf));
            }
        }
        amd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(ey5.e(i)));
        return null;
    }

    public static int c(c38 c38Var) {
        int m = c38Var.m();
        if (c38Var.m() == 1684108385) {
            c38Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (c38Var.j() & 128) == 0) {
                            return c38Var.E();
                        }
                    } else {
                        return c38Var.D();
                    }
                } else {
                    return c38Var.H();
                }
            } else {
                return c38Var.A();
            }
        }
        amd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static qp5 d(int i, String str, c38 c38Var, boolean z, boolean z2) {
        int c = c(c38Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new grb(str, null, is5.u(Integer.toString(c)));
            }
            return new to2("und", str, Integer.toString(c));
        }
        amd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(ey5.e(i)));
        return null;
    }

    public static grb e(int i, c38 c38Var, String str) {
        int m = c38Var.m();
        if (c38Var.m() == 1684108385) {
            c38Var.O(8);
            return new grb(str, null, is5.u(c38Var.w(m - 16)));
        }
        amd.f("MetadataUtil", "Failed to parse text attribute: ".concat(ey5.e(i)));
        return null;
    }

    public static void f(int i, zj7 zj7Var, br4 br4Var, zj7 zj7Var2, zj7... zj7VarArr) {
        xj7[] xj7VarArr;
        if (zj7Var2 == null) {
            zj7Var2 = new zj7(new xj7[0]);
        }
        if (zj7Var != null) {
            fs5 p = is5.p();
            for (xj7 xj7Var : zj7Var.a) {
                if (vp6.class.isAssignableFrom(xj7Var.getClass())) {
                    p.c((xj7) vp6.class.cast(xj7Var));
                }
            }
            gs5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                vp6 vp6Var = (vp6) listIterator.next();
                if (!vp6Var.a.equals("com.android.capture.fps") || i == 2) {
                    zj7Var2 = zj7Var2.a(vp6Var);
                }
            }
        }
        for (zj7 zj7Var3 : zj7VarArr) {
            zj7Var2 = zj7Var2.b(zj7Var3);
        }
        if (zj7Var2.a.length > 0) {
            br4Var.l = zj7Var2;
        }
    }
}
