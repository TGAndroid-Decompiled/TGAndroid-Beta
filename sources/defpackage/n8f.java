package defpackage;
public abstract class n8f {
    public static jp a(m88 m88Var) {
        String str;
        int m = m88Var.m();
        if (m88Var.m() == 1684108385) {
            int m2 = m88Var.m();
            byte[] bArr = f01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                vu8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            m88Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            m88Var.k(0, i2, bArr2);
            return new jp(3, str, null, bArr2);
        }
        rtd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static xxb b(int i, m88 m88Var, String str) {
        int m = m88Var.m();
        if (m88Var.m() == 1684108385 && m >= 22) {
            m88Var.O(10);
            int H = m88Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = m88Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new xxb(str, null, lv5.u(valueOf));
            }
        }
        rtd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(j16.e(i)));
        return null;
    }

    public static int c(m88 m88Var) {
        int m = m88Var.m();
        if (m88Var.m() == 1684108385) {
            m88Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (m88Var.j() & 128) == 0) {
                            return m88Var.E();
                        }
                    } else {
                        return m88Var.D();
                    }
                } else {
                    return m88Var.H();
                }
            } else {
                return m88Var.A();
            }
        }
        rtd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static us5 d(int i, String str, m88 m88Var, boolean z, boolean z2) {
        int c = c(m88Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new xxb(str, null, lv5.u(Integer.toString(c)));
            }
            return new np2("und", str, Integer.toString(c));
        }
        rtd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(j16.e(i)));
        return null;
    }

    public static xxb e(int i, m88 m88Var, String str) {
        int m = m88Var.m();
        if (m88Var.m() == 1684108385) {
            m88Var.O(8);
            return new xxb(str, null, lv5.u(m88Var.w(m - 16)));
        }
        rtd.f("MetadataUtil", "Failed to parse text attribute: ".concat(j16.e(i)));
        return null;
    }

    public static void f(int i, pn7 pn7Var, hs4 hs4Var, pn7 pn7Var2, pn7... pn7VarArr) {
        nn7[] nn7VarArr;
        if (pn7Var2 == null) {
            pn7Var2 = new pn7(new nn7[0]);
        }
        if (pn7Var != null) {
            iv5 p = lv5.p();
            for (nn7 nn7Var : pn7Var.a) {
                if (vt6.class.isAssignableFrom(nn7Var.getClass())) {
                    p.c((nn7) vt6.class.cast(nn7Var));
                }
            }
            jv5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                vt6 vt6Var = (vt6) listIterator.next();
                if (!vt6Var.a.equals("com.android.capture.fps") || i == 2) {
                    pn7Var2 = pn7Var2.a(vt6Var);
                }
            }
        }
        for (pn7 pn7Var3 : pn7VarArr) {
            pn7Var2 = pn7Var2.b(pn7Var3);
        }
        if (pn7Var2.a.length > 0) {
            hs4Var.l = pn7Var2;
        }
    }
}
