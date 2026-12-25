package defpackage;
public final class d91 extends na {
    public final v81 c;

    public d91(int i, v81 v81Var) {
        super(i, false);
        this.c = v81Var;
    }

    public final boolean equals(Object obj) {
        v81 v81Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || d91.class != obj.getClass()) {
            return false;
        }
        d91 d91Var = (d91) obj;
        if (this.a != d91Var.a) {
            return false;
        }
        v81 v81Var2 = this.c;
        if (v81Var2 == null || (v81Var = d91Var.c) == null || v81Var2.a == v81Var.a) {
            return true;
        }
        return false;
    }
}
