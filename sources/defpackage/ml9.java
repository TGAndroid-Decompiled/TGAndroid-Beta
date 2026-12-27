package defpackage;
public final class ml9 extends na {
    public final jm9 c;

    public ml9(int i, jm9 jm9Var) {
        super(i, false);
        this.c = jm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ml9.class == obj.getClass()) {
            ml9 ml9Var = (ml9) obj;
            int i = this.a;
            int i2 = ml9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                jm9 jm9Var = this.c;
                if (jm9Var != null && jm9Var.equals(ml9Var.c)) {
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
