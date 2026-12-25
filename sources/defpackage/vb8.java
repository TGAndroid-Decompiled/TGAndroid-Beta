package defpackage;
public final class vb8 implements Runnable {
    public final byte a;
    public final ytb b;

    public vb8(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                nc8 nc8Var = ytbVar.U1;
                if (nc8Var != null) {
                    nc8Var.E0();
                    return;
                }
                return;
            default:
                ytbVar.k2.t1.setVisibility(8);
                return;
        }
    }
}
