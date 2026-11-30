package defpackage;
public final class uy5 {
    public static final uy5 d = new uy5();
    public final cn3 a = new cn3((byte) 14);
    public final hof b = emd.a;
    public final rq9 c = new rq9((byte) 27);

    public final Object a(lz5 lz5Var, String str) {
        byte b;
        lz5Var.getClass();
        b6c b6cVar = new b6c(str);
        Object l = new npf(this, a8d.c, b6cVar, lz5Var.d()).l(lz5Var);
        String str2 = (String) b6cVar.f;
        int i = b6cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                b6cVar.b = i2;
                b = lud.a(charAt);
                break;
            }
            i = i2;
        }
        b6cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        b6c.m(b6cVar, "Expected EOF after parsing, but had " + str.charAt(b6cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(lz5 lz5Var, Object obj) {
        char[] cArr;
        Object removeLast;
        lz5Var.getClass();
        yj1 yj1Var = new yj1((byte) 1);
        xj1 xj1Var = xj1.c;
        synchronized (xj1Var) {
            ks ksVar = xj1Var.a;
            cArr = null;
            if (ksVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ksVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                xj1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        yj1Var.b = cArr;
        try {
            new c30(new o31(yj1Var, (byte) 3), this, a8d.c, new c30[a8d.n.h()]).j(lz5Var, obj);
            return yj1Var.toString();
        } finally {
            yj1Var.b();
        }
    }
}
