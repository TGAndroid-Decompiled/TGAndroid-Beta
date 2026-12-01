package defpackage;

import j$.util.Objects;
public abstract class h1f {
    public static boolean a(hb8 hb8Var, hb8 hb8Var2) {
        if (hb8Var == null) {
            if (hb8Var2 == null) {
                return true;
            }
        } else if (hb8Var2 != null) {
            String str = hb8Var.d;
            String str2 = hb8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(hb8Var.a), Objects.toString(hb8Var2.a)) || !Objects.equals(hb8Var.c, hb8Var2.c) || !Boolean.valueOf(hb8Var.e).equals(Boolean.valueOf(hb8Var2.e)) || !Boolean.valueOf(hb8Var.f).equals(Boolean.valueOf(hb8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(hb8 hb8Var) {
        if (hb8Var == null) {
            return 0;
        }
        String str = hb8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(hb8Var.a, hb8Var.c, Boolean.valueOf(hb8Var.e), Boolean.valueOf(hb8Var.f));
    }
}
