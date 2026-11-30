package defpackage;
public final class keb implements Runnable {
    public final byte a;
    public final qfb b;

    public keb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.j0(false);
                qfbVar.f2 = null;
                return;
            default:
                qfbVar.T();
                return;
        }
    }
}
