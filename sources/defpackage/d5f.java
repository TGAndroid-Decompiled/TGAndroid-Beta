package defpackage;

import j$.util.Objects;
public abstract class d5f {
    public static boolean a(ve8 ve8Var, ve8 ve8Var2) {
        if (ve8Var == null) {
            if (ve8Var2 == null) {
                return true;
            }
        } else if (ve8Var2 != null) {
            String str = ve8Var.d;
            String str2 = ve8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(ve8Var.a), Objects.toString(ve8Var2.a)) || !Objects.equals(ve8Var.c, ve8Var2.c) || !Boolean.valueOf(ve8Var.e).equals(Boolean.valueOf(ve8Var2.e)) || !Boolean.valueOf(ve8Var.f).equals(Boolean.valueOf(ve8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ve8 ve8Var) {
        if (ve8Var == null) {
            return 0;
        }
        String str = ve8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(ve8Var.a, ve8Var.c, Boolean.valueOf(ve8Var.e), Boolean.valueOf(ve8Var.f));
    }
}
