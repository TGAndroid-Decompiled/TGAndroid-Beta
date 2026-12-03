package defpackage;
public final class oxa implements Runnable {
    public final byte a;
    public final q0b b;
    public final rz4 c;

    public oxa(q0b q0bVar, rz4 rz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = rz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz4 rz4Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (rz4Var != null) {
                    rz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                return;
            default:
                if (rz4Var != null) {
                    rz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                return;
        }
    }
}
