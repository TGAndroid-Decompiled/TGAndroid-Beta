package defpackage;
public final class cnc {
    public static final cnc b;
    public static final String c;
    public final b16 a;

    static {
        bw4 bw4Var = b16.b;
        b = new cnc(zq9.e);
        String str = ayc.a;
        c = "0";
    }

    public cnc(zq9 zq9Var) {
        this.a = b16.q(zq9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            b16 b16Var = this.a;
            if (i2 >= b16Var.size()) {
                return false;
            }
            bnc bncVar = (bnc) b16Var.get(i2);
            boolean[] zArr = bncVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (bncVar.b.c == i) {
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
        if (obj != null && cnc.class == obj.getClass()) {
            return this.a.equals(((cnc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
