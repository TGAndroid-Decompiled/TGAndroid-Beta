package defpackage;
public final class h99 extends ka {
    public final ea9 c;

    public h99(int i, ea9 ea9Var) {
        super(i, false);
        this.c = ea9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h99.class == obj.getClass()) {
            h99 h99Var = (h99) obj;
            int i = this.a;
            int i2 = h99Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                ea9 ea9Var = this.c;
                if (ea9Var != null && ea9Var.equals(h99Var.c)) {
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
