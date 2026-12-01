package defpackage;
public final class sm0 implements i06 {
    public static final sm0 a = new Object();
    public static final cr8 b = new cr8("kotlin.Boolean", br8.b);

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
    public final Object c(mqf mqfVar) {
        boolean z;
        boolean z2;
        d7c d7cVar = (d7c) mqfVar.d;
        int t = d7cVar.t();
        String str = (String) d7cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = d7cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        d7cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        d7c.m(d7cVar, "Expected valid boolean literal prefix, but had '" + d7cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    d7cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (d7cVar.b != str.length()) {
                        if (str.charAt(d7cVar.b) == '\"') {
                            d7cVar.b++;
                        } else {
                            d7c.m(d7cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        d7c.m(d7cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            d7c.m(d7cVar, "EOF", 0, 6);
            throw null;
        }
        d7c.m(d7cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final ida d() {
        return b;
    }
}
