package defpackage;
public final class m36 {
    public static final m36 d = new m36();
    public final bl2 a = new bl2((byte) 23);
    public final dm5 b = ffg.a;
    public final u6g c = new u6g((byte) 27);

    public final Object a(d46 d46Var, String str) {
        byte b;
        d46Var.getClass();
        gxe gxeVar = new gxe(str);
        Object l = new iii(this, d1g.c, gxeVar, d46Var.d()).l(d46Var);
        String str2 = (String) gxeVar.f;
        int i = gxeVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                gxeVar.b = i2;
                b = xng.a(charAt);
                break;
            }
            i = i2;
        }
        gxeVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        gxe.n(gxeVar, "Expected EOF after parsing, but had " + str.charAt(gxeVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(d46 d46Var, Object obj) {
        char[] cArr;
        Object removeLast;
        d46Var.getClass();
        ll1 ll1Var = new ll1((byte) 1);
        kl1 kl1Var = kl1.c;
        synchronized (kl1Var) {
            vt vtVar = kl1Var.a;
            cArr = null;
            if (vtVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = vtVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                kl1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        ll1Var.b = cArr;
        try {
            new d50(new e51(ll1Var, (byte) 4), this, d1g.c, new d50[d1g.n.c()]).j(d46Var, obj);
            return ll1Var.toString();
        } finally {
            ll1Var.b();
        }
    }
}
