package defpackage;
public final class i9b implements yvc {
    public final byte a;
    public final pcb b;
    public final e65 c;

    public i9b(pcb pcbVar, e65 e65Var, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = e65Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e65 e65Var = this.c;
        pcb pcbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                pcbVar.e2.setLoading(bool.booleanValue());
                if (e65Var != null) {
                    e65Var.y0(bool.booleanValue());
                    return;
                }
                return;
            default:
                pcbVar.e2.setLoading(bool.booleanValue());
                if (e65Var != null) {
                    e65Var.y0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
