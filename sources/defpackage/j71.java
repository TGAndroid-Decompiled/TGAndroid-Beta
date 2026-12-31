package defpackage;
public final class j71 extends na {
    public final c71 c;

    public j71(int i, c71 c71Var) {
        super(i, false);
        this.c = c71Var;
    }

    public final boolean equals(Object obj) {
        c71 c71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || j71.class != obj.getClass()) {
            return false;
        }
        j71 j71Var = (j71) obj;
        if (this.a != j71Var.a) {
            return false;
        }
        c71 c71Var2 = this.c;
        if (c71Var2 == null || (c71Var = j71Var.c) == null || c71Var2.a == c71Var.a) {
            return true;
        }
        return false;
    }
}
