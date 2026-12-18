package defpackage;
public final class h9b implements qvc {
    public final byte a;
    public final pcb b;

    public h9b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (!pcbVar.L) {
                    az0 az0Var = pcbVar.c;
                    w41.a(az0Var, new vab(pcbVar, az0Var));
                    return new d51(az0Var, pcbVar.K0);
                }
                return null;
            default:
                return pcbVar.j();
        }
    }
}
