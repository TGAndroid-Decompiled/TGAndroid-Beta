package defpackage;
public abstract class j2f {
    public static wo a(l48 l48Var) {
        String str;
        int m = l48Var.m();
        if (l48Var.m() == 1684108385) {
            int m2 = l48Var.m();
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
            l48Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            l48Var.k(0, i2, bArr2);
            return new wo(3, str, null, bArr2);
        }
        qnd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static usb b(int i, l48 l48Var, String str) {
        int m = l48Var.m();
        if (l48Var.m() == 1684108385 && m >= 22) {
            l48Var.O(10);
            int H = l48Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = l48Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new usb(str, null, rs5.u(valueOf));
            }
        }
        qnd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(qy5.e(i)));
        return null;
    }

    public static int c(l48 l48Var) {
        int m = l48Var.m();
        if (l48Var.m() == 1684108385) {
            l48Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (l48Var.j() & 128) == 0) {
                            return l48Var.E();
                        }
                    } else {
                        return l48Var.D();
                    }
                } else {
                    return l48Var.H();
                }
            } else {
                return l48Var.A();
            }
        }
        qnd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static zp5 d(int i, String str, l48 l48Var, boolean z, boolean z2) {
        int c = c(l48Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new usb(str, null, rs5.u(Integer.toString(c)));
            }
            return new uo2("und", str, Integer.toString(c));
        }
        qnd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(qy5.e(i)));
        return null;
    }

    public static usb e(int i, l48 l48Var, String str) {
        int m = l48Var.m();
        if (l48Var.m() == 1684108385) {
            l48Var.O(8);
            return new usb(str, null, rs5.u(l48Var.w(m - 16)));
        }
        qnd.f("MetadataUtil", "Failed to parse text attribute: ".concat(qy5.e(i)));
        return null;
    }

    public static void f(int i, lk7 lk7Var, lr4 lr4Var, lk7 lk7Var2, lk7... lk7VarArr) {
        jk7[] jk7VarArr;
        if (lk7Var2 == null) {
            lk7Var2 = new lk7(new jk7[0]);
        }
        if (lk7Var != null) {
            os5 p = rs5.p();
            for (jk7 jk7Var : lk7Var.a) {
                if (hq6.class.isAssignableFrom(jk7Var.getClass())) {
                    p.c((jk7) hq6.class.cast(jk7Var));
                }
            }
            ps5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                hq6 hq6Var = (hq6) listIterator.next();
                if (!hq6Var.a.equals("com.android.capture.fps") || i == 2) {
                    lk7Var2 = lk7Var2.a(hq6Var);
                }
            }
        }
        for (lk7 lk7Var3 : lk7VarArr) {
            lk7Var2 = lk7Var2.b(lk7Var3);
        }
        if (lk7Var2.a.length > 0) {
            lr4Var.l = lk7Var2;
        }
    }
}
