package defpackage;
public final class ecc {
    public static final ecc b;
    public static final String c;
    public final wu5 a;

    static {
        uu5 uu5Var = wu5.b;
        b = new ecc(fi9.e);
        String str = gmc.a;
        c = "0";
    }

    public ecc(fi9 fi9Var) {
        this.a = wu5.q(fi9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            wu5 wu5Var = this.a;
            if (i2 >= wu5Var.size()) {
                return false;
            }
            dcc dccVar = (dcc) wu5Var.get(i2);
            boolean[] zArr = dccVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (dccVar.b.c == i) {
                        return true;
                    }
                } else {
                    i3++;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ecc.class == obj.getClass()) {
            return this.a.equals(((ecc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
