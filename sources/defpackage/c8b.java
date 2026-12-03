package defpackage;
public final class c8b implements Runnable {
    public final byte a;
    public final d8b b;

    public c8b(d8b d8bVar, byte b) {
        this.a = b;
        this.b = d8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8b d8bVar = this.b;
        switch (b) {
            case 0:
                d8bVar.b();
                return;
            default:
                d8bVar.b();
                return;
        }
    }
}
