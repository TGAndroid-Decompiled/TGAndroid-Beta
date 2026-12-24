package defpackage;
public final class ceb implements Runnable {
    public final byte a;
    public final deb b;

    public ceb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        deb debVar = this.b;
        switch (b) {
            case 0:
                debVar.b();
                return;
            default:
                debVar.b();
                return;
        }
    }
}
