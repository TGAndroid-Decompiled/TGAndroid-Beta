package defpackage;
public final class l06 {
    public static final l06 d = new l06();
    public final no3 a = new no3((byte) 14);
    public final jqf b = iod.a;
    public final hf9 c = new hf9((byte) 26);

    public final Object a(c16 c16Var, String str) {
        byte b;
        c16Var.getClass();
        a8c a8cVar = new a8c(str);
        Object l = new prf(this, cad.c, a8cVar, c16Var.d()).l(c16Var);
        String str2 = (String) a8cVar.f;
        int i = a8cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                a8cVar.b = i2;
                b = owd.a(charAt);
                break;
            }
            i = i2;
        }
        a8cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        a8c.m(a8cVar, "Expected EOF after parsing, but had " + str.charAt(a8cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(c16 c16Var, Object obj) {
        char[] cArr;
        Object removeLast;
        c16Var.getClass();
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
            new z30(new l41(xk1Var, (byte) 3), this, cad.c, new z30[cad.n.h()]).j(c16Var, obj);
            return xk1Var.toString();
        } finally {
            xk1Var.b();
        }
    }
}
