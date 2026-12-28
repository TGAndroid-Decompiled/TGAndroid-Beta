package defpackage;
public abstract class hsh {
    public static vp a(z68 z68Var) {
        String str;
        int m = z68Var.m();
        if (z68Var.m() == 1684108385) {
            int m2 = z68Var.m();
            byte[] bArr = p01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                vs8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            z68Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            z68Var.k(0, i2, bArr2);
            return new vp(3, str, null, bArr2);
        }
        cdg.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static kge b(int i, z68 z68Var, String str) {
        int m = z68Var.m();
        if (z68Var.m() == 1684108385 && m >= 22) {
            z68Var.O(10);
            int H = z68Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = z68Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new kge(str, null, dv5.u(valueOf));
            }
        }
        cdg.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(j16.e(i)));
        return null;
    }

    public static int c(z68 z68Var) {
        int m = z68Var.m();
        if (z68Var.m() == 1684108385) {
            z68Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (z68Var.j() & 128) == 0) {
                            return z68Var.E();
                        }
                    } else {
                        return z68Var.D();
                    }
                } else {
                    return z68Var.H();
                }
            } else {
                return z68Var.A();
            }
        }
        cdg.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static ks5 d(int i, String str, z68 z68Var, boolean z, boolean z2) {
        int c = c(z68Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new kge(str, null, dv5.u(Integer.toString(c)));
            }
            return new zo2("und", str, Integer.toString(c));
        }
        cdg.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(j16.e(i)));
        return null;
    }

    public static kge e(int i, z68 z68Var, String str) {
        int m = z68Var.m();
        if (z68Var.m() == 1684108385) {
            z68Var.O(8);
            return new kge(str, null, dv5.u(z68Var.w(m - 16)));
        }
        cdg.g("MetadataUtil", "Failed to parse text attribute: ".concat(j16.e(i)));
        return null;
    }

    public static void f(int i, jm7 jm7Var, ct4 ct4Var, jm7 jm7Var2, jm7... jm7VarArr) {
        hm7[] hm7VarArr;
        if (jm7Var2 == null) {
            jm7Var2 = new jm7(new hm7[0]);
        }
        if (jm7Var != null) {
            bv5 p = dv5.p();
            for (hm7 hm7Var : jm7Var.a) {
                if (ts6.class.isAssignableFrom(hm7Var.getClass())) {
                    p.c((hm7) ts6.class.cast(hm7Var));
                }
            }
            xr4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                ts6 ts6Var = (ts6) listIterator.next();
                if (!ts6Var.a.equals("com.android.capture.fps") || i == 2) {
                    jm7Var2 = jm7Var2.a(ts6Var);
                }
            }
        }
        for (jm7 jm7Var3 : jm7VarArr) {
            jm7Var2 = jm7Var2.b(jm7Var3);
        }
        if (jm7Var2.a.length > 0) {
            ct4Var.l = jm7Var2;
        }
    }
}
