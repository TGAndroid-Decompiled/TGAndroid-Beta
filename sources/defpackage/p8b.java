package defpackage;
public final class p8b implements Runnable {
    public final byte a;
    public final r8b b;

    public p8b(r8b r8bVar, byte b) {
        this.a = b;
        this.b = r8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r8b r8bVar = this.b;
        switch (b) {
            case 0:
                r8bVar.e();
                return;
            default:
                r8bVar.b();
                return;
        }
    }
}
