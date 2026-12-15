package defpackage;
public abstract class k5f {
    public static jp a(v68 v68Var) {
        String str;
        int m = v68Var.m();
        if (v68Var.m() == 1684108385) {
            int m2 = v68Var.m();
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
                ft8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            v68Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            v68Var.k(0, i2, bArr2);
            return new jp(3, str, null, bArr2);
        }
        nqd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static rvb b(int i, v68 v68Var, String str) {
        int m = v68Var.m();
        if (v68Var.m() == 1684108385 && m >= 22) {
            v68Var.O(10);
            int H = v68Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = v68Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new rvb(str, null, bv5.u(valueOf));
            }
        }
        nqd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(y06.e(i)));
        return null;
    }

    public static int c(v68 v68Var) {
        int m = v68Var.m();
        if (v68Var.m() == 1684108385) {
            v68Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (v68Var.j() & 128) == 0) {
                            return v68Var.E();
                        }
                    } else {
                        return v68Var.D();
                    }
                } else {
                    return v68Var.H();
                }
            } else {
                return v68Var.A();
            }
        }
        nqd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static js5 d(int i, String str, v68 v68Var, boolean z, boolean z2) {
        int c = c(v68Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new rvb(str, null, bv5.u(Integer.toString(c)));
            }
            return new pp2("und", str, Integer.toString(c));
        }
        nqd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(y06.e(i)));
        return null;
    }

    public static rvb e(int i, v68 v68Var, String str) {
        int m = v68Var.m();
        if (v68Var.m() == 1684108385) {
            v68Var.O(8);
            return new rvb(str, null, bv5.u(v68Var.w(m - 16)));
        }
        nqd.f("MetadataUtil", "Failed to parse text attribute: ".concat(y06.e(i)));
        return null;
    }

    public static void f(int i, nm7 nm7Var, hs4 hs4Var, nm7 nm7Var2, nm7... nm7VarArr) {
        lm7[] lm7VarArr;
        if (nm7Var2 == null) {
            nm7Var2 = new nm7(new lm7[0]);
        }
        if (nm7Var != null) {
            yu5 p = bv5.p();
            for (lm7 lm7Var : nm7Var.a) {
                if (ss6.class.isAssignableFrom(lm7Var.getClass())) {
                    p.c((lm7) ss6.class.cast(lm7Var));
                }
            }
            zu5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                ss6 ss6Var = (ss6) listIterator.next();
                if (!ss6Var.a.equals("com.android.capture.fps") || i == 2) {
                    nm7Var2 = nm7Var2.a(ss6Var);
                }
            }
        }
        for (nm7 nm7Var3 : nm7VarArr) {
            nm7Var2 = nm7Var2.b(nm7Var3);
        }
        if (nm7Var2.a.length > 0) {
            hs4Var.l = nm7Var2;
        }
    }
}
