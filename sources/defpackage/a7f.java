package defpackage;

import j$.util.Objects;
public abstract class a7f {
    public static boolean a(rf8 rf8Var, rf8 rf8Var2) {
        if (rf8Var == null) {
            if (rf8Var2 == null) {
                return true;
            }
        } else if (rf8Var2 != null) {
            String str = rf8Var.d;
            String str2 = rf8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(rf8Var.a), Objects.toString(rf8Var2.a)) || !Objects.equals(rf8Var.c, rf8Var2.c) || !Boolean.valueOf(rf8Var.e).equals(Boolean.valueOf(rf8Var2.e)) || !Boolean.valueOf(rf8Var.f).equals(Boolean.valueOf(rf8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(rf8 rf8Var) {
        if (rf8Var == null) {
            return 0;
        }
        String str = rf8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(rf8Var.a, rf8Var.c, Boolean.valueOf(rf8Var.e), Boolean.valueOf(rf8Var.f));
    }
}
