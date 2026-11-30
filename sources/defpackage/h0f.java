package defpackage;

import j$.util.Objects;
public abstract class h0f {
    public static boolean a(ga8 ga8Var, ga8 ga8Var2) {
        if (ga8Var == null) {
            if (ga8Var2 == null) {
                return true;
            }
        } else if (ga8Var2 != null) {
            String str = ga8Var.d;
            String str2 = ga8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(ga8Var.a), Objects.toString(ga8Var2.a)) || !Objects.equals(ga8Var.c, ga8Var2.c) || !Boolean.valueOf(ga8Var.e).equals(Boolean.valueOf(ga8Var2.e)) || !Boolean.valueOf(ga8Var.f).equals(Boolean.valueOf(ga8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ga8 ga8Var) {
        if (ga8Var == null) {
            return 0;
        }
        String str = ga8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(ga8Var.a, ga8Var.c, Boolean.valueOf(ga8Var.e), Boolean.valueOf(ga8Var.f));
    }
}
