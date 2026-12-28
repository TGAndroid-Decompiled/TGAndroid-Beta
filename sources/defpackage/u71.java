package defpackage;
public final class u71 extends la {
    public final n71 c;

    public u71(int i, n71 n71Var) {
        super(i, false);
        this.c = n71Var;
    }

    public final boolean equals(Object obj) {
        n71 n71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || u71.class != obj.getClass()) {
            return false;
        }
        u71 u71Var = (u71) obj;
        if (this.a != u71Var.a) {
            return false;
        }
        n71 n71Var2 = this.c;
        if (n71Var2 == null || (n71Var = u71Var.c) == null || n71Var2.a == n71Var.a) {
            return true;
        }
        return false;
    }
}
