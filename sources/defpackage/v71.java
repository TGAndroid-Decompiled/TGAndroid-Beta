package defpackage;
public final class v71 extends la {
    public final o71 c;

    public v71(int i, o71 o71Var) {
        super(i, false);
        this.c = o71Var;
    }

    public final boolean equals(Object obj) {
        o71 o71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || v71.class != obj.getClass()) {
            return false;
        }
        v71 v71Var = (v71) obj;
        if (this.a != v71Var.a) {
            return false;
        }
        o71 o71Var2 = this.c;
        if (o71Var2 == null || (o71Var = v71Var.c) == null || o71Var2.a == o71Var.a) {
            return true;
        }
        return false;
    }
}
