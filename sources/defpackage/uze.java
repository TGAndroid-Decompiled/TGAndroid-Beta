package defpackage;
public abstract class uze {
    public static io a(m28 m28Var) {
        String str;
        int m = m28Var.m();
        if (m28Var.m() == 1684108385) {
            int m2 = m28Var.m();
            byte[] bArr = lz0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                m00.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            m28Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            m28Var.k(0, i2, bArr2);
            return new io(3, str, null, bArr2);
        }
        ald.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static mqb b(int i, m28 m28Var, String str) {
        int m = m28Var.m();
        if (m28Var.m() == 1684108385 && m >= 22) {
            m28Var.O(10);
            int H = m28Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = m28Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new mqb(str, null, pr5.u(valueOf));
            }
        }
        ald.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(lx5.e(i)));
        return null;
    }

    public static int c(m28 m28Var) {
        int m = m28Var.m();
        if (m28Var.m() == 1684108385) {
            m28Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (m28Var.j() & 128) == 0) {
                            return m28Var.E();
                        }
                    } else {
                        return m28Var.D();
                    }
                } else {
                    return m28Var.H();
                }
            } else {
                return m28Var.A();
            }
        }
        ald.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static xo5 d(int i, String str, m28 m28Var, boolean z, boolean z2) {
        int c = c(m28Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new mqb(str, null, pr5.u(Integer.toString(c)));
            }
            return new go2("und", str, Integer.toString(c));
        }
        ald.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(lx5.e(i)));
        return null;
    }

    public static mqb e(int i, m28 m28Var, String str) {
        int m = m28Var.m();
        if (m28Var.m() == 1684108385) {
            m28Var.O(8);
            return new mqb(str, null, pr5.u(m28Var.w(m - 16)));
        }
        ald.f("MetadataUtil", "Failed to parse text attribute: ".concat(lx5.e(i)));
        return null;
    }

    public static void f(int i, gj7 gj7Var, jq4 jq4Var, gj7 gj7Var2, gj7... gj7VarArr) {
        ej7[] ej7VarArr;
        if (gj7Var2 == null) {
            gj7Var2 = new gj7(new ej7[0]);
        }
        if (gj7Var != null) {
            mr5 p = pr5.p();
            for (ej7 ej7Var : gj7Var.a) {
                if (dp6.class.isAssignableFrom(ej7Var.getClass())) {
                    p.c((ej7) dp6.class.cast(ej7Var));
                }
            }
            nr5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                dp6 dp6Var = (dp6) listIterator.next();
                if (!dp6Var.a.equals("com.android.capture.fps") || i == 2) {
                    gj7Var2 = gj7Var2.a(dp6Var);
                }
            }
        }
        for (gj7 gj7Var3 : gj7VarArr) {
            gj7Var2 = gj7Var2.b(gj7Var3);
        }
        if (gj7Var2.a.length > 0) {
            jq4Var.l = gj7Var2;
        }
    }
}
