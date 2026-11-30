package defpackage;
public abstract class nye {
    public static jo a(i18 i18Var) {
        String str;
        int m = i18Var.m();
        if (i18Var.m() == 1684108385) {
            int m2 = i18Var.m();
            byte[] bArr = az0.a;
            int i = m2 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                b00.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            i18Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            i18Var.k(0, i2, bArr2);
            return new jo(3, str, null, bArr2);
        }
        xjd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static gpb b(int i, i18 i18Var, String str) {
        int m = i18Var.m();
        if (i18Var.m() == 1684108385 && m >= 22) {
            i18Var.O(10);
            int H = i18Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = i18Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new gpb(str, null, sq5.u(valueOf));
            }
        }
        xjd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(mw5.e(i)));
        return null;
    }

    public static int c(i18 i18Var) {
        int m = i18Var.m();
        if (i18Var.m() == 1684108385) {
            i18Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (i18Var.j() & 128) == 0) {
                            return i18Var.E();
                        }
                    } else {
                        return i18Var.D();
                    }
                } else {
                    return i18Var.H();
                }
            } else {
                return i18Var.A();
            }
        }
        xjd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static zn5 d(int i, String str, i18 i18Var, boolean z, boolean z2) {
        int c = c(i18Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new gpb(str, null, sq5.u(Integer.toString(c)));
            }
            return new on2("und", str, Integer.toString(c));
        }
        xjd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(mw5.e(i)));
        return null;
    }

    public static gpb e(int i, i18 i18Var, String str) {
        int m = i18Var.m();
        if (i18Var.m() == 1684108385) {
            i18Var.O(8);
            return new gpb(str, null, sq5.u(i18Var.w(m - 16)));
        }
        xjd.f("MetadataUtil", "Failed to parse text attribute: ".concat(mw5.e(i)));
        return null;
    }

    public static void f(int i, fi7 fi7Var, mp4 mp4Var, fi7 fi7Var2, fi7... fi7VarArr) {
        di7[] di7VarArr;
        if (fi7Var2 == null) {
            fi7Var2 = new fi7(new di7[0]);
        }
        if (fi7Var != null) {
            pq5 p = sq5.p();
            for (di7 di7Var : fi7Var.a) {
                if (fo6.class.isAssignableFrom(di7Var.getClass())) {
                    p.c((di7) fo6.class.cast(di7Var));
                }
            }
            qq5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                fo6 fo6Var = (fo6) listIterator.next();
                if (!fo6Var.a.equals("com.android.capture.fps") || i == 2) {
                    fi7Var2 = fi7Var2.a(fo6Var);
                }
            }
        }
        for (fi7 fi7Var3 : fi7VarArr) {
            fi7Var2 = fi7Var2.b(fi7Var3);
        }
        if (fi7Var2.a.length > 0) {
            mp4Var.l = fi7Var2;
        }
    }
}
