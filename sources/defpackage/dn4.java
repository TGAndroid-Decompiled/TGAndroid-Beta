package defpackage;
public final class dn4 implements Runnable {
    public final byte a;
    public final ysb b;

    public dn4(ysb ysbVar, byte b) {
        this.a = b;
        this.b = ysbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.b;
        switch (b) {
            case 0:
                kr7.e().k(274, ysbVar, Boolean.TRUE, null, -1);
                return;
            default:
                ysbVar.r();
                return;
        }
    }
}
