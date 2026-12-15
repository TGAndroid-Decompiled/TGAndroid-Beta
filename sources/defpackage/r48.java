package defpackage;
public final class r48 implements Runnable {
    public final byte a;
    public final blb b;

    public r48(blb blbVar, byte b) {
        this.a = b;
        this.b = blbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        blb blbVar = this.b;
        switch (b) {
            case 0:
                h58 h58Var = blbVar.P1;
                if (h58Var != null) {
                    h58Var.D0();
                    return;
                }
                return;
            default:
                blbVar.f2.q1.setVisibility(8);
                return;
        }
    }
}
