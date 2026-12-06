package defpackage;
public final class l47 implements ov2 {
    public final byte a;
    public final cq b;
    public final ze6 c;
    public final xx6 d;

    public l47(cq cqVar, ze6 ze6Var, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = cqVar;
        this.c = ze6Var;
        this.d = xx6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        xx6 xx6Var = this.d;
        ze6 ze6Var = this.c;
        cq cqVar = this.b;
        n47 n47Var = (n47) obj;
        switch (b) {
            case 0:
                n47Var.u(cqVar.b, (j47) cqVar.c, ze6Var, xx6Var);
                return;
            default:
                n47Var.s(cqVar.b, (j47) cqVar.c, ze6Var, xx6Var);
                return;
        }
    }
}
