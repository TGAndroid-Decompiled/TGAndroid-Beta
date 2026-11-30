package defpackage;
public final class g69 extends ja {
    public final e79 c;

    public g69(int i, e79 e79Var) {
        super(i, false);
        this.c = e79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g69.class == obj.getClass()) {
            g69 g69Var = (g69) obj;
            int i = this.a;
            int i2 = g69Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                e79 e79Var = this.c;
                if (e79Var != null && e79Var.equals(g69Var.c)) {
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
