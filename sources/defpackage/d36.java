package defpackage;
public final class d36 {
    public static final d36 d = new d36();
    public final lp3 a = new lp3((byte) 14);
    public final uuf b = ssd.a;
    public final ckd c = new ckd((byte) 27);

    public final Object a(u36 u36Var, String str) {
        byte b;
        u36Var.getClass();
        lcc lccVar = new lcc(str);
        Object l = new awf(this, med.c, lccVar, u36Var.d()).l(u36Var);
        String str2 = (String) lccVar.f;
        int i = lccVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                lccVar.b = i2;
                b = z0e.a(charAt);
                break;
            }
            i = i2;
        }
        lccVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        lcc.m(lccVar, "Expected EOF after parsing, but had " + str.charAt(lccVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(u36 u36Var, Object obj) {
        char[] cArr;
        Object removeLast;
        u36Var.getClass();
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
            new k40(new w41(il1Var, (byte) 3), this, med.c, new k40[med.n.h()]).j(u36Var, obj);
            return il1Var.toString();
        } finally {
            il1Var.b();
        }
    }
}
