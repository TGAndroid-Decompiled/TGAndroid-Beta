package defpackage;
public final class rd implements Runnable {
    public final byte a;
    public final sd b;

    public rd(sd sdVar, byte b) {
        this.a = b;
        this.b = sdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sd sdVar = this.b;
        switch (b) {
            case 0:
                sdVar.invalidateSelf();
                return;
            case 1:
            default:
                sdVar.a();
                return;
        }
    }
}
