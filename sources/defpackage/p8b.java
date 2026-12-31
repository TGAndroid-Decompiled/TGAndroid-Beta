package defpackage;
public final class p8b implements Runnable {
    public final byte a;
    public final s8b b;

    public p8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.e();
                return;
            default:
                s8bVar.b();
                return;
        }
    }
}
