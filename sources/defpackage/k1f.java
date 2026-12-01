package defpackage;

import j$.util.Objects;
public abstract class k1f {
    public static boolean a(kb8 kb8Var, kb8 kb8Var2) {
        if (kb8Var == null) {
            if (kb8Var2 == null) {
                return true;
            }
        } else if (kb8Var2 != null) {
            String str = kb8Var.d;
            String str2 = kb8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(kb8Var.a), Objects.toString(kb8Var2.a)) || !Objects.equals(kb8Var.c, kb8Var2.c) || !Boolean.valueOf(kb8Var.e).equals(Boolean.valueOf(kb8Var2.e)) || !Boolean.valueOf(kb8Var.f).equals(Boolean.valueOf(kb8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(kb8 kb8Var) {
        if (kb8Var == null) {
            return 0;
        }
        String str = kb8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(kb8Var.a, kb8Var.c, Boolean.valueOf(kb8Var.e), Boolean.valueOf(kb8Var.f));
    }
}
