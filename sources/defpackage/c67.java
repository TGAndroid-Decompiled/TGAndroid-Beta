package defpackage;
public final class c67 implements ew2 {
    public final byte a;
    public final kq b;
    public final ch6 c;
    public final pz6 d;

    public c67(kq kqVar, ch6 ch6Var, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = ch6Var;
        this.d = pz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        pz6 pz6Var = this.d;
        ch6 ch6Var = this.c;
        kq kqVar = this.b;
        e67 e67Var = (e67) obj;
        switch (b) {
            case 0:
                e67Var.u(kqVar.b, (a67) kqVar.c, ch6Var, pz6Var);
                return;
            default:
                e67Var.s(kqVar.b, (a67) kqVar.c, ch6Var, pz6Var);
                return;
        }
    }
}
