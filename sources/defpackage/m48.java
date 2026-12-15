package defpackage;
public final class m48 implements Runnable {
    public final byte a;
    public final rkb b;

    public m48(rkb rkbVar, byte b) {
        this.a = b;
        this.b = rkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rkb rkbVar = this.b;
        switch (b) {
            case 0:
                d58 d58Var = rkbVar.P1;
                if (d58Var != null) {
                    d58Var.D0();
                    return;
                }
                return;
            default:
                rkbVar.f2.q1.setVisibility(8);
                return;
        }
    }
}
