package defpackage;
public final class ad9 extends na {
    public final xd9 c;

    public ad9(int i, xd9 xd9Var) {
        super(i, false);
        this.c = xd9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ad9.class == obj.getClass()) {
            ad9 ad9Var = (ad9) obj;
            int i = this.a;
            int i2 = ad9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                xd9 xd9Var = this.c;
                if (xd9Var != null && xd9Var.equals(ad9Var.c)) {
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
