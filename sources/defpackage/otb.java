package defpackage;
public final class otb implements Runnable {
    public final byte a;
    public final uub b;

    public otb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.j0(false);
                uubVar.i2 = null;
                return;
            case 1:
                uubVar.j0(false);
                uubVar.i2 = null;
                return;
            default:
                uubVar.T();
                return;
        }
    }
}
