package defpackage;
public final class io4 implements Runnable {
    public final byte a;
    public final rvb b;

    public io4(rvb rvbVar, byte b) {
        this.a = b;
        this.b = rvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rvb rvbVar = this.b;
        switch (b) {
            case 0:
                yt7.e().k(276, rvbVar, Boolean.TRUE, null, -1);
                return;
            default:
                rvbVar.r();
                return;
        }
    }
}
