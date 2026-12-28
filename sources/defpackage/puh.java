package defpackage;

import j$.util.Objects;
public abstract class puh {
    public static boolean a(of8 of8Var, of8 of8Var2) {
        if (of8Var == null) {
            if (of8Var2 == null) {
                return true;
            }
        } else if (of8Var2 != null) {
            String str = of8Var.d;
            String str2 = of8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(of8Var.a), Objects.toString(of8Var2.a)) || !Objects.equals(of8Var.c, of8Var2.c) || !Boolean.valueOf(of8Var.e).equals(Boolean.valueOf(of8Var2.e)) || !Boolean.valueOf(of8Var.f).equals(Boolean.valueOf(of8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(of8 of8Var) {
        if (of8Var == null) {
            return 0;
        }
        String str = of8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(of8Var.a, of8Var.c, Boolean.valueOf(of8Var.e), Boolean.valueOf(of8Var.f));
    }
}
