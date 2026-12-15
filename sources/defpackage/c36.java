package defpackage;
public final class c36 {
    public static final c36 d = new c36();
    public final lp3 a = new lp3((byte) 14);
    public final suf b = qsd.a;
    public final akd c = new akd((byte) 27);

    public final Object a(t36 t36Var, String str) {
        byte b;
        t36Var.getClass();
        jcc jccVar = new jcc(str);
        Object l = new yvf(this, ked.c, jccVar, t36Var.d()).l(t36Var);
        String str2 = (String) jccVar.f;
        int i = jccVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                jccVar.b = i2;
                b = x0e.a(charAt);
                break;
            }
            i = i2;
        }
        jccVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        jcc.m(jccVar, "Expected EOF after parsing, but had " + str.charAt(jccVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(t36 t36Var, Object obj) {
        char[] cArr;
        Object removeLast;
        t36Var.getClass();
        il1 il1Var = new il1((byte) 1);
        hl1 hl1Var = hl1.c;
        synchronized (hl1Var) {
            kt ktVar = hl1Var.a;
            cArr = null;
            if (ktVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ktVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                hl1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        il1Var.b = cArr;
        try {
            new k40(new w41(il1Var, (byte) 3), this, ked.c, new k40[ked.n.h()]).j(t36Var, obj);
            return il1Var.toString();
        } finally {
            il1Var.b();
        }
    }
}
