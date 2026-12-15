package defpackage;
public final class f36 {
    public static final f36 d = new f36();
    public final lp3 a = new lp3((byte) 14);
    public final wuf b = usd.a;
    public final ekd c = new ekd((byte) 27);

    public final Object a(w36 w36Var, String str) {
        byte b;
        w36Var.getClass();
        ncc nccVar = new ncc(str);
        Object l = new cwf(this, oed.c, nccVar, w36Var.d()).l(w36Var);
        String str2 = (String) nccVar.f;
        int i = nccVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                nccVar.b = i2;
                b = b1e.a(charAt);
                break;
            }
            i = i2;
        }
        nccVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        ncc.m(nccVar, "Expected EOF after parsing, but had " + str.charAt(nccVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(w36 w36Var, Object obj) {
        char[] cArr;
        Object removeLast;
        w36Var.getClass();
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
            new k40(new w41(il1Var, (byte) 3), this, oed.c, new k40[oed.n.h()]).j(w36Var, obj);
            return il1Var.toString();
        } finally {
            il1Var.b();
        }
    }
}
