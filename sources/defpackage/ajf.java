package defpackage;

import j$.util.Objects;
public abstract class ajf {
    public static boolean a(wm8 wm8Var, wm8 wm8Var2) {
        if (wm8Var == null) {
            if (wm8Var2 == null) {
                return true;
            }
        } else if (wm8Var2 != null) {
            String str = wm8Var.d;
            String str2 = wm8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(wm8Var.a), Objects.toString(wm8Var2.a)) || !Objects.equals(wm8Var.c, wm8Var2.c) || !Boolean.valueOf(wm8Var.e).equals(Boolean.valueOf(wm8Var2.e)) || !Boolean.valueOf(wm8Var.f).equals(Boolean.valueOf(wm8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(wm8 wm8Var) {
        if (wm8Var == null) {
            return 0;
        }
        String str = wm8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(wm8Var.a, wm8Var.c, Boolean.valueOf(wm8Var.e), Boolean.valueOf(wm8Var.f));
    }
}
