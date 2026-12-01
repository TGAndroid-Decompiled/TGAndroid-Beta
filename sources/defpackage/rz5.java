package defpackage;
public final class rz5 {
    public static final rz5 d = new rz5();
    public final un3 a = new un3((byte) 14);
    public final gpf b = fnd.a;
    public final xl6 c = new xl6((byte) 26);

    public final Object a(i06 i06Var, String str) {
        byte b;
        i06Var.getClass();
        d7c d7cVar = new d7c(str);
        Object l = new mqf(this, a9d.c, d7cVar, i06Var.d()).l(i06Var);
        String str2 = (String) d7cVar.f;
        int i = d7cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                d7cVar.b = i2;
                b = mvd.a(charAt);
                break;
            }
            i = i2;
        }
        d7cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        d7c.m(d7cVar, "Expected EOF after parsing, but had " + str.charAt(d7cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(i06 i06Var, Object obj) {
        char[] cArr;
        Object removeLast;
        i06Var.getClass();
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
            new m30(new z31(kk1Var, (byte) 3), this, a9d.c, new m30[a9d.n.h()]).j(i06Var, obj);
            return kk1Var.toString();
        } finally {
            kk1Var.b();
        }
    }
}
