package defpackage;
public final class i99 extends ka {
    public final fa9 c;

    public i99(int i, fa9 fa9Var) {
        super(i, false);
        this.c = fa9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i99.class == obj.getClass()) {
            i99 i99Var = (i99) obj;
            int i = this.a;
            int i2 = i99Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                fa9 fa9Var = this.c;
                if (fa9Var != null && fa9Var.equals(i99Var.c)) {
                    return true;
                }
                return false;
            } else if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
