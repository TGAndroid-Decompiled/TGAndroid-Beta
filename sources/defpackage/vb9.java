package defpackage;
public final class vb9 extends ma {
    public final sc9 c;

    public vb9(int i, sc9 sc9Var) {
        super(i, false);
        this.c = sc9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vb9.class == obj.getClass()) {
            vb9 vb9Var = (vb9) obj;
            int i = this.a;
            int i2 = vb9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                sc9 sc9Var = this.c;
                if (sc9Var != null && sc9Var.equals(vb9Var.c)) {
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
