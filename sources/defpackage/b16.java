package defpackage;
public final class b16 {
    public static final b16 d = new b16();
    public final uo3 a = new uo3((byte) 14);
    public final esf b = cqd.a;
    public final zu2 c = new zu2((byte) 1);

    public final Object a(s16 s16Var, String str) {
        byte b;
        s16Var.getClass();
        v9c v9cVar = new v9c(str);
        Object l = new ktf(this, xbd.c, v9cVar, s16Var.d()).l(s16Var);
        String str2 = (String) v9cVar.f;
        int i = v9cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                v9cVar.b = i2;
                b = jyd.a(charAt);
                break;
            }
            i = i2;
        }
        v9cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        v9c.m(v9cVar, "Expected EOF after parsing, but had " + str.charAt(v9cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(s16 s16Var, Object obj) {
        char[] cArr;
        Object removeLast;
        s16Var.getClass();
        dl1 dl1Var = new dl1((byte) 1);
        cl1 cl1Var = cl1.c;
        synchronized (cl1Var) {
            ct ctVar = cl1Var.a;
            cArr = null;
            if (ctVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = ctVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                cl1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        dl1Var.b = cArr;
        try {
            new f40(new r41(dl1Var, (byte) 3), this, xbd.c, new f40[xbd.n.h()]).j(s16Var, obj);
            return dl1Var.toString();
        } finally {
            dl1Var.b();
        }
    }
}
