package defpackage;
public final class m79 extends ka {
    public final k89 c;

    public m79(int i, k89 k89Var) {
        super(i, false);
        this.c = k89Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m79.class == obj.getClass()) {
            m79 m79Var = (m79) obj;
            int i = this.a;
            int i2 = m79Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                k89 k89Var = this.c;
                if (k89Var != null && k89Var.equals(m79Var.c)) {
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
