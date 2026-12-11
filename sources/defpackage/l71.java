package defpackage;
public final class l71 extends ma {
    public final d71 c;

    public l71(int i, d71 d71Var) {
        super(i, false);
        this.c = d71Var;
    }

    public final boolean equals(Object obj) {
        d71 d71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || l71.class != obj.getClass()) {
            return false;
        }
        l71 l71Var = (l71) obj;
        if (this.a != l71Var.a) {
            return false;
        }
        d71 d71Var2 = this.c;
        if (d71Var2 == null || (d71Var = l71Var.c) == null || d71Var2.a == d71Var.a) {
            return true;
        }
        return false;
    }
}
