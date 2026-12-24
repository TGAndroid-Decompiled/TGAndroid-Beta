package defpackage;
public final class fua implements Runnable {
    public final byte a;
    public final rua b;

    public fua(rua ruaVar, byte b) {
        this.a = b;
        this.b = ruaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.j0();
                return;
            case 1:
                m31.u(ruaVar.getParentActivity(), xo6.M0(2131752077, null));
                return;
            default:
                ruaVar.c.j3.O(true);
                return;
        }
    }
}
