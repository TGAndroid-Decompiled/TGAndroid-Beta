package defpackage;
public final class v38 implements Runnable {
    public final byte a;
    public final kjb b;

    public v38(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                m48 m48Var = kjbVar.O1;
                if (m48Var != null) {
                    m48Var.D0();
                    return;
                }
                return;
            default:
                kjbVar.e2.q1.setVisibility(8);
                return;
        }
    }
}
