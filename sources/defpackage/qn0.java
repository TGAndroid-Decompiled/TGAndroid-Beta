package defpackage;
public final class qn0 implements t36 {
    public static final qn0 a = new Object();
    public static final lv8 b = new lv8("kotlin.Boolean", kv8.b);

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
    public final Object c(yvf yvfVar) {
        boolean z;
        boolean z2;
        jcc jccVar = (jcc) yvfVar.d;
        int t = jccVar.t();
        String str = (String) jccVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = jccVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        jccVar.f(i, "rue");
                        z2 = true;
                    } else {
                        jcc.m(jccVar, "Expected valid boolean literal prefix, but had '" + jccVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    jccVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (jccVar.b != str.length()) {
                        if (str.charAt(jccVar.b) == '\"') {
                            jccVar.b++;
                        } else {
                            jcc.m(jccVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        jcc.m(jccVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            jcc.m(jccVar, "EOF", 0, 6);
            throw null;
        }
        jcc.m(jccVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final oha d() {
        return b;
    }
}
