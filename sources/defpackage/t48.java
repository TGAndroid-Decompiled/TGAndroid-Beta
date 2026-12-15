package defpackage;
public final class t48 implements Runnable {
    public final byte a;
    public final dlb b;

    public t48(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                j58 j58Var = dlbVar.P1;
                if (j58Var != null) {
                    j58Var.D0();
                    return;
                }
                return;
            default:
                dlbVar.f2.q1.setVisibility(8);
                return;
        }
    }
}
