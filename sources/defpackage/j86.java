package defpackage;
public final class j86 {
    public static final j86 d = new j86();
    public final re3 a = new re3((byte) 18);
    public final e4g b = b3e.a;
    public final sud c = new sud((byte) 27);

    public final Object a(a96 a96Var, String str) {
        byte b;
        a96Var.getClass();
        sw6 sw6Var = new sw6(str);
        Object l = new i6g(this, zod.c, sw6Var, a96Var.d()).l(a96Var);
        String str2 = (String) sw6Var.f;
        int i = sw6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                sw6Var.b = i2;
                b = kbe.a(charAt);
                break;
            }
            i = i2;
        }
        sw6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        sw6.m(sw6Var, "Expected EOF after parsing, but had " + str.charAt(sw6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(a96 a96Var, Object obj) {
        char[] cArr;
        Object removeLast;
        a96Var.getClass();
        em1 em1Var = new em1((byte) 1);
        dm1 dm1Var = dm1.c;
        synchronized (dm1Var) {
            lt ltVar = dm1Var.a;
            cArr = null;
            if (ltVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ltVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                dm1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        em1Var.b = cArr;
        try {
            new u40(new n51(em1Var, (byte) 3), this, zod.c, new u40[zod.n.f()]).j(a96Var, obj);
            return em1Var.toString();
        } finally {
            em1Var.b();
        }
    }
}
