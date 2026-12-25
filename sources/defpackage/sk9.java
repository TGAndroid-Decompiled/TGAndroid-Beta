package defpackage;
public final class sk9 extends na {
    public final pl9 c;

    public sk9(int i, pl9 pl9Var) {
        super(i, false);
        this.c = pl9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sk9.class == obj.getClass()) {
            sk9 sk9Var = (sk9) obj;
            int i = this.a;
            int i2 = sk9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                pl9 pl9Var = this.c;
                if (pl9Var != null && pl9Var.equals(sk9Var.c)) {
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
