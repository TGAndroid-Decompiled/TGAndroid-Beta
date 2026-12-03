package defpackage;
public final class oka implements Runnable {
    public final byte a;
    public final qka b;

    public oka(qka qkaVar, byte b) {
        this.a = b;
        this.b = qkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qka qkaVar = this.b;
        switch (b) {
            case 0:
                qkaVar.post(new oka(qkaVar, (byte) 1));
                return;
            default:
                qkaVar.c0.N0 = true;
                qkaVar.I.clear();
                qkaVar.J.clear();
                qkaVar.K.clear();
                qkaVar.invalidate();
                return;
        }
    }
}
