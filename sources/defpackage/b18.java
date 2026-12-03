package defpackage;
public final class b18 implements Runnable {
    public final byte a;
    public final sgb b;

    public b18(sgb sgbVar, byte b) {
        this.a = b;
        this.b = sgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sgb sgbVar = this.b;
        switch (b) {
            case 0:
                r18 r18Var = sgbVar.i2;
                if (r18Var != null) {
                    r18Var.D0();
                    return;
                }
                return;
            default:
                sgbVar.y2.q1.setVisibility(8);
                return;
        }
    }
}
