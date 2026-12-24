package defpackage;
public final class on0 implements h46 {
    public static final on0 a = new Object();
    public static final ex8 b = new ex8("kotlin.Boolean", dx8.b);

    @Override
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((fl1) ((t41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(kzf kzfVar) {
        boolean z;
        boolean z2;
        bs6 bs6Var = (bs6) kzfVar.d;
        int w = bs6Var.w();
        String str = (String) bs6Var.f;
        if (w != str.length()) {
            if (str.charAt(w) == '\"') {
                w++;
                z = true;
            } else {
                z = false;
            }
            int u = bs6Var.u(w);
            if (u < str.length() && u != -1) {
                int i = u + 1;
                int charAt = str.charAt(u) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        bs6Var.f(i, "rue");
                        z2 = true;
                    } else {
                        bs6.m(bs6Var, "Expected valid boolean literal prefix, but had '" + bs6Var.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    bs6Var.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (bs6Var.b != str.length()) {
                        if (str.charAt(bs6Var.b) == '\"') {
                            bs6Var.b++;
                        } else {
                            bs6.m(bs6Var, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        bs6.m(bs6Var, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            bs6.m(bs6Var, "EOF", 0, 6);
            throw null;
        }
        bs6.m(bs6Var, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final nja d() {
        return b;
    }
}
