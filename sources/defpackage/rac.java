package defpackage;
public final class rac {
    public static final rac b;
    public static final String c;
    public final cu5 a;

    static {
        au5 au5Var = cu5.b;
        b = new rac(mh9.e);
        String str = wkc.a;
        c = "0";
    }

    public rac(mh9 mh9Var) {
        this.a = cu5.q(mh9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            cu5 cu5Var = this.a;
            if (i2 >= cu5Var.size()) {
                return false;
            }
            qac qacVar = (qac) cu5Var.get(i2);
            boolean[] zArr = qacVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (qacVar.b.c == i) {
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
        if (obj != null && rac.class == obj.getClass()) {
            return this.a.equals(((rac) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
