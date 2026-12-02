package defpackage;
public final class d8b implements Runnable {
    public final byte a;
    public final e8b b;

    public d8b(e8b e8bVar, byte b) {
        this.a = b;
        this.b = e8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e8b e8bVar = this.b;
        switch (b) {
            case 0:
                e8bVar.b();
                return;
            default:
                e8bVar.b();
                return;
        }
    }
}
