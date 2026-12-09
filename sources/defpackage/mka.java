package defpackage;
public final class mka implements Runnable {
    public final byte a;
    public final nka b;

    public mka(nka nkaVar, byte b) {
        this.a = b;
        this.b = nkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nka nkaVar = this.b;
        switch (b) {
            case 0:
                if (nkaVar.x) {
                    nkaVar.d();
                    return;
                }
                return;
            default:
                nkaVar.invalidateSelf();
                return;
        }
    }
}
