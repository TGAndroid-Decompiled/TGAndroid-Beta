package defpackage;
public final class ec9 extends na {
    public final bd9 c;

    public ec9(int i, bd9 bd9Var) {
        super(i, false);
        this.c = bd9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ec9.class == obj.getClass()) {
            ec9 ec9Var = (ec9) obj;
            int i = this.a;
            int i2 = ec9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                bd9 bd9Var = this.c;
                if (bd9Var != null && bd9Var.equals(ec9Var.c)) {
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
