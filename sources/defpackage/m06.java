package defpackage;
public final class m06 {
    public static final m06 d = new m06();
    public final no3 a = new no3((byte) 14);
    public final kqf b = jod.a;
    public final if9 c = new if9((byte) 26);

    public final Object a(d16 d16Var, String str) {
        byte b;
        d16Var.getClass();
        b8c b8cVar = new b8c(str);
        Object l = new qrf(this, dad.c, b8cVar, d16Var.d()).l(d16Var);
        String str2 = (String) b8cVar.f;
        int i = b8cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                b8cVar.b = i2;
                b = pwd.a(charAt);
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

    public final String b(d16 d16Var, Object obj) {
        char[] cArr;
        Object removeLast;
        d16Var.getClass();
        xk1 xk1Var = new xk1((byte) 1);
        wk1 wk1Var = wk1.c;
        synchronized (wk1Var) {
            ws wsVar = wk1Var.a;
            cArr = null;
            if (wsVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = wsVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                wk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        xk1Var.b = cArr;
        try {
            new z30(new l41(xk1Var, (byte) 3), this, dad.c, new z30[dad.n.h()]).j(d16Var, obj);
            return xk1Var.toString();
        } finally {
            xk1Var.b();
        }
    }
}
