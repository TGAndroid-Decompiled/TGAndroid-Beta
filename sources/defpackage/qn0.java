package defpackage;
public final class qn0 implements w36 {
    public static final qn0 a = new Object();
    public static final ov8 b = new ov8("kotlin.Boolean", nv8.b);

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
    public final Object c(cwf cwfVar) {
        boolean z;
        boolean z2;
        ncc nccVar = (ncc) cwfVar.d;
        int t = nccVar.t();
        String str = (String) nccVar.f;
        if (t != str.length()) {
            if (str.charAt(t) == '\"') {
                t++;
                z = true;
            } else {
                z = false;
            }
            int r = nccVar.r(t);
            if (r < str.length() && r != -1) {
                int i = r + 1;
                int charAt = str.charAt(r) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        nccVar.f(i, "rue");
                        z2 = true;
                    } else {
                        ncc.m(nccVar, "Expected valid boolean literal prefix, but had '" + nccVar.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    nccVar.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (nccVar.b != str.length()) {
                        if (str.charAt(nccVar.b) == '\"') {
                            nccVar.b++;
                        } else {
                            ncc.m(nccVar, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        ncc.m(nccVar, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            ncc.m(nccVar, "EOF", 0, 6);
            throw null;
        }
        ncc.m(nccVar, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final rha d() {
        return b;
    }
}
