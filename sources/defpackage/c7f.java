package defpackage;

import j$.util.Objects;
public abstract class c7f {
    public static boolean a(sf8 sf8Var, sf8 sf8Var2) {
        if (sf8Var == null) {
            if (sf8Var2 == null) {
                return true;
            }
        } else if (sf8Var2 != null) {
            String str = sf8Var.d;
            String str2 = sf8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(sf8Var.a), Objects.toString(sf8Var2.a)) || !Objects.equals(sf8Var.c, sf8Var2.c) || !Boolean.valueOf(sf8Var.e).equals(Boolean.valueOf(sf8Var2.e)) || !Boolean.valueOf(sf8Var.f).equals(Boolean.valueOf(sf8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(sf8 sf8Var) {
        if (sf8Var == null) {
            return 0;
        }
        String str = sf8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(sf8Var.a, sf8Var.c, Boolean.valueOf(sf8Var.e), Boolean.valueOf(sf8Var.f));
    }
}
