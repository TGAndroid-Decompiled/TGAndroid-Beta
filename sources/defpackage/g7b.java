package defpackage;
public final class g7b implements Runnable {
    public final byte a;
    public final h7b b;

    public g7b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                h7bVar.b();
                return;
            default:
                h7bVar.b();
                return;
        }
    }
}
