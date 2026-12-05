package defpackage;
public final class oua implements Runnable {
    public final byte a;
    public final qua b;

    public oua(qua quaVar, byte b) {
        this.a = b;
        this.b = quaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qua quaVar = this.b;
        switch (b) {
            case 0:
                quaVar.W0 = false;
                if (!quaVar.Z0 && quaVar.X0) {
                    quaVar.y(true);
                    return;
                }
                return;
            case 1:
                quaVar.W0 = false;
                return;
            case 2:
                quaVar.Z0 = false;
                if (!quaVar.W0 && quaVar.X0) {
                    quaVar.y(true);
                    return;
                }
                return;
            default:
                quaVar.Z0 = false;
                return;
        }
    }
}
