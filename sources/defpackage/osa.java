package defpackage;
public final class osa implements Runnable {
    public final byte a;
    public final ata b;

    public osa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                ataVar.j0();
                return;
            case 1:
                l21.u(ataVar.getParentActivity(), on6.M0(2131752113, null));
                return;
            default:
                ataVar.c.k3.O(true);
                return;
        }
    }
}
