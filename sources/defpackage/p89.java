package defpackage;
public final class p89 extends ja {
    public final m99 c;

    public p89(int i, m99 m99Var) {
        super(i, false);
        this.c = m99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p89.class == obj.getClass()) {
            p89 p89Var = (p89) obj;
            int i = this.a;
            int i2 = p89Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                m99 m99Var = this.c;
                if (m99Var != null && m99Var.equals(p89Var.c)) {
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
