package defpackage;
public final class c06 {
    public static final c06 d = new c06();
    public final oh2 a = new oh2((byte) 26);
    public final ojh b = qqg.a;
    public final tm6 c = new tm6((byte) 27);

    public final Object a(t06 t06Var, String str) {
        byte b;
        t06Var.getClass();
        mo6 mo6Var = new mo6(str);
        Object l = new nti(this, ncg.c, mo6Var, t06Var.d()).l(t06Var);
        String str2 = (String) mo6Var.f;
        int i = mo6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                mo6Var.b = i2;
                b = fzg.a(charAt);
                break;
            }
            i = i2;
        }
        mo6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        mo6.o(mo6Var, "Expected EOF after parsing, but had " + str.charAt(mo6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(t06 t06Var, Object obj) {
        char[] cArr;
        Object removeLast;
        t06Var.getClass();
        tk1 tk1Var = new tk1((byte) 1);
        sk1 sk1Var = sk1.c;
        synchronized (sk1Var) {
            wt wtVar = sk1Var.a;
            cArr = null;
            if (wtVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = wtVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                sk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        tk1Var.b = cArr;
        try {
            new y40(new t41(tk1Var, (byte) 4), this, ncg.c, new y40[ncg.n.c()]).j(t06Var, obj);
            return tk1Var.toString();
        } finally {
            tk1Var.b();
        }
    }
}
