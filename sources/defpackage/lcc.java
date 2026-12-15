package defpackage;
public final class lcc {
    public static final lcc b;
    public static final String c;
    public final yu5 a;

    static {
        wu5 wu5Var = yu5.b;
        b = new lcc(ii9.e);
        String str = nmc.a;
        c = "0";
    }

    public lcc(ii9 ii9Var) {
        this.a = yu5.q(ii9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            yu5 yu5Var = this.a;
            if (i2 >= yu5Var.size()) {
                return false;
            }
            kcc kccVar = (kcc) yu5Var.get(i2);
            boolean[] zArr = kccVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (kccVar.b.c == i) {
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
        if (obj != null && lcc.class == obj.getClass()) {
            return this.a.equals(((lcc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
