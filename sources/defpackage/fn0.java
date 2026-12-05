package defpackage;
public final class fn0 implements n16 {
    public static final fn0 a = new Object();
    public static final ft8 b = new ft8("kotlin.Boolean", et8.b);

    @Override
    public final void b(a40 a40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (a40Var.a) {
            a40Var.k(String.valueOf(booleanValue));
        } else {
            ((xk1) ((m41) a40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(etf etfVar) {
        boolean z;
        boolean z2;
        p9c p9cVar = (p9c) etfVar.d;
        int t = p9cVar.t();
        String str = (String) p9cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = p9cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        p9cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        p9c.m(p9cVar, "Expected valid boolean literal prefix, but had '" + p9cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    p9cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (p9cVar.b != str.length()) {
                        if (str.charAt(p9cVar.b) == '\"') {
                            p9cVar.b++;
                        } else {
                            p9c.m(p9cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        p9c.m(p9cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            p9c.m(p9cVar, "EOF", 0, 6);
            throw null;
        }
        p9c.m(p9cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final ifa d() {
        return b;
    }
}
