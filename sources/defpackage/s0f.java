package defpackage;
public abstract class s0f {
    public static wo a(d38 d38Var) {
        String str;
        int m = d38Var.m();
        if (d38Var.m() == 1684108385) {
            int m2 = d38Var.m();
            byte[] bArr = yz0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                a10.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            d38Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            d38Var.k(0, i2, bArr2);
            return new wo(3, str, null, bArr2);
        }
        amd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static hrb b(int i, d38 d38Var, String str) {
        int m = d38Var.m();
        if (d38Var.m() == 1684108385 && m >= 22) {
            d38Var.O(10);
            int H = d38Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = d38Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new hrb(str, null, ks5.u(valueOf));
            }
        }
        amd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(gy5.e(i)));
        return null;
    }

    public static int c(d38 d38Var) {
        int m = d38Var.m();
        if (d38Var.m() == 1684108385) {
            d38Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (d38Var.j() & 128) == 0) {
                            return d38Var.E();
                        }
                    } else {
                        return d38Var.D();
                    }
                } else {
                    return d38Var.H();
                }
            } else {
                return d38Var.A();
            }
        }
        amd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static sp5 d(int i, String str, d38 d38Var, boolean z, boolean z2) {
        int c = c(d38Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new hrb(str, null, ks5.u(Integer.toString(c)));
            }
            return new uo2("und", str, Integer.toString(c));
        }
        amd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(gy5.e(i)));
        return null;
    }

    public static hrb e(int i, d38 d38Var, String str) {
        int m = d38Var.m();
        if (d38Var.m() == 1684108385) {
            d38Var.O(8);
            return new hrb(str, null, ks5.u(d38Var.w(m - 16)));
        }
        amd.f("MetadataUtil", "Failed to parse text attribute: ".concat(gy5.e(i)));
        return null;
    }

    public static void f(int i, ak7 ak7Var, dr4 dr4Var, ak7 ak7Var2, ak7... ak7VarArr) {
        yj7[] yj7VarArr;
        if (ak7Var2 == null) {
            ak7Var2 = new ak7(new yj7[0]);
        }
        if (ak7Var != null) {
            hs5 p = ks5.p();
            for (yj7 yj7Var : ak7Var.a) {
                if (xp6.class.isAssignableFrom(yj7Var.getClass())) {
                    p.c((yj7) xp6.class.cast(yj7Var));
                }
            }
            is5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                xp6 xp6Var = (xp6) listIterator.next();
                if (!xp6Var.a.equals("com.android.capture.fps") || i == 2) {
                    ak7Var2 = ak7Var2.a(xp6Var);
                }
            }
        }
        for (ak7 ak7Var3 : ak7VarArr) {
            ak7Var2 = ak7Var2.b(ak7Var3);
        }
        if (ak7Var2.a.length > 0) {
            dr4Var.l = ak7Var2;
        }
    }
}
