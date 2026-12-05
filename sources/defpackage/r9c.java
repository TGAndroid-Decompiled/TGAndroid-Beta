package defpackage;
public final class r9c {
    public static final r9c b;
    public static final String c;
    public final rs5 a;

    static {
        ps5 ps5Var = rs5.b;
        b = new r9c(yf9.e);
        String str = wjc.a;
        c = "0";
    }

    public r9c(yf9 yf9Var) {
        this.a = rs5.q(yf9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            rs5 rs5Var = this.a;
            if (i2 >= rs5Var.size()) {
                return false;
            }
            q9c q9cVar = (q9c) rs5Var.get(i2);
            boolean[] zArr = q9cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (q9cVar.b.c == i) {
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
        if (obj != null && r9c.class == obj.getClass()) {
            return this.a.equals(((r9c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
