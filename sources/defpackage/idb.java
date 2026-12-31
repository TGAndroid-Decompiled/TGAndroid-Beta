package defpackage;
public final class idb implements Runnable {
    public final byte a;
    public final neb b;

    public idb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.j0(false);
                nebVar.i2 = null;
                return;
            default:
                nebVar.T();
                return;
        }
    }
}
