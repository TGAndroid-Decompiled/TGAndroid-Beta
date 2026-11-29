package defpackage;
public abstract class dxe {
    public static jp a(n08 n08Var) {
        String str;
        int m = n08Var.m();
        if (n08Var.m() == 1684108385) {
            int m2 = n08Var.m();
            byte[] bArr = zz0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                b10.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            n08Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            n08Var.k(0, i2, bArr2);
            return new jp(3, str, null, bArr2);
        }
        rid.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static kob b(int i, n08 n08Var, String str) {
        int m = n08Var.m();
        if (n08Var.m() == 1684108385 && m >= 22) {
            n08Var.O(10);
            int H = n08Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = n08Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new kob(str, null, kq5.u(valueOf));
            }
        }
        rid.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(ew5.e(i)));
        return null;
    }

    public static int c(n08 n08Var) {
        int m = n08Var.m();
        if (n08Var.m() == 1684108385) {
            n08Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (n08Var.j() & 128) == 0) {
                            return n08Var.E();
                        }
                    } else {
                        return n08Var.D();
                    }
                } else {
                    return n08Var.H();
                }
            } else {
                return n08Var.A();
            }
        }
        rid.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static qn5 d(int i, String str, n08 n08Var, boolean z, boolean z2) {
        int c = c(n08Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new kob(str, null, kq5.u(Integer.toString(c)));
            }
            return new ko2("und", str, Integer.toString(c));
        }
        rid.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(ew5.e(i)));
        return null;
    }

    public static kob e(int i, n08 n08Var, String str) {
        int m = n08Var.m();
        if (n08Var.m() == 1684108385) {
            n08Var.O(8);
            return new kob(str, null, kq5.u(n08Var.w(m - 16)));
        }
        rid.f("MetadataUtil", "Failed to parse text attribute: ".concat(ew5.e(i)));
        return null;
    }

    public static void f(int i, yh7 yh7Var, mp4 mp4Var, yh7 yh7Var2, yh7... yh7VarArr) {
        wh7[] wh7VarArr;
        if (yh7Var2 == null) {
            yh7Var2 = new yh7(new wh7[0]);
        }
        if (yh7Var != null) {
            hq5 p = kq5.p();
            for (wh7 wh7Var : yh7Var.a) {
                if (wn6.class.isAssignableFrom(wh7Var.getClass())) {
                    p.c((wh7) wn6.class.cast(wh7Var));
                }
            }
            iq5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                wn6 wn6Var = (wn6) listIterator.next();
                if (!wn6Var.a.equals("com.android.capture.fps") || i == 2) {
                    yh7Var2 = yh7Var2.a(wn6Var);
                }
            }
        }
        for (yh7 yh7Var3 : yh7VarArr) {
            yh7Var2 = yh7Var2.b(yh7Var3);
        }
        if (yh7Var2.a.length > 0) {
            mp4Var.l = yh7Var2;
        }
    }
}
