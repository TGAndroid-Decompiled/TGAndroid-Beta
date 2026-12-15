package defpackage;
public final class e67 implements ew2 {
    public final byte a;
    public final kq b;
    public final eh6 c;
    public final rz6 d;

    public e67(kq kqVar, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = eh6Var;
        this.d = rz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        rz6 rz6Var = this.d;
        eh6 eh6Var = this.c;
        kq kqVar = this.b;
        g67 g67Var = (g67) obj;
        switch (b) {
            case 0:
                g67Var.u(kqVar.b, (c67) kqVar.c, eh6Var, rz6Var);
                return;
            default:
                g67Var.s(kqVar.b, (c67) kqVar.c, eh6Var, rz6Var);
                return;
        }
    }
}
