package defpackage;
public final class l9b implements wd {
    public final byte a;
    public final pcb b;

    public l9b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.V1();
                return;
            case 1:
                vbd.W0(pcbVar.a, pcbVar.K0, pcbVar.getContext());
                return;
            default:
                pcbVar.V1();
                return;
        }
    }
}
