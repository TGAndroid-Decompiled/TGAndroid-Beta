package defpackage;
public final class gp0 implements fa6 {
    public static final gp0 a = new Object();
    public static final u29 b = new u29("kotlin.Boolean", t29.b);

    @Override
    public final void b(u50 u50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (u50Var.a) {
            u50Var.k(String.valueOf(booleanValue));
        } else {
            ((an1) ((l61) u50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(l7g l7gVar) {
        boolean z;
        boolean z2;
        rlc rlcVar = (rlc) l7gVar.d;
        int v = rlcVar.v();
        String str = (String) rlcVar.f;
        if (v != str.length()) {
            if (str.charAt(v) == '\"') {
                v++;
                z = true;
            } else {
                z = false;
            }
            int r = rlcVar.r(v);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        rlcVar.f(i, "rue");
                        z2 = true;
                    } else {
                        rlc.m(rlcVar, "Expected valid boolean literal prefix, but had '" + rlcVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    rlcVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (rlcVar.b != str.length()) {
                        if (str.charAt(rlcVar.b) == '\"') {
                            rlcVar.b++;
                        } else {
                            rlc.m(rlcVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        rlc.m(rlcVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            rlc.m(rlcVar, "EOF", 0, 6);
            throw null;
        }
        rlc.m(rlcVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final fqa d() {
        return b;
    }
}
