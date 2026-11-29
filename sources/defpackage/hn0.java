package defpackage;
public final class hn0 implements dz5 {
    public static final hn0 a = new Object();
    public static final cp8 b = new cp8("kotlin.Boolean", bp8.b);

    @Override
    public final void b(c40 c40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (c40Var.a) {
            c40Var.k(String.valueOf(booleanValue));
        } else {
            ((wk1) ((n41) c40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(hof hofVar) {
        boolean z;
        boolean z2;
        e5c e5cVar = (e5c) hofVar.d;
        int t = e5cVar.t();
        String str = (String) e5cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = e5cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        e5cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        e5c.m(e5cVar, "Expected valid boolean literal prefix, but had '" + e5cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    e5cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (e5cVar.b != str.length()) {
                        if (str.charAt(e5cVar.b) == '\"') {
                            e5cVar.b++;
                        } else {
                            e5c.m(e5cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        e5c.m(e5cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            e5c.m(e5cVar, "EOF", 0, 6);
            throw null;
        }
        e5c.m(e5cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final hba d() {
        return b;
    }
}
