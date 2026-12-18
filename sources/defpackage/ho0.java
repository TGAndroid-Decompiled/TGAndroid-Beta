package defpackage;
public final class ho0 implements a96 {
    public static final ho0 a = new Object();
    public static final h29 b = new h29("kotlin.Boolean", g29.b);

    @Override
    public final void b(u40 u40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (u40Var.a) {
            u40Var.k(String.valueOf(booleanValue));
        } else {
            ((em1) ((n51) u40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(i6g i6gVar) {
        boolean z;
        boolean z2;
        sw6 sw6Var = (sw6) i6gVar.d;
        int y = sw6Var.y();
        String str = (String) sw6Var.f;
        if (y != str.length()) {
            if (str.charAt(y) == '\"') {
                y++;
                z = true;
            } else {
                z = false;
            }
            int u = sw6Var.u(y);
            if (u < str.length() && u != -1) {
                int i = u + 1;
                int charAt = str.charAt(u) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        sw6Var.f(i, "rue");
                        z2 = true;
                    } else {
                        sw6.m(sw6Var, "Expected valid boolean literal prefix, but had '" + sw6Var.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    sw6Var.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (sw6Var.b != str.length()) {
                        if (str.charAt(sw6Var.b) == '\"') {
                            sw6Var.b++;
                        } else {
                            sw6.m(sw6Var, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        sw6.m(sw6Var, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            sw6.m(sw6Var, "EOF", 0, 6);
            throw null;
        }
        sw6.m(sw6Var, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final opa d() {
        return b;
    }
}
