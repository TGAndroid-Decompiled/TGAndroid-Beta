package defpackage;
public final class sz5 {
    public static final sz5 d = new sz5();
    public final vn3 a = new vn3((byte) 14);
    public final jpf b = ind.a;
    public final yl6 c = new yl6((byte) 26);

    public final Object a(j06 j06Var, String str) {
        byte b;
        j06Var.getClass();
        g7c g7cVar = new g7c(str);
        Object l = new pqf(this, d9d.c, g7cVar, j06Var.d()).l(j06Var);
        String str2 = (String) g7cVar.f;
        int i = g7cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                g7cVar.b = i2;
                b = pvd.a(charAt);
                break;
            }
            i = i2;
        }
        g7cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        g7c.m(g7cVar, "Expected EOF after parsing, but had " + str.charAt(g7cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(j06 j06Var, Object obj) {
        char[] cArr;
        Object removeLast;
        j06Var.getClass();
        kk1 kk1Var = new kk1((byte) 1);
        jk1 jk1Var = jk1.c;
        synchronized (jk1Var) {
            js jsVar = jk1Var.a;
            cArr = null;
            if (jsVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = jsVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                jk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        kk1Var.b = cArr;
        try {
            new m30(new z31(kk1Var, (byte) 3), this, d9d.c, new m30[d9d.n.h()]).j(j06Var, obj);
            return kk1Var.toString();
        } finally {
            kk1Var.b();
        }
    }
}
