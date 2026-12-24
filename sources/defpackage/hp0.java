package defpackage;
public final class hp0 implements ia6 {
    public static final hp0 a = new Object();
    public static final u39 b = new u39("kotlin.Boolean", t39.b);

    @Override
    public final void b(u50 u50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (u50Var.a) {
            u50Var.k(String.valueOf(booleanValue));
        } else {
            ((cn1) ((n61) u50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(u8g u8gVar) {
        boolean z;
        boolean z2;
        dy6 dy6Var = (dy6) u8gVar.d;
        int y = dy6Var.y();
        String str = (String) dy6Var.f;
        if (y != str.length()) {
            if (str.charAt(y) == '\"') {
                y++;
                z = true;
            } else {
                z = false;
            }
            int u = dy6Var.u(y);
            if (u < str.length() && u != -1) {
                int i = u + 1;
                int charAt = str.charAt(u) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        dy6Var.f(i, "rue");
                        z2 = true;
                    } else {
                        dy6.m(dy6Var, "Expected valid boolean literal prefix, but had '" + dy6Var.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    dy6Var.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (dy6Var.b != str.length()) {
                        if (str.charAt(dy6Var.b) == '\"') {
                            dy6Var.b++;
                        } else {
                            dy6.m(dy6Var, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        dy6.m(dy6Var, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            dy6.m(dy6Var, "EOF", 0, 6);
            throw null;
        }
        dy6.m(dy6Var, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final fra d() {
        return b;
    }
}
