package defpackage;
public final class ln4 implements Runnable {
    public final byte a;
    public final zue b;

    public ln4(zue zueVar, byte b) {
        this.a = b;
        this.b = zueVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zue zueVar = this.b;
        switch (b) {
            case 0:
                ws7.e().k(280, zueVar, Boolean.TRUE, null, -1);
                return;
            default:
                zueVar.r();
                return;
        }
    }
}
