package defpackage;
public final class t37 implements kv2 {
    public final byte a;
    public final wp b;
    public final ie6 c;
    public final fx6 d;

    public t37(wp wpVar, ie6 ie6Var, fx6 fx6Var, byte b) {
        this.a = b;
        this.b = wpVar;
        this.c = ie6Var;
        this.d = fx6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        fx6 fx6Var = this.d;
        ie6 ie6Var = this.c;
        wp wpVar = this.b;
        v37 v37Var = (v37) obj;
        switch (b) {
            case 0:
                v37Var.u(wpVar.b, (r37) wpVar.c, ie6Var, fx6Var);
                return;
            default:
                v37Var.s(wpVar.b, (r37) wpVar.c, ie6Var, fx6Var);
                return;
        }
    }
}
