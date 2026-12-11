package defpackage;
public final class qab implements Runnable {
    public final byte a;
    public final rab b;

    public qab(rab rabVar, byte b) {
        this.a = b;
        this.b = rabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rab rabVar = this.b;
        switch (b) {
            case 0:
                rabVar.b();
                return;
            default:
                rabVar.b();
                return;
        }
    }
}
