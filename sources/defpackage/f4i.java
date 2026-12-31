package defpackage;
public abstract class f4i {
    public static xp a(h48 h48Var) {
        String str;
        int m = h48Var.m();
        if (h48Var.m() == 1684108385) {
            int m2 = h48Var.m();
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
                qp8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            h48Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            h48Var.k(0, i2, bArr2);
            return new xp(3, str, null, bArr2);
        }
        log.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static ise b(int i, h48 h48Var, String str) {
        int m = h48Var.m();
        if (h48Var.m() == 1684108385 && m >= 22) {
            h48Var.O(10);
            int H = h48Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = h48Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new ise(str, null, vr5.u(valueOf));
            }
        }
        log.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(zx5.e(i)));
        return null;
    }

    public static int c(h48 h48Var) {
        int m = h48Var.m();
        if (h48Var.m() == 1684108385) {
            h48Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (h48Var.j() & 128) == 0) {
                            return h48Var.E();
                        }
                    } else {
                        return h48Var.D();
                    }
                } else {
                    return h48Var.H();
                }
            } else {
                return h48Var.A();
            }
        }
        log.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static fp5 d(int i, String str, h48 h48Var, boolean z, boolean z2) {
        int c = c(h48Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new ise(str, null, vr5.u(Integer.toString(c)));
            }
            return new mn2("und", str, Integer.toString(c));
        }
        log.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zx5.e(i)));
        return null;
    }

    public static ise e(int i, h48 h48Var, String str) {
        int m = h48Var.m();
        if (h48Var.m() == 1684108385) {
            h48Var.O(8);
            return new ise(str, null, vr5.u(h48Var.w(m - 16)));
        }
        log.g("MetadataUtil", "Failed to parse text attribute: ".concat(zx5.e(i)));
        return null;
    }

    public static void f(int i, ij7 ij7Var, pq4 pq4Var, ij7 ij7Var2, ij7... ij7VarArr) {
        gj7[] gj7VarArr;
        if (ij7Var2 == null) {
            ij7Var2 = new ij7(new gj7[0]);
        }
        if (ij7Var != null) {
            tr5 p = vr5.p();
            for (gj7 gj7Var : ij7Var.a) {
                if (eq6.class.isAssignableFrom(gj7Var.getClass())) {
                    p.c((gj7) eq6.class.cast(gj7Var));
                }
            }
            mp4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                eq6 eq6Var = (eq6) listIterator.next();
                if (!eq6Var.a.equals("com.android.capture.fps") || i == 2) {
                    ij7Var2 = ij7Var2.a(eq6Var);
                }
            }
        }
        for (ij7 ij7Var3 : ij7VarArr) {
            ij7Var2 = ij7Var2.b(ij7Var3);
        }
        if (ij7Var2.a.length > 0) {
            pq4Var.l = ij7Var2;
        }
    }
}
