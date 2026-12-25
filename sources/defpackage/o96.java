package defpackage;
public final class o96 {
    public static final o96 d = new o96();
    public final z63 a = new z63((byte) 19);
    public final h5g b = i4e.a;
    public final wvd c = new wvd((byte) 27);

    public final Object a(fa6 fa6Var, String str) {
        byte b;
        fa6Var.getClass();
        rlc rlcVar = new rlc(str);
        Object l = new l7g(this, fqd.c, rlcVar, fa6Var.d()).l(fa6Var);
        String str2 = (String) rlcVar.f;
        int i = rlcVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                rlcVar.b = i2;
                b = wce.a(charAt);
                break;
            }
            i = i2;
        }
        rlcVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        rlc.m(rlcVar, "Expected EOF after parsing, but had " + str.charAt(rlcVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(fa6 fa6Var, Object obj) {
        char[] cArr;
        Object removeLast;
        fa6Var.getClass();
        an1 an1Var = new an1((byte) 1);
        zm1 zm1Var = zm1.c;
        synchronized (zm1Var) {
            lu luVar = zm1Var.a;
            cArr = null;
            if (luVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = luVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                zm1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        an1Var.b = cArr;
        try {
            new u50(new l61(an1Var, (byte) 3), this, fqd.c, new u50[fqd.n.c()]).j(fa6Var, obj);
            return an1Var.toString();
        } finally {
            an1Var.b();
        }
    }
}
