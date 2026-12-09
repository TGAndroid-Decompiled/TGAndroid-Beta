package defpackage;
public final class b9a implements Runnable {
    public final byte a;
    public final c9a b;

    public b9a(c9a c9aVar, byte b) {
        this.a = b;
        this.b = c9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c9a c9aVar = this.b;
        switch (b) {
            case 0:
                c9aVar.dismiss();
                return;
            default:
                c9aVar.b();
                return;
        }
    }
}
