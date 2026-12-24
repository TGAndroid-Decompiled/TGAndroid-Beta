package defpackage;
public final class e6c implements Runnable {
    public final byte a;
    public final m6c b;

    public e6c(m6c m6cVar, byte b) {
        this.a = b;
        this.b = m6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m6c m6cVar = this.b;
        switch (b) {
            case 0:
                m6cVar.b(false);
                return;
            case 1:
                m6cVar.c();
                return;
            default:
                m6cVar.b(false);
                return;
        }
    }
}
