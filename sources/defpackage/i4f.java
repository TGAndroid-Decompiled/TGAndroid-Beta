package defpackage;

import j$.util.Objects;
public abstract class i4f {
    public static boolean a(qd8 qd8Var, qd8 qd8Var2) {
        if (qd8Var == null) {
            if (qd8Var2 == null) {
                return true;
            }
        } else if (qd8Var2 != null) {
            String str = qd8Var.d;
            String str2 = qd8Var2.d;
            if (str == null && str2 == null) {
                if (!Objects.equals(Objects.toString(qd8Var.a), Objects.toString(qd8Var2.a)) || !Objects.equals(qd8Var.c, qd8Var2.c) || !Boolean.valueOf(qd8Var.e).equals(Boolean.valueOf(qd8Var2.e)) || !Boolean.valueOf(qd8Var.f).equals(Boolean.valueOf(qd8Var2.f))) {
                    return false;
                }
                return true;
            }
            return Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(qd8 qd8Var) {
        if (qd8Var == null) {
            return 0;
        }
        String str = qd8Var.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(qd8Var.a, qd8Var.c, Boolean.valueOf(qd8Var.e), Boolean.valueOf(qd8Var.f));
    }
}
