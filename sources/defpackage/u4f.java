package defpackage;

import j$.util.Objects;
public abstract class u4f {
    public static boolean a(me8 me8Var, me8 me8Var2) {
        if (me8Var == null) {
            if (me8Var2 == null) {
                return true;
            }
        } else if (me8Var2 != null) {
            String str = me8Var.d;
            String str2 = me8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(me8Var.a), Objects.toString(me8Var2.a)) || !Objects.equals(me8Var.c, me8Var2.c) || !Boolean.valueOf(me8Var.e).equals(Boolean.valueOf(me8Var2.e)) || !Boolean.valueOf(me8Var.f).equals(Boolean.valueOf(me8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(me8 me8Var) {
        if (me8Var == null) {
            return 0;
        }
        String str = me8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(me8Var.a, me8Var.c, Boolean.valueOf(me8Var.e), Boolean.valueOf(me8Var.f));
    }
}
