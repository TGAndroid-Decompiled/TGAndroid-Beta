package defpackage;
public final class a71 extends ka {
    public final s61 c;

    public a71(int i, s61 s61Var) {
        super(i, false);
        this.c = s61Var;
    }

    public final boolean equals(Object obj) {
        s61 s61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || a71.class != obj.getClass()) {
            return false;
        }
        a71 a71Var = (a71) obj;
        if (this.a != a71Var.a) {
            return false;
        }
        s61 s61Var2 = this.c;
        if (s61Var2 == null || (s61Var = a71Var.c) == null || s61Var2.a == s61Var.a) {
            return true;
        }
        return false;
    }
}
