package defpackage;
public final class tlc {
    public static final tlc b;
    public static final String c;
    public final x06 a;

    static {
        zv4 zv4Var = x06.b;
        b = new tlc(zp9.e);
        String str = swc.a;
        c = "0";
    }

    public tlc(zp9 zp9Var) {
        this.a = x06.q(zp9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            x06 x06Var = this.a;
            if (i2 >= x06Var.size()) {
                return false;
            }
            slc slcVar = (slc) x06Var.get(i2);
            boolean[] zArr = slcVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (slcVar.b.c == i) {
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
        if (obj != null && tlc.class == obj.getClass()) {
            return this.a.equals(((tlc) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
