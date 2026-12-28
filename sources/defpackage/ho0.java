package defpackage;
public final class ho0 implements d46 {
    public static final ho0 a = new Object();
    public static final cv8 b = new cv8("kotlin.Boolean", bv8.b);

    @Override
    public final void b(d50 d50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (d50Var.a) {
            d50Var.k(String.valueOf(booleanValue));
        } else {
            ((ll1) ((e51) d50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(iii iiiVar) {
        boolean z;
        boolean z2;
        gxe gxeVar = (gxe) iiiVar.d;
        int w = gxeVar.w();
        String str = (String) gxeVar.f;
        if (w != str.length()) {
            if (str.charAt(w) == '\"') {
                w++;
                z = true;
            } else {
                z = false;
            }
            int s = gxeVar.s(w);
            if (s < str.length() && s != -1) {
                int i = s + 1;
                int charAt = str.charAt(s) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        gxeVar.g(i, "rue");
                        z2 = true;
                    } else {
                        gxe.n(gxeVar, "Expected valid boolean literal prefix, but had '" + gxeVar.l() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    gxeVar.g(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (gxeVar.b != str.length()) {
                        if (str.charAt(gxeVar.b) == '\"') {
                            gxeVar.b++;
                        } else {
                            gxe.n(gxeVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        gxe.n(gxeVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            gxe.n(gxeVar, "EOF", 0, 6);
            throw null;
        }
        gxe.n(gxeVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final uga d() {
        return b;
    }
}
