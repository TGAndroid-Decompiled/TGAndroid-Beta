package defpackage;
public final class qn0 implements u36 {
    public static final qn0 a = new Object();
    public static final mv8 b = new mv8("kotlin.Boolean", lv8.b);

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
    public final Object c(awf awfVar) {
        boolean z;
        boolean z2;
        lcc lccVar = (lcc) awfVar.d;
        int t = lccVar.t();
        String str = (String) lccVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = lccVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        lccVar.f(i, "rue");
                        z2 = true;
                    } else {
                        lcc.m(lccVar, "Expected valid boolean literal prefix, but had '" + lccVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    lccVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (lccVar.b != str.length()) {
                        if (str.charAt(lccVar.b) == '\"') {
                            lccVar.b++;
                        } else {
                            lcc.m(lccVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        lcc.m(lccVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            lcc.m(lccVar, "EOF", 0, 6);
            throw null;
        }
        lcc.m(lccVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final pha d() {
        return b;
    }
}
