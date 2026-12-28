package defpackage;
public final class mc9 extends la {
    public final id9 c;

    public mc9(int i, id9 id9Var) {
        super(i, false);
        this.c = id9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mc9.class == obj.getClass()) {
            mc9 mc9Var = (mc9) obj;
            int i = this.a;
            int i2 = mc9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                id9 id9Var = this.c;
                if (id9Var != null && id9Var.equals(mc9Var.c)) {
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
