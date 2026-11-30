package defpackage;
public final class d61 extends ja {
    public final v51 c;

    public d61(int i, v51 v51Var) {
        super(i, false);
        this.c = v51Var;
    }

    public final boolean equals(Object obj) {
        v51 v51Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || d61.class != obj.getClass()) {
            return false;
        }
        d61 d61Var = (d61) obj;
        if (this.a != d61Var.a) {
            return false;
        }
        v51 v51Var2 = this.c;
        if (v51Var2 == null || (v51Var = d61Var.c) == null || v51Var2.a == v51Var.a) {
            return true;
        }
        return false;
    }
}
