package defpackage;

import j$.util.Objects;
public abstract class iaf {
    public static boolean a(ih8 ih8Var, ih8 ih8Var2) {
        if (ih8Var == null) {
            if (ih8Var2 == null) {
                return true;
            }
        } else if (ih8Var2 != null) {
            String str = ih8Var.d;
            String str2 = ih8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(ih8Var.a), Objects.toString(ih8Var2.a)) || !Objects.equals(ih8Var.c, ih8Var2.c) || !Boolean.valueOf(ih8Var.e).equals(Boolean.valueOf(ih8Var2.e)) || !Boolean.valueOf(ih8Var.f).equals(Boolean.valueOf(ih8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ih8 ih8Var) {
        if (ih8Var == null) {
            return 0;
        }
        String str = ih8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(ih8Var.a, ih8Var.c, Boolean.valueOf(ih8Var.e), Boolean.valueOf(ih8Var.f));
    }
}
