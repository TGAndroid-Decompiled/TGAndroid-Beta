package defpackage;
public final class ky7 implements Runnable {
    public final byte a;
    public final wdb b;

    public ky7(wdb wdbVar, byte b) {
        this.a = b;
        this.b = wdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                az7 az7Var = wdbVar.e2;
                if (az7Var != null) {
                    az7Var.J0();
                    return;
                }
                return;
            default:
                wdbVar.u2.q1.setVisibility(8);
                return;
        }
    }
}
