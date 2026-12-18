package defpackage;
public final class r2a implements Runnable {
    public final byte a;
    public final t2a b;

    public r2a(t2a t2aVar, byte b) {
        this.a = b;
        this.b = t2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t2a t2aVar = this.b;
        switch (b) {
            case 0:
                t2aVar.g(false);
                return;
            default:
                v18.f(t2aVar.c).k(313, new Object[0]);
                return;
        }
    }
}
