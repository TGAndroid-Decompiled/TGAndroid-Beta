package defpackage;

import j$.util.Objects;
public abstract class lye {
    public static boolean a(z88 z88Var, z88 z88Var2) {
        if (z88Var == null) {
            if (z88Var2 == null) {
                return true;
            }
        } else if (z88Var2 != null) {
            String str = z88Var.d;
            String str2 = z88Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(z88Var.a), Objects.toString(z88Var2.a)) || !Objects.equals(z88Var.c, z88Var2.c) || !Boolean.valueOf(z88Var.e).equals(Boolean.valueOf(z88Var2.e)) || !Boolean.valueOf(z88Var.f).equals(Boolean.valueOf(z88Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(z88 z88Var) {
        if (z88Var == null) {
            return 0;
        }
        String str = z88Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(z88Var.a, z88Var.c, Boolean.valueOf(z88Var.e), Boolean.valueOf(z88Var.f));
    }
}
