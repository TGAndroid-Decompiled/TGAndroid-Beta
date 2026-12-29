package defpackage;
public final class mkb implements Runnable {
    public final byte a;
    public final rlb b;

    public mkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.j0(false);
                rlbVar.i2 = null;
                return;
            case 1:
                rlbVar.j0(false);
                rlbVar.i2 = null;
                return;
            default:
                rlbVar.T();
                return;
        }
    }
}
