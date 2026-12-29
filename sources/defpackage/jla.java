package defpackage;
public final class jla implements Runnable {
    public final byte a;
    public final ula b;

    public jla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                ulaVar.k0();
                return;
            case 1:
                f21.u(ulaVar.getParentActivity(), fj6.M0(2131752077, null));
                return;
            default:
                ulaVar.c.j3.O(true);
                return;
        }
    }
}
