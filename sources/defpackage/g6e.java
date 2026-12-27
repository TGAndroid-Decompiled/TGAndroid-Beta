package defpackage;
public final class g6e {
    public static final g6e b;
    public static final String c;
    public final t06 a;

    static {
        vv4 vv4Var = t06.b;
        b = new g6e(tq9.e);
        String str = ghe.a;
        c = "0";
    }

    public g6e(tq9 tq9Var) {
        this.a = t06.q(tq9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            t06 t06Var = this.a;
            if (i2 >= t06Var.size()) {
                return false;
            }
            f6e f6eVar = (f6e) t06Var.get(i2);
            boolean[] zArr = f6eVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (f6eVar.b.c == i) {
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
        if (obj != null && g6e.class == obj.getClass()) {
            return this.a.equals(((g6e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
