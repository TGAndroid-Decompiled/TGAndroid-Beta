package defpackage;
public final class pn0 implements x26 {
    public static final pn0 a = new Object();
    public static final ru8 b = new ru8("kotlin.Boolean", qu8.b);

    @Override
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(duf dufVar) {
        boolean z;
        boolean z2;
        pac pacVar = (pac) dufVar.d;
        int t = pacVar.t();
        String str = (String) pacVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = pacVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        pacVar.f(i, "rue");
                        z2 = true;
                    } else {
                        pac.m(pacVar, "Expected valid boolean literal prefix, but had '" + pacVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    pacVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (pacVar.b != str.length()) {
                        if (str.charAt(pacVar.b) == '\"') {
                            pacVar.b++;
                        } else {
                            pac.m(pacVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        pac.m(pacVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            pac.m(pacVar, "EOF", 0, 6);
            throw null;
        }
        pac.m(pacVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final oga d() {
        return b;
    }
}
