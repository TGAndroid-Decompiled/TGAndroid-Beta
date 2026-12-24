package defpackage;
public final class h4a implements Runnable {
    public final byte a;
    public final j4a b;

    public h4a(j4a j4aVar, byte b) {
        this.a = b;
        this.b = j4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j4a j4aVar = this.b;
        switch (b) {
            case 0:
                j4aVar.g(false);
                return;
            default:
                j38.f(j4aVar.c).k(317, new Object[0]);
                return;
        }
    }
}
