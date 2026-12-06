package defpackage;
public final class kn0 implements s16 {
    public static final kn0 a = new Object();
    public static final lt8 b = new lt8("kotlin.Boolean", kt8.b);

    @Override
    public final void b(f40 f40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (f40Var.a) {
            f40Var.k(String.valueOf(booleanValue));
        } else {
            ((dl1) ((r41) f40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(ktf ktfVar) {
        boolean z;
        boolean z2;
        v9c v9cVar = (v9c) ktfVar.d;
        int t = v9cVar.t();
        String str = (String) v9cVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = v9cVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        v9cVar.f(i, "rue");
                        z2 = true;
                    } else {
                        v9c.m(v9cVar, "Expected valid boolean literal prefix, but had '" + v9cVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    v9cVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (v9cVar.b != str.length()) {
                        if (str.charAt(v9cVar.b) == '\"') {
                            v9cVar.b++;
                        } else {
                            v9c.m(v9cVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        v9c.m(v9cVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            v9c.m(v9cVar, "EOF", 0, 6);
            throw null;
        }
        v9c.m(v9cVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final tfa d() {
        return b;
    }
}
