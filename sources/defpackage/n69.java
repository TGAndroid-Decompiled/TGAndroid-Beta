package defpackage;
public final class n69 extends ka {
    public final l79 c;

    public n69(int i, l79 l79Var) {
        super(i, false);
        this.c = l79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n69.class == obj.getClass()) {
            n69 n69Var = (n69) obj;
            int i = this.a;
            int i2 = n69Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                l79 l79Var = this.c;
                if (l79Var != null && l79Var.equals(n69Var.c)) {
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
