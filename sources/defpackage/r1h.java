package defpackage;
public abstract class r1h {
    public static iq a(te8 te8Var) {
        String str;
        int m = te8Var.m();
        if (te8Var.m() == 1684108385) {
            int m2 = te8Var.m();
            byte[] bArr = r11.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                g19.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            te8Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            te8Var.k(0, i2, bArr2);
            return new iq(3, str, null, bArr2);
        }
        rmf.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static yod b(int i, te8 te8Var, String str) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385 && m >= 22) {
            te8Var.O(10);
            int H = te8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = te8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new yod(str, null, t06.u(valueOf));
            }
        }
        rmf.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(b76.e(i)));
        return null;
    }

    public static int c(te8 te8Var) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385) {
            te8Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (te8Var.j() & 128) == 0) {
                            return te8Var.E();
                        }
                    } else {
                        return te8Var.D();
                    }
                } else {
                    return te8Var.H();
                }
            } else {
                return te8Var.A();
            }
        }
        rmf.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static zx5 d(int i, String str, te8 te8Var, boolean z, boolean z2) {
        int c = c(te8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new yod(str, null, t06.u(Integer.toString(c)));
            }
            return new or2("und", str, Integer.toString(c));
        }
        rmf.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(b76.e(i)));
        return null;
    }

    public static yod e(int i, te8 te8Var, String str) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385) {
            te8Var.O(8);
            return new yod(str, null, t06.u(te8Var.w(m - 16)));
        }
        rmf.g("MetadataUtil", "Failed to parse text attribute: ".concat(b76.e(i)));
        return null;
    }

    public static void f(int i, mt7 mt7Var, bx4 bx4Var, mt7 mt7Var2, mt7... mt7VarArr) {
        kt7[] kt7VarArr;
        if (mt7Var2 == null) {
            mt7Var2 = new mt7(new kt7[0]);
        }
        if (mt7Var != null) {
            r06 p = t06.p();
            for (kt7 kt7Var : mt7Var.a) {
                if (rz6.class.isAssignableFrom(kt7Var.getClass())) {
                    p.c((kt7) rz6.class.cast(kt7Var));
                }
            }
            vv4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                rz6 rz6Var = (rz6) listIterator.next();
                if (!rz6Var.a.equals("com.android.capture.fps") || i == 2) {
                    mt7Var2 = mt7Var2.a(rz6Var);
                }
            }
        }
        for (mt7 mt7Var3 : mt7VarArr) {
            mt7Var2 = mt7Var2.b(mt7Var3);
        }
        if (mt7Var2.a.length > 0) {
            bx4Var.l = mt7Var2;
        }
    }
}
