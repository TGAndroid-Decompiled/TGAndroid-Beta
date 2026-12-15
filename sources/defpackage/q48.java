package defpackage;
public final class q48 implements Runnable {
    public final byte a;
    public final ykb b;

    public q48(ykb ykbVar, byte b) {
        this.a = b;
        this.b = ykbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ykb ykbVar = this.b;
        switch (b) {
            case 0:
                g58 g58Var = ykbVar.P1;
                if (g58Var != null) {
                    g58Var.D0();
                    return;
                }
                return;
            default:
                ykbVar.f2.q1.setVisibility(8);
                return;
        }
    }
}
