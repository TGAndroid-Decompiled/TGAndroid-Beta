package defpackage;
public final class pd implements Runnable {
    public final byte a;
    public final qd b;

    public pd(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                qdVar.invalidateSelf();
                return;
            case 1:
            default:
                qdVar.a();
                return;
        }
    }
}
