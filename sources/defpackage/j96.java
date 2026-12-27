package defpackage;
public final class j96 {
    public static final j96 d = new j96();
    public final t63 a = new t63((byte) 19);
    public final wph b = yof.a;
    public final bl3 c = new bl3((byte) 0);

    public final Object a(aa6 aa6Var, String str) {
        byte b;
        aa6Var.getClass();
        wx6 wx6Var = new wx6(str);
        Object l = new bsh(this, taf.c, wx6Var, aa6Var.d()).l(aa6Var);
        String str2 = (String) wx6Var.f;
        int i = wx6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                wx6Var.b = i2;
                b = mxf.a(charAt);
                break;
            }
            i = i2;
        }
        wx6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        wx6.m(wx6Var, "Expected EOF after parsing, but had " + str.charAt(wx6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(aa6 aa6Var, Object obj) {
        char[] cArr;
        Object removeLast;
        aa6Var.getClass();
        wm1 wm1Var = new wm1((byte) 1);
        vm1 vm1Var = vm1.c;
        synchronized (vm1Var) {
            ju juVar = vm1Var.a;
            cArr = null;
            if (juVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = juVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                vm1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        wm1Var.b = cArr;
        try {
            new s50(new h61(wm1Var, (byte) 3), this, taf.c, new s50[taf.n.c()]).j(aa6Var, obj);
            return wm1Var.toString();
        } finally {
            wm1Var.b();
        }
    }
}
