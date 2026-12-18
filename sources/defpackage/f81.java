package defpackage;
public final class f81 extends na {
    public final x71 c;

    public f81(int i, x71 x71Var) {
        super(i, false);
        this.c = x71Var;
    }

    public final boolean equals(Object obj) {
        x71 x71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || f81.class != obj.getClass()) {
            return false;
        }
        f81 f81Var = (f81) obj;
        if (this.a != f81Var.a) {
            return false;
        }
        x71 x71Var2 = this.c;
        if (x71Var2 == null || (x71Var = f81Var.c) == null || x71Var2.a == x71Var.a) {
            return true;
        }
        return false;
    }
}
