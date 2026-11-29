package defpackage;
public final class my5 {
    public static final my5 d = new my5();
    public final wn3 a = new wn3((byte) 14);
    public final bnf b = ukd.a;
    public final tp9 c = new tp9((byte) 27);

    public final Object a(dz5 dz5Var, String str) {
        byte b;
        dz5Var.getClass();
        e5c e5cVar = new e5c(str);
        Object l = new hof(this, u6d.c, e5cVar, dz5Var.d()).l(dz5Var);
        String str2 = (String) e5cVar.f;
        int i = e5cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                e5cVar.b = i2;
                b = zsd.a(charAt);
                break;
            }
            i = i2;
        }
        e5cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        e5c.m(e5cVar, "Expected EOF after parsing, but had " + str.charAt(e5cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(dz5 dz5Var, Object obj) {
        char[] cArr;
        Object removeLast;
        dz5Var.getClass();
        wk1 wk1Var = new wk1((byte) 1);
        vk1 vk1Var = vk1.c;
        synchronized (vk1Var) {
            lt ltVar = vk1Var.a;
            cArr = null;
            if (ltVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ltVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                vk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        wk1Var.b = cArr;
        try {
            new c40(new n41(wk1Var, (byte) 3), this, u6d.c, new c40[u6d.n.h()]).j(dz5Var, obj);
            return wk1Var.toString();
        } finally {
            wk1Var.b();
        }
    }
}
