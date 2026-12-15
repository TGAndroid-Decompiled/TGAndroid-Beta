package defpackage;
public final class a36 {
    public static final a36 d = new a36();
    public final jp3 a = new jp3((byte) 14);
    public final iuf b = gsd.a;
    public final rjd c = new rjd((byte) 27);

    public final Object a(r36 r36Var, String str) {
        byte b;
        r36Var.getClass();
        ccc cccVar = new ccc(str);
        Object l = new ovf(this, bed.c, cccVar, r36Var.d()).l(r36Var);
        String str2 = (String) cccVar.f;
        int i = cccVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                cccVar.b = i2;
                b = n0e.a(charAt);
                break;
            }
            i = i2;
        }
        cccVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        ccc.m(cccVar, "Expected EOF after parsing, but had " + str.charAt(cccVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(r36 r36Var, Object obj) {
        char[] cArr;
        Object removeLast;
        r36Var.getClass();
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
            new k40(new w41(il1Var, (byte) 3), this, bed.c, new k40[bed.n.h()]).j(r36Var, obj);
            return il1Var.toString();
        } finally {
            il1Var.b();
        }
    }
}
