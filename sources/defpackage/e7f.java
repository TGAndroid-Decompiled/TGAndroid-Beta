package defpackage;

import j$.util.Objects;
public abstract class e7f {
    public static boolean a(uf8 uf8Var, uf8 uf8Var2) {
        if (uf8Var == null) {
            if (uf8Var2 == null) {
                return true;
            }
        } else if (uf8Var2 != null) {
            String str = uf8Var.d;
            String str2 = uf8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(uf8Var.a), Objects.toString(uf8Var2.a)) || !Objects.equals(uf8Var.c, uf8Var2.c) || !Boolean.valueOf(uf8Var.e).equals(Boolean.valueOf(uf8Var2.e)) || !Boolean.valueOf(uf8Var.f).equals(Boolean.valueOf(uf8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(uf8 uf8Var) {
        if (uf8Var == null) {
            return 0;
        }
        String str = uf8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(uf8Var.a, uf8Var.c, Boolean.valueOf(uf8Var.e), Boolean.valueOf(uf8Var.f));
    }
}
