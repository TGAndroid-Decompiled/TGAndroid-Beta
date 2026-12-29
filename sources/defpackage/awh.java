package defpackage;
public abstract class awh {
    public static vp a(r88 r88Var) {
        String str;
        int m = r88Var.m();
        if (r88Var.m() == 1684108385) {
            int m2 = r88Var.m();
            byte[] bArr = q01.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                nu8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            r88Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            r88Var.k(0, i2, bArr2);
            return new vp(3, str, null, bArr2);
        }
        tgg.g("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static gje b(int i, r88 r88Var, String str) {
        int m = r88Var.m();
        if (r88Var.m() == 1684108385 && m >= 22) {
            r88Var.O(10);
            int H = r88Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = r88Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new gje(str, null, fv5.u(valueOf));
            }
        }
        tgg.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(k16.e(i)));
        return null;
    }

    public static int c(r88 r88Var) {
        int m = r88Var.m();
        if (r88Var.m() == 1684108385) {
            r88Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (r88Var.j() & 128) == 0) {
                            return r88Var.E();
                        }
                    } else {
                        return r88Var.D();
                    }
                } else {
                    return r88Var.H();
                }
            } else {
                return r88Var.A();
            }
        }
        tgg.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static ms5 d(int i, String str, r88 r88Var, boolean z, boolean z2) {
        int c = c(r88Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new gje(str, null, fv5.u(Integer.toString(c)));
            }
            return new ap2("und", str, Integer.toString(c));
        }
        tgg.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(k16.e(i)));
        return null;
    }

    public static gje e(int i, r88 r88Var, String str) {
        int m = r88Var.m();
        if (r88Var.m() == 1684108385) {
            r88Var.O(8);
            return new gje(str, null, fv5.u(r88Var.w(m - 16)));
        }
        tgg.g("MetadataUtil", "Failed to parse text attribute: ".concat(k16.e(i)));
        return null;
    }

    public static void f(int i, on7 on7Var, dt4 dt4Var, on7 on7Var2, on7... on7VarArr) {
        mn7[] mn7VarArr;
        if (on7Var2 == null) {
            on7Var2 = new on7(new mn7[0]);
        }
        if (on7Var != null) {
            dv5 p = fv5.p();
            for (mn7 mn7Var : on7Var.a) {
                if (au6.class.isAssignableFrom(mn7Var.getClass())) {
                    p.c((mn7) au6.class.cast(mn7Var));
                }
            }
            yr4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                au6 au6Var = (au6) listIterator.next();
                if (!au6Var.a.equals("com.android.capture.fps") || i == 2) {
                    on7Var2 = on7Var2.a(au6Var);
                }
            }
        }
        for (on7 on7Var3 : on7VarArr) {
            on7Var2 = on7Var2.b(on7Var3);
        }
        if (on7Var2.a.length > 0) {
            dt4Var.l = on7Var2;
        }
    }
}
