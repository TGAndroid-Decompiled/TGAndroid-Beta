package defpackage;
public final class f91 extends na {
    public final x81 c;

    public f91(int i, x81 x81Var) {
        super(i, false);
        this.c = x81Var;
    }

    public final boolean equals(Object obj) {
        x81 x81Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || f91.class != obj.getClass()) {
            return false;
        }
        f91 f91Var = (f91) obj;
        if (this.a != f91Var.a) {
            return false;
        }
        x81 x81Var2 = this.c;
        if (x81Var2 == null || (x81Var = f91Var.c) == null || x81Var2.a == x81Var.a) {
            return true;
        }
        return false;
    }
}
