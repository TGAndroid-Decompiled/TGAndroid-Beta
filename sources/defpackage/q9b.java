package defpackage;
public final class q9b implements Runnable {
    public final byte a;
    public final r9b b;

    public q9b(r9b r9bVar, byte b) {
        this.a = b;
        this.b = r9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r9b r9bVar = this.b;
        switch (b) {
            case 0:
                r9bVar.b();
                return;
            default:
                r9bVar.b();
                return;
        }
    }
}
