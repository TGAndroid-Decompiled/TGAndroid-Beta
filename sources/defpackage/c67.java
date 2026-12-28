package defpackage;
public final class c67 implements nv2 {
    public final byte a;
    public final wq b;
    public final eh6 c;
    public final rz6 d;

    public c67(wq wqVar, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = wqVar;
        this.c = eh6Var;
        this.d = rz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        rz6 rz6Var = this.d;
        eh6 eh6Var = this.c;
        wq wqVar = this.b;
        e67 e67Var = (e67) obj;
        switch (b) {
            case 0:
                e67Var.u(wqVar.b, (a67) wqVar.c, eh6Var, rz6Var);
                return;
            default:
                e67Var.s(wqVar.b, (a67) wqVar.c, eh6Var, rz6Var);
                return;
        }
    }
}
