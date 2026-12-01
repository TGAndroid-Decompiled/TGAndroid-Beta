package defpackage;
public final class fga implements Runnable {
    public final byte a;
    public final qga b;

    public fga(qga qgaVar, byte b) {
        this.a = b;
        this.b = qgaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.b0();
                return;
            case 1:
                y01.u(qgaVar.getParentActivity(), ve6.M0(2131752111, null));
                return;
            default:
                qgaVar.c.g3.O(true);
                return;
        }
    }
}
