package defpackage;
public final class g26 {
    public static final g26 d = new g26();
    public final xo3 a = new xo3((byte) 14);
    public final xsf b = vqd.a;
    public final ev2 c = new ev2((byte) 1);

    public final Object a(x26 x26Var, String str) {
        byte b;
        x26Var.getClass();
        pac pacVar = new pac(str);
        Object l = new duf(this, qcd.c, pacVar, x26Var.d()).l(x26Var);
        String str2 = (String) pacVar.f;
        int i = pacVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                pacVar.b = i2;
                b = czd.a(charAt);
                break;
            }
            i = i2;
        }
        pacVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        pac.m(pacVar, "Expected EOF after parsing, but had " + str.charAt(pacVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(x26 x26Var, Object obj) {
        char[] cArr;
        Object removeLast;
        x26Var.getClass();
        il1 il1Var = new il1((byte) 1);
        hl1 hl1Var = hl1.c;
        synchronized (hl1Var) {
            jt jtVar = hl1Var.a;
            cArr = null;
            if (jtVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = jtVar.removeLast();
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
            new k40(new w41(il1Var, (byte) 3), this, qcd.c, new k40[qcd.n.h()]).j(x26Var, obj);
            return il1Var.toString();
        } finally {
            il1Var.b();
        }
    }
}
