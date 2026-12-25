package defpackage;
public final class g3a implements Runnable {
    public final byte a;
    public final i3a b;

    public g3a(i3a i3aVar, byte b) {
        this.a = b;
        this.b = i3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i3a i3aVar = this.b;
        switch (b) {
            case 0:
                i3aVar.g(false);
                return;
            default:
                v28.f(i3aVar.c).k(317, new Object[0]);
                return;
        }
    }
}
