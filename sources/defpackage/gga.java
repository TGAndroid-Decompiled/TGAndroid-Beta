package defpackage;
public final class gga implements Runnable {
    public final byte a;
    public final rga b;

    public gga(rga rgaVar, byte b) {
        this.a = b;
        this.b = rgaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.c0();
                return;
            case 1:
                y01.u(rgaVar.getParentActivity(), ue6.M0(2131752111, null));
                return;
            default:
                rgaVar.c.g3.O(true);
                return;
        }
    }
}
