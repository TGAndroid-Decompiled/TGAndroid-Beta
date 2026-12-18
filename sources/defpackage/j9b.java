package defpackage;
public final class j9b implements Runnable {
    public final byte a;
    public final pcb b;
    public final e65 c;

    public j9b(pcb pcbVar, e65 e65Var, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = e65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e65 e65Var = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (e65Var != null) {
                    e65Var.dismiss();
                    pcbVar.P0 = true;
                }
                pcbVar.dismiss();
                return;
            default:
                if (e65Var != null) {
                    e65Var.dismiss();
                    pcbVar.P0 = true;
                }
                pcbVar.dismiss();
                return;
        }
    }
}
