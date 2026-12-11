package defpackage;
public final class e26 {
    public static final e26 d = new e26();
    public final wo3 a = new wo3((byte) 14);
    public final psf b = oqd.a;
    public final no6 c = new no6((byte) 23);

    public final Object a(v26 v26Var, String str) {
        byte b;
        v26Var.getClass();
        jac jacVar = new jac(str);
        Object l = new vtf(this, icd.c, jacVar, v26Var.d()).l(v26Var);
        String str2 = (String) jacVar.f;
        int i = jacVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                jacVar.b = i2;
                b = vyd.a(charAt);
                break;
            }
            i = i2;
        }
        jacVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        jac.m(jacVar, "Expected EOF after parsing, but had " + str.charAt(jacVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(v26 v26Var, Object obj) {
        char[] cArr;
        Object removeLast;
        v26Var.getClass();
        fl1 fl1Var = new fl1((byte) 1);
        el1 el1Var = el1.c;
        synchronized (el1Var) {
            jt jtVar = el1Var.a;
            cArr = null;
            if (jtVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = jtVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                el1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        fl1Var.b = cArr;
        try {
            new k40(new w41(fl1Var, (byte) 3), this, icd.c, new k40[icd.n.h()]).j(v26Var, obj);
            return fl1Var.toString();
        } finally {
            fl1Var.b();
        }
    }
}
