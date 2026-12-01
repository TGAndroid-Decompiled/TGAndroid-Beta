package defpackage;
public final class nx0 implements Runnable {
    public final byte a;
    public final qqa b;

    public nx0(qqa qqaVar, byte b) {
        this.a = b;
        this.b = qqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qqa qqaVar = this.b;
        switch (b) {
            case 0:
                qqaVar.a(true);
                return;
            case 1:
                qqaVar.a(true);
                return;
            case 2:
                if (!qqaVar.I && qqaVar.W) {
                    qqaVar.c();
                    return;
                }
                return;
            default:
                qqaVar.a(true);
                return;
        }
    }
}
