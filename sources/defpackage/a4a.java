package defpackage;
public final class a4a implements Runnable {
    public final byte a;
    public final c4a b;

    public a4a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                c4aVar.g(false);
                return;
            default:
                e38.f(c4aVar.c).k(317, new Object[0]);
                return;
        }
    }
}
