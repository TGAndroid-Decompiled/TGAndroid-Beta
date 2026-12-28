package defpackage;
public final class ixe {
    public static final ixe b;
    public static final String c;
    public final dv5 a;

    static {
        xr4 xr4Var = dv5.b;
        b = new ixe(oh9.e);
        String str = t7f.a;
        c = "0";
    }

    public ixe(oh9 oh9Var) {
        this.a = dv5.q(oh9Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            dv5 dv5Var = this.a;
            if (i2 >= dv5Var.size()) {
                return false;
            }
            hxe hxeVar = (hxe) dv5Var.get(i2);
            boolean[] zArr = hxeVar.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (zArr[i3]) {
                    if (hxeVar.b.c == i) {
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
        if (obj != null && ixe.class == obj.getClass()) {
            return this.a.equals(((ixe) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
