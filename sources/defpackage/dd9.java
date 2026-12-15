package defpackage;
public final class dd9 extends na {
    public final ae9 c;

    public dd9(int i, ae9 ae9Var) {
        super(i, false);
        this.c = ae9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dd9.class == obj.getClass()) {
            dd9 dd9Var = (dd9) obj;
            int i = this.a;
            int i2 = dd9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                ae9 ae9Var = this.c;
                if (ae9Var != null && ae9Var.equals(dd9Var.c)) {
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
