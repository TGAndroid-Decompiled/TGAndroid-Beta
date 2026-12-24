package defpackage;

import j$.util.Objects;
public abstract class ikf {
    public static boolean a(wn8 wn8Var, wn8 wn8Var2) {
        if (wn8Var == null) {
            if (wn8Var2 == null) {
                return true;
            }
        } else if (wn8Var2 != null) {
            String str = wn8Var.d;
            String str2 = wn8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(wn8Var.a), Objects.toString(wn8Var2.a)) || !Objects.equals(wn8Var.c, wn8Var2.c) || !Boolean.valueOf(wn8Var.e).equals(Boolean.valueOf(wn8Var2.e)) || !Boolean.valueOf(wn8Var.f).equals(Boolean.valueOf(wn8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(wn8 wn8Var) {
        if (wn8Var == null) {
            return 0;
        }
        String str = wn8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(wn8Var.a, wn8Var.c, Boolean.valueOf(wn8Var.e), Boolean.valueOf(wn8Var.f));
    }
}
