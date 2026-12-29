package defpackage;
public final class n36 {
    public static final n36 d = new n36();
    public final cl2 a = new cl2((byte) 23);
    public final fm5 b = yig.a;
    public final oag c = new oag((byte) 27);

    public final Object a(e46 e46Var, String str) {
        byte b;
        e46Var.getClass();
        fs6 fs6Var = new fs6(str);
        Object l = new cmi(this, y4g.c, fs6Var, e46Var.d()).l(e46Var);
        String str2 = (String) fs6Var.f;
        int i = fs6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                fs6Var.b = i2;
                b = nrg.a(charAt);
                break;
            }
            i = i2;
        }
        fs6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        fs6.n(fs6Var, "Expected EOF after parsing, but had " + str.charAt(fs6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(e46 e46Var, Object obj) {
        char[] cArr;
        Object removeLast;
        e46Var.getClass();
        ml1 ml1Var = new ml1((byte) 1);
        ll1 ll1Var = ll1.c;
        synchronized (ll1Var) {
            vt vtVar = ll1Var.a;
            cArr = null;
            if (vtVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = vtVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                ll1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        ml1Var.b = cArr;
        try {
            new d50(new f51(ml1Var, (byte) 4), this, y4g.c, new d50[y4g.n.c()]).j(e46Var, obj);
            return ml1Var.toString();
        } finally {
            ml1Var.b();
        }
    }
}
