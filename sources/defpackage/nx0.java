package defpackage;
public final class nx0 implements Runnable {
    public final byte a;
    public final tqa b;

    public nx0(tqa tqaVar, byte b) {
        this.a = b;
        this.b = tqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tqa tqaVar = this.b;
        switch (b) {
            case 0:
                tqaVar.a(true);
                return;
            case 1:
                tqaVar.a(true);
                return;
            case 2:
                if (!tqaVar.I && tqaVar.W) {
                    tqaVar.c();
                    return;
                }
                return;
            default:
                tqaVar.a(true);
                return;
        }
    }
}
