package defpackage;
public final class c71 extends ka {
    public final u61 c;

    public c71(int i, u61 u61Var) {
        super(i, false);
        this.c = u61Var;
    }

    public final boolean equals(Object obj) {
        u61 u61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || c71.class != obj.getClass()) {
            return false;
        }
        c71 c71Var = (c71) obj;
        if (this.a != c71Var.a) {
            return false;
        }
        u61 u61Var2 = this.c;
        if (u61Var2 == null || (u61Var = c71Var.c) == null || u61Var2.a == u61Var.a) {
            return true;
        }
        return false;
    }
}
