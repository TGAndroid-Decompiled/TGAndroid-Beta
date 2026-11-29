package defpackage;
public final class hd implements Runnable {
    public final byte a;
    public final id b;

    public hd(id idVar, byte b) {
        this.a = b;
        this.b = idVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id idVar = this.b;
        switch (b) {
            case 0:
                idVar.invalidateSelf();
                return;
            case 1:
            default:
                idVar.a();
                return;
        }
    }
}
