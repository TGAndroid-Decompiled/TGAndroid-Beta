package defpackage;
public final class fta implements Runnable {
    public final byte a;
    public final rta b;

    public fta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                rtaVar.j0();
                return;
            case 1:
                k31.u(rtaVar.getParentActivity(), uo6.M0(2131752077, null));
                return;
            default:
                rtaVar.c.j3.O(true);
                return;
        }
    }
}
