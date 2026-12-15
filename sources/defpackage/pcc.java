package defpackage;
public final class pcc {
    public static final pcc b;
    public static final String c;
    public final bv5 a;

    static {
        zu5 zu5Var = bv5.b;
        b = new pcc(li9.e);
        String str = smc.a;
        c = "0";
    }

    public pcc(li9 li9Var) {
        this.a = bv5.q(li9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            bv5 bv5Var = this.a;
            if (i2 >= bv5Var.size()) {
                return false;
            }
            occ occVar = (occ) bv5Var.get(i2);
            boolean[] zArr = occVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (occVar.b.c == i) {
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
        if (obj != null && pcc.class == obj.getClass()) {
            return this.a.equals(((pcc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
