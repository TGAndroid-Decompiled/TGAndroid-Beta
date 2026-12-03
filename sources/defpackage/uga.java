package defpackage;
public final class uga implements Runnable {
    public final byte a;
    public final fha b;

    public uga(fha fhaVar, byte b) {
        this.a = b;
        this.b = fhaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fha fhaVar = this.b;
        switch (b) {
            case 0:
                fhaVar.c0();
                return;
            case 1:
                k11.u(fhaVar.getParentActivity(), of6.M0(2131752111, null));
                return;
            default:
                fhaVar.c.g3.O(true);
                return;
        }
    }
}
