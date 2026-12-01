package defpackage;
public final class i7c {
    public static final i7c b;
    public static final String c;
    public final pr5 a;

    static {
        nr5 nr5Var = pr5.b;
        b = new i7c(ce9.e);
        String str = jhc.a;
        c = "0";
    }

    public i7c(ce9 ce9Var) {
        this.a = pr5.q(ce9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            pr5 pr5Var = this.a;
            if (i2 >= pr5Var.size()) {
                return false;
            }
            h7c h7cVar = (h7c) pr5Var.get(i2);
            boolean[] zArr = h7cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (h7cVar.b.c == i) {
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
        if (obj != null && i7c.class == obj.getClass()) {
            return this.a.equals(((i7c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
