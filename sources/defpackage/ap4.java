package defpackage;
public final class ap4 implements Runnable {
    public final byte a;
    public final uxb b;

    public ap4(uxb uxbVar, byte b) {
        this.a = b;
        this.b = uxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uxb uxbVar = this.b;
        switch (b) {
            case 0:
                ov7.e().k(276, uxbVar, Boolean.TRUE, null, -1);
                return;
            default:
                uxbVar.r();
                return;
        }
    }
}
