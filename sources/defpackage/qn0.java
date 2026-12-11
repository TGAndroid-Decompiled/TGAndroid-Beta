package defpackage;
public final class qn0 implements v26 {
    public static final qn0 a = new Object();
    public static final iu8 b = new iu8("kotlin.Boolean", hu8.b);

    @Override
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((fl1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(vtf vtfVar) {
        boolean z;
        boolean z2;
        jac jacVar = (jac) vtfVar.d;
        int t = jacVar.t();
        String str = (String) jacVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = jacVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        jacVar.f(i, "rue");
                        z2 = true;
                    } else {
                        jac.m(jacVar, "Expected valid boolean literal prefix, but had '" + jacVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    jacVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (jacVar.b != str.length()) {
                        if (str.charAt(jacVar.b) == '\"') {
                            jacVar.b++;
                        } else {
                            jac.m(jacVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        jac.m(jacVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            jac.m(jacVar, "EOF", 0, 6);
            throw null;
        }
        jac.m(jacVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final gga d() {
        return b;
    }
}
