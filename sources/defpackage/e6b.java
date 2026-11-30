package defpackage;
public final class e6b implements Runnable {
    public final byte a;
    public final f6b b;

    public e6b(f6b f6bVar, byte b) {
        this.a = b;
        this.b = f6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f6b f6bVar = this.b;
        switch (b) {
            case 0:
                f6bVar.b();
                return;
            default:
                f6bVar.b();
                return;
        }
    }
}
