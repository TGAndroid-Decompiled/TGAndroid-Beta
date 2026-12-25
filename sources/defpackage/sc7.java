package defpackage;
public final class sc7 implements ly2 {
    public final byte a;
    public final lr b;
    public final on6 c;
    public final h67 d;

    public sc7(lr lrVar, on6 on6Var, h67 h67Var, byte b) {
        this.a = b;
        this.b = lrVar;
        this.c = on6Var;
        this.d = h67Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        h67 h67Var = this.d;
        on6 on6Var = this.c;
        lr lrVar = this.b;
        uc7 uc7Var = (uc7) obj;
        switch (b) {
            case 0:
                uc7Var.v(lrVar.b, (qc7) lrVar.c, on6Var, h67Var);
                return;
            default:
                uc7Var.t(lrVar.b, (qc7) lrVar.c, on6Var, h67Var);
                return;
        }
    }
}
