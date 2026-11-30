package defpackage;
public final class rx5 {
    public static final rx5 d = new rx5();
    public final zm3 a = new zm3((byte) 13);
    public final pmf b = hkd.a;
    public final kp9 c = new kp9((byte) 27);

    public final Object a(iy5 iy5Var, String str) {
        byte b;
        iy5Var.getClass();
        u4c u4cVar = new u4c(str);
        Object l = new vnf(this, h6d.c, u4cVar, iy5Var.d()).l(iy5Var);
        String str2 = (String) u4cVar.f;
        int i = u4cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                u4cVar.b = i2;
                b = isd.a(charAt);
                break;
            }
            i = i2;
        }
        u4cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        u4c.m(u4cVar, "Expected EOF after parsing, but had " + str.charAt(u4cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(iy5 iy5Var, Object obj) {
        char[] cArr;
        Object removeLast;
        iy5Var.getClass();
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
            new c30(new o31(yj1Var, (byte) 3), this, h6d.c, new c30[h6d.n.h()]).j(iy5Var, obj);
            return yj1Var.toString();
        } finally {
            yj1Var.b();
        }
    }
}
