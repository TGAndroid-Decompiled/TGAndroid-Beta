package defpackage;
public final class qn0 implements r36 {
    public static final qn0 a = new Object();
    public static final iv8 b = new iv8("kotlin.Boolean", hv8.b);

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
    public final Object c(ovf ovfVar) {
        boolean z;
        boolean z2;
        ccc cccVar = (ccc) ovfVar.d;
        int t = cccVar.t();
        String str = (String) cccVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = cccVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        cccVar.f(i, "rue");
                        z2 = true;
                    } else {
                        ccc.m(cccVar, "Expected valid boolean literal prefix, but had '" + cccVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    cccVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (cccVar.b != str.length()) {
                        if (str.charAt(cccVar.b) == '\"') {
                            cccVar.b++;
                        } else {
                            ccc.m(cccVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        ccc.m(cccVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            ccc.m(cccVar, "EOF", 0, 6);
            throw null;
        }
        ccc.m(cccVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final lha d() {
        return b;
    }
}
