package defpackage;
public final class j7b implements Runnable {
    public final byte a;
    public final k7b b;

    public j7b(k7b k7bVar, byte b) {
        this.a = b;
        this.b = k7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k7b k7bVar = this.b;
        switch (b) {
            case 0:
                k7bVar.b();
                return;
            default:
                k7bVar.b();
                return;
        }
    }
}
