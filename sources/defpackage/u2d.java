package defpackage;
public final class u2d implements Runnable {
    public final byte a;
    public final x2d b;

    public u2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                x2dVar.e0 = null;
                return;
            default:
                x2dVar.getClass();
                m41.b0(x2dVar).N(jh6.M0(2131745517, null), jh6.M0(2131751064, null)).j();
                return;
        }
    }
}
