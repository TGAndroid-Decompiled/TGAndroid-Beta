package defpackage;
public final class l0f {
    public static final l0f b;
    public static final String c;
    public final fv5 a;

    static {
        yr4 yr4Var = fv5.b;
        b = new l0f(gj9.e);
        String str = lbf.a;
        c = "0";
    }

    public l0f(gj9 gj9Var) {
        this.a = fv5.q(gj9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            fv5 fv5Var = this.a;
            if (i2 >= fv5Var.size()) {
                return false;
            }
            k0f k0fVar = (k0f) fv5Var.get(i2);
            boolean[] zArr = k0fVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (k0fVar.b.c == i) {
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
        if (obj != null && l0f.class == obj.getClass()) {
            return this.a.equals(((l0f) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
