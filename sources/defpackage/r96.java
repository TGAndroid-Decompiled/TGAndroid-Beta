package defpackage;
public final class r96 {
    public static final r96 d = new r96();
    public final b73 a = new b73((byte) 19);
    public final q6g b = q5e.a;
    public final fxd c = new fxd((byte) 27);

    public final Object a(ia6 ia6Var, String str) {
        byte b;
        ia6Var.getClass();
        dy6 dy6Var = new dy6(str);
        Object l = new u8g(this, ord.c, dy6Var, ia6Var.d()).l(ia6Var);
        String str2 = (String) dy6Var.f;
        int i = dy6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                dy6Var.b = i2;
                b = aee.a(charAt);
                break;
            }
            i = i2;
        }
        dy6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        dy6.m(dy6Var, "Expected EOF after parsing, but had " + str.charAt(dy6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(ia6 ia6Var, Object obj) {
        char[] cArr;
        Object removeLast;
        ia6Var.getClass();
        cn1 cn1Var = new cn1((byte) 1);
        bn1 bn1Var = bn1.c;
        synchronized (bn1Var) {
            lu luVar = bn1Var.a;
            cArr = null;
            if (luVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = luVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                bn1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        cn1Var.b = cArr;
        try {
            new u50(new n61(cn1Var, (byte) 3), this, ord.c, new u50[ord.n.c()]).j(ia6Var, obj);
            return cn1Var.toString();
        } finally {
            cn1Var.b();
        }
    }
}
