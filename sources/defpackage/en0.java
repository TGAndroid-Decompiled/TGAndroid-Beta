package defpackage;
public final class en0 implements c16 {
    public static final en0 a = new Object();
    public static final ur8 b = new ur8("kotlin.Boolean", tr8.b);

    @Override
    public final void b(z30 z30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (z30Var.a) {
            z30Var.k(String.valueOf(booleanValue));
        } else {
            ((xk1) ((l41) z30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(prf prfVar) {
        boolean z;
        boolean z2;
        a8c a8cVar = (a8c) prfVar.d;
        int t = a8cVar.t();
        String str = (String) a8cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = a8cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        a8cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        a8c.m(a8cVar, "Expected valid boolean literal prefix, but had '" + a8cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    a8cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (a8cVar.b != str.length()) {
                        if (str.charAt(a8cVar.b) == '\"') {
                            a8cVar.b++;
                        } else {
                            a8c.m(a8cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        a8c.m(a8cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            a8c.m(a8cVar, "EOF", 0, 6);
            throw null;
        }
        a8c.m(a8cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final aea d() {
        return b;
    }
}
