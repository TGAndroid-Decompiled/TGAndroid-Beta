package defpackage;
public final class sm0 implements j06 {
    public static final sm0 a = new Object();
    public static final fr8 b = new fr8("kotlin.Boolean", er8.b);

    @Override
    public final void b(m30 m30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (m30Var.a) {
            m30Var.k(String.valueOf(booleanValue));
        } else {
            ((kk1) ((z31) m30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(pqf pqfVar) {
        boolean z;
        boolean z2;
        g7c g7cVar = (g7c) pqfVar.d;
        int t = g7cVar.t();
        String str = (String) g7cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = g7cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        g7cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        g7c.m(g7cVar, "Expected valid boolean literal prefix, but had '" + g7cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    g7cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (g7cVar.b != str.length()) {
                        if (str.charAt(g7cVar.b) == '\"') {
                            g7cVar.b++;
                        } else {
                            g7c.m(g7cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        g7c.m(g7cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            g7c.m(g7cVar, "EOF", 0, 6);
            throw null;
        }
        g7c.m(g7cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final lda d() {
        return b;
    }
}
