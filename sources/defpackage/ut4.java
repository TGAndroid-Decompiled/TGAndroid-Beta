package defpackage;
public final class ut4 implements Runnable {
    public final byte a;
    public final nrd b;

    public ut4(nrd nrdVar, byte b) {
        this.a = b;
        this.b = nrdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nrd nrdVar = this.b;
        switch (b) {
            case 0:
                e38.e().k(280, nrdVar, Boolean.TRUE, null, -1);
                return;
            default:
                nrdVar.r();
                return;
        }
    }
}
