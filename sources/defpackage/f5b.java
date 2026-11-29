package defpackage;
public final class f5b implements Runnable {
    public final byte a;
    public final g5b b;

    public f5b(g5b g5bVar, byte b) {
        this.a = b;
        this.b = g5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g5b g5bVar = this.b;
        switch (b) {
            case 0:
                g5bVar.b();
                return;
            default:
                g5bVar.b();
                return;
        }
    }
}
