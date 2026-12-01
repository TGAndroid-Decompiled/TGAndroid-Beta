package defpackage;
public final class k7b implements Runnable {
    public final byte a;
    public final l7b b;

    public k7b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                l7bVar.b();
                return;
            default:
                l7bVar.b();
                return;
        }
    }
}
