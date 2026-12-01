package defpackage;
public final class sm0 implements i06 {
    public static final sm0 a = new Object();
    public static final gr8 b = new gr8("kotlin.Boolean", fr8.b);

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
    public final Object c(qqf qqfVar) {
        boolean z;
        boolean z2;
        i7c i7cVar = (i7c) qqfVar.d;
        int t = i7cVar.t();
        String str = (String) i7cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = i7cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        i7cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        i7c.m(i7cVar, "Expected valid boolean literal prefix, but had '" + i7cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    i7cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (i7cVar.b != str.length()) {
                        if (str.charAt(i7cVar.b) == '\"') {
                            i7cVar.b++;
                        } else {
                            i7c.m(i7cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        i7c.m(i7cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            i7c.m(i7cVar, "EOF", 0, 6);
            throw null;
        }
        i7c.m(i7cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final mda d() {
        return b;
    }
}
