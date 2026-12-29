package defpackage;
public final class ee9 extends la {
    public final af9 c;

    public ee9(int i, af9 af9Var) {
        super(i, false);
        this.c = af9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ee9.class == obj.getClass()) {
            ee9 ee9Var = (ee9) obj;
            int i = this.a;
            int i2 = ee9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                af9 af9Var = this.c;
                if (af9Var != null && af9Var.equals(ee9Var.c)) {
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
