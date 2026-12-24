package defpackage;
public final class sl9 extends na {
    public final pm9 c;

    public sl9(int i, pm9 pm9Var) {
        super(i, false);
        this.c = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sl9.class == obj.getClass()) {
            sl9 sl9Var = (sl9) obj;
            int i = this.a;
            int i2 = sl9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                pm9 pm9Var = this.c;
                if (pm9Var != null && pm9Var.equals(sl9Var.c)) {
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
