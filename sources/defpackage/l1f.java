package defpackage;

import j$.util.Objects;
public abstract class l1f {
    public static boolean a(lb8 lb8Var, lb8 lb8Var2) {
        if (lb8Var == null) {
            if (lb8Var2 == null) {
                return true;
            }
        } else if (lb8Var2 != null) {
            String str = lb8Var.d;
            String str2 = lb8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(lb8Var.a), Objects.toString(lb8Var2.a)) || !Objects.equals(lb8Var.c, lb8Var2.c) || !Boolean.valueOf(lb8Var.e).equals(Boolean.valueOf(lb8Var2.e)) || !Boolean.valueOf(lb8Var.f).equals(Boolean.valueOf(lb8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(lb8 lb8Var) {
        if (lb8Var == null) {
            return 0;
        }
        String str = lb8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(lb8Var.a, lb8Var.c, Boolean.valueOf(lb8Var.e), Boolean.valueOf(lb8Var.f));
    }
}
