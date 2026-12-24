package defpackage;
public final class td implements Runnable {
    public final byte a;
    public final ud b;

    public td(ud udVar, byte b) {
        this.a = b;
        this.b = udVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ud udVar = this.b;
        switch (b) {
            case 0:
                udVar.invalidateSelf();
                return;
            case 1:
            default:
                udVar.a();
                return;
        }
    }
}
