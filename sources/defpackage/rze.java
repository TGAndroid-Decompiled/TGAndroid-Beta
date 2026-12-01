package defpackage;
public abstract class rze {
    public static io a(j28 j28Var) {
        String str;
        int m = j28Var.m();
        if (j28Var.m() == 1684108385) {
            int m2 = j28Var.m();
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
            j28Var.O(4);
            int i2 = m - 16;
            byte[] bArr2 = new byte[i2];
            j28Var.k(0, i2, bArr2);
            return new io(3, str, null, bArr2);
        }
        xkd.f("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static jqb b(int i, j28 j28Var, String str) {
        int m = j28Var.m();
        if (j28Var.m() == 1684108385 && m >= 22) {
            j28Var.O(10);
            int H = j28Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = j28Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new jqb(str, null, or5.u(valueOf));
            }
        }
        xkd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static int c(j28 j28Var) {
        int m = j28Var.m();
        if (j28Var.m() == 1684108385) {
            j28Var.O(8);
            int i = m - 16;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (j28Var.j() & 128) == 0) {
                            return j28Var.E();
                        }
                    } else {
                        return j28Var.D();
                    }
                } else {
                    return j28Var.H();
                }
            } else {
                return j28Var.A();
            }
        }
        xkd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static wo5 d(int i, String str, j28 j28Var, boolean z, boolean z2) {
        int c = c(j28Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            if (z) {
                return new jqb(str, null, or5.u(Integer.toString(c)));
            }
            return new go2("und", str, Integer.toString(c));
        }
        xkd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static jqb e(int i, j28 j28Var, String str) {
        int m = j28Var.m();
        if (j28Var.m() == 1684108385) {
            j28Var.O(8);
            return new jqb(str, null, or5.u(j28Var.w(m - 16)));
        }
        xkd.f("MetadataUtil", "Failed to parse text attribute: ".concat(kx5.e(i)));
        return null;
    }

    public static void f(int i, fj7 fj7Var, iq4 iq4Var, fj7 fj7Var2, fj7... fj7VarArr) {
        dj7[] dj7VarArr;
        if (fj7Var2 == null) {
            fj7Var2 = new fj7(new dj7[0]);
        }
        if (fj7Var != null) {
            lr5 p = or5.p();
            for (dj7 dj7Var : fj7Var.a) {
                if (cp6.class.isAssignableFrom(dj7Var.getClass())) {
                    p.c((dj7) cp6.class.cast(dj7Var));
                }
            }
            mr5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                cp6 cp6Var = (cp6) listIterator.next();
                if (!cp6Var.a.equals("com.android.capture.fps") || i == 2) {
                    fj7Var2 = fj7Var2.a(cp6Var);
                }
            }
        }
        for (fj7 fj7Var3 : fj7VarArr) {
            fj7Var2 = fj7Var2.b(fj7Var3);
        }
        if (fj7Var2.a.length > 0) {
            iq4Var.l = fj7Var2;
        }
    }
}
