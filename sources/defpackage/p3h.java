package defpackage;

import j$.util.Objects;
public abstract class p3h {
    public static boolean a(sn8 sn8Var, sn8 sn8Var2) {
        if (sn8Var == null) {
            if (sn8Var2 == null) {
                return true;
            }
        } else if (sn8Var2 != null) {
            String str = sn8Var.d;
            String str2 = sn8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(sn8Var.a), Objects.toString(sn8Var2.a)) || !Objects.equals(sn8Var.c, sn8Var2.c) || !Boolean.valueOf(sn8Var.e).equals(Boolean.valueOf(sn8Var2.e)) || !Boolean.valueOf(sn8Var.f).equals(Boolean.valueOf(sn8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(sn8 sn8Var) {
        if (sn8Var == null) {
            return 0;
        }
        String str = sn8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(sn8Var.a, sn8Var.c, Boolean.valueOf(sn8Var.e), Boolean.valueOf(sn8Var.f));
    }
}
