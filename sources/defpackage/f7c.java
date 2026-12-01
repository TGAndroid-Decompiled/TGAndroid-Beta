package defpackage;
public final class f7c {
    public static final f7c b;
    public static final String c;
    public final or5 a;

    static {
        mr5 mr5Var = or5.b;
        b = new f7c(zd9.e);
        String str = ghc.a;
        c = "0";
    }

    public f7c(zd9 zd9Var) {
        this.a = or5.q(zd9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            or5 or5Var = this.a;
            if (i2 >= or5Var.size()) {
                return false;
            }
            e7c e7cVar = (e7c) or5Var.get(i2);
            boolean[] zArr = e7cVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (e7cVar.b.c == i) {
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
        if (obj != null && f7c.class == obj.getClass()) {
            return this.a.equals(((f7c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
