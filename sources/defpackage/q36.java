package defpackage;
public final class q36 {
    public static final q36 d = new q36();
    public final ue3 a = new ue3((byte) 15);
    public final eyf b = zvd.a;
    public final zd3 c = new zd3((byte) 1);

    public final Object a(h46 h46Var, String str) {
        byte b;
        h46Var.getClass();
        bs6 bs6Var = new bs6(str);
        Object l = new kzf(this, yhd.c, bs6Var, h46Var.d()).l(h46Var);
        String str2 = (String) bs6Var.f;
        int i = bs6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                bs6Var.b = i2;
                b = f4e.a(charAt);
                break;
            }
            i = i2;
        }
        bs6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        bs6.m(bs6Var, "Expected EOF after parsing, but had " + str.charAt(bs6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(h46 h46Var, Object obj) {
        char[] cArr;
        Object removeLast;
        h46Var.getClass();
        fl1 fl1Var = new fl1((byte) 1);
        el1 el1Var = el1.c;
        synchronized (el1Var) {
            kt ktVar = el1Var.a;
            cArr = null;
            if (ktVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ktVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                el1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        fl1Var.b = cArr;
        try {
            new k40(new t41(fl1Var, (byte) 3), this, yhd.c, new k40[yhd.n.c()]).j(h46Var, obj);
            return fl1Var.toString();
        } finally {
            fl1Var.b();
        }
    }
}
