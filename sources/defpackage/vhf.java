package defpackage;

import j$.util.Objects;
public abstract class vhf {
    public static boolean a(km8 km8Var, km8 km8Var2) {
        if (km8Var == null) {
            if (km8Var2 == null) {
                return true;
            }
        } else if (km8Var2 != null) {
            String str = km8Var.d;
            String str2 = km8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(km8Var.a), Objects.toString(km8Var2.a)) || !Objects.equals(km8Var.c, km8Var2.c) || !Boolean.valueOf(km8Var.e).equals(Boolean.valueOf(km8Var2.e)) || !Boolean.valueOf(km8Var.f).equals(Boolean.valueOf(km8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(km8 km8Var) {
        if (km8Var == null) {
            return 0;
        }
        String str = km8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(km8Var.a, km8Var.c, Boolean.valueOf(km8Var.e), Boolean.valueOf(km8Var.f));
    }
}
