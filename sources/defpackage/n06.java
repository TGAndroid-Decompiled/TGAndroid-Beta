package defpackage;
public final class n06 {
    public static final n06 d = new n06();
    public final oo3 a = new oo3((byte) 14);
    public final jqf b = iod.a;
    public final if9 c = new if9((byte) 26);

    public final Object a(e16 e16Var, String str) {
        byte b;
        e16Var.getClass();
        b8c b8cVar = new b8c(str);
        Object l = new prf(this, cad.c, b8cVar, e16Var.d()).l(e16Var);
        String str2 = (String) b8cVar.f;
        int i = b8cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                b8cVar.b = i2;
                b = owd.a(charAt);
                break;
            }
            i = i2;
        }
        b8cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        b8c.m(b8cVar, "Expected EOF after parsing, but had " + str.charAt(b8cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(e16 e16Var, Object obj) {
        char[] cArr;
        Object removeLast;
        e16Var.getClass();
        yk1 yk1Var = new yk1((byte) 1);
        xk1 xk1Var = xk1.c;
        synchronized (xk1Var) {
            xs xsVar = xk1Var.a;
            cArr = null;
            if (xsVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = xsVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                xk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        yk1Var.b = cArr;
        try {
            new a40(new m41(yk1Var, (byte) 3), this, cad.c, new a40[cad.n.h()]).j(e16Var, obj);
            return yk1Var.toString();
        } finally {
            yk1Var.b();
        }
    }
}
