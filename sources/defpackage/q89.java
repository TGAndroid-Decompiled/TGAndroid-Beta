package defpackage;
public final class q89 extends ja {
    public final o99 c;

    public q89(int i, o99 o99Var) {
        super(i, false);
        this.c = o99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q89.class == obj.getClass()) {
            q89 q89Var = (q89) obj;
            int i = this.a;
            int i2 = q89Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                o99 o99Var = this.c;
                if (o99Var != null && o99Var.equals(q89Var.c)) {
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
