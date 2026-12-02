package defpackage;
public final class oxa implements Runnable {
    public final byte a;
    public final q0b b;
    public final qz4 c;

    public oxa(q0b q0bVar, qz4 qz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = qz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (qz4Var != null) {
                    qz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                return;
            default:
                if (qz4Var != null) {
                    qz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                return;
        }
    }
}
