package defpackage;
public final class hm0 implements iy5 {
    public static final hm0 a = new Object();
    public static final to8 b = new to8("kotlin.Boolean", so8.b);

    @Override
    public final void b(c30 c30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (c30Var.a) {
            c30Var.k(String.valueOf(booleanValue));
        } else {
            ((yj1) ((o31) c30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(vnf vnfVar) {
        boolean z;
        boolean z2;
        u4c u4cVar = (u4c) vnfVar.d;
        int t = u4cVar.t();
        String str = (String) u4cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = u4cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        u4cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        u4c.m(u4cVar, "Expected valid boolean literal prefix, but had '" + u4cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    u4cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (u4cVar.b != str.length()) {
                        if (str.charAt(u4cVar.b) == '\"') {
                            u4cVar.b++;
                        } else {
                            u4c.m(u4cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        u4c.m(u4cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            u4c.m(u4cVar, "EOF", 0, 6);
            throw null;
        }
        u4c.m(u4cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final bba d() {
        return b;
    }
}
