package defpackage;
public final class m89 extends ja {
    public final k99 c;

    public m89(int i, k99 k99Var) {
        super(i, false);
        this.c = k99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m89.class == obj.getClass()) {
            m89 m89Var = (m89) obj;
            int i = this.a;
            int i2 = m89Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                k99 k99Var = this.c;
                if (k99Var != null && k99Var.equals(m89Var.c)) {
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
