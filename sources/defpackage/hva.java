package defpackage;
public final class hva implements Runnable {
    public final byte a;
    public final zxa b;
    public final q05 c;

    public hva(zxa zxaVar, q05 q05Var, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = q05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (q05Var != null) {
                    q05Var.dismiss();
                    zxaVar.P0 = true;
                }
                zxaVar.dismiss();
                return;
            default:
                if (q05Var != null) {
                    q05Var.dismiss();
                    zxaVar.P0 = true;
                }
                zxaVar.dismiss();
                return;
        }
    }
}
