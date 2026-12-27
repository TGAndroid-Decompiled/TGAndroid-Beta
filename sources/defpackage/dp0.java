package defpackage;
public final class dp0 implements aa6 {
    public static final dp0 a = new Object();
    public static final p39 b = new p39("kotlin.Boolean", o39.b);

    @Override
    public final void b(s50 s50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (s50Var.a) {
            s50Var.k(String.valueOf(booleanValue));
        } else {
            ((wm1) ((h61) s50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override
    public final Object c(bsh bshVar) {
        boolean z;
        boolean z2;
        wx6 wx6Var = (wx6) bshVar.d;
        int y = wx6Var.y();
        String str = (String) wx6Var.f;
        if (y != str.length()) {
            if (str.charAt(y) == '\"') {
                y++;
                z = true;
            } else {
                z = false;
            }
            int u = wx6Var.u(y);
            if (u < str.length() && u != -1) {
                int i = u + 1;
                int charAt = str.charAt(u) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        wx6Var.f(i, "rue");
                        z2 = true;
                    } else {
                        wx6.m(wx6Var, "Expected valid boolean literal prefix, but had '" + wx6Var.k() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    wx6Var.f(i, "alse");
                    z2 = false;
                }
                if (z) {
                    if (wx6Var.b != str.length()) {
                        if (str.charAt(wx6Var.b) == '\"') {
                            wx6Var.b++;
                        } else {
                            wx6.m(wx6Var, "Expected closing quotation mark", 0, 6);
                            throw null;
                        }
                    } else {
                        wx6.m(wx6Var, "EOF", 0, 6);
                        throw null;
                    }
                }
                return Boolean.valueOf(z2);
            }
            wx6.m(wx6Var, "EOF", 0, 6);
            throw null;
        }
        wx6.m(wx6Var, "EOF", 0, 6);
        throw null;
    }

    @Override
    public final xqa d() {
        return b;
    }
}
