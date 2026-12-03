package defpackage;
public final class c8c {
    public static final c8c b;
    public static final String c;
    public final is5 a;

    static {
        gs5 gs5Var = is5.b;
        b = new c8c(se9.e);
        String str = gic.a;
        c = "0";
    }

    public c8c(se9 se9Var) {
        this.a = is5.q(se9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            is5 is5Var = this.a;
            if (i2 >= is5Var.size()) {
                return false;
            }
            b8c b8cVar = (b8c) is5Var.get(i2);
            boolean[] zArr = b8cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (b8cVar.b.c == i) {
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
        if (obj != null && c8c.class == obj.getClass()) {
            return this.a.equals(((c8c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
