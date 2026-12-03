package defpackage;

import j$.util.Objects;
public abstract class i2f {
    public static boolean a(ac8 ac8Var, ac8 ac8Var2) {
        if (ac8Var == null) {
            if (ac8Var2 == null) {
                return true;
            }
        } else if (ac8Var2 != null) {
            String str = ac8Var.d;
            String str2 = ac8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(ac8Var.a), Objects.toString(ac8Var2.a)) || !Objects.equals(ac8Var.c, ac8Var2.c) || !Boolean.valueOf(ac8Var.e).equals(Boolean.valueOf(ac8Var2.e)) || !Boolean.valueOf(ac8Var.f).equals(Boolean.valueOf(ac8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ac8 ac8Var) {
        if (ac8Var == null) {
            return 0;
        }
        String str = ac8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(ac8Var.a, ac8Var.c, Boolean.valueOf(ac8Var.e), Boolean.valueOf(ac8Var.f));
    }
}
