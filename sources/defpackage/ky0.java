package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final gua b;

    public ky0(gua guaVar, byte b) {
        this.a = b;
        this.b = guaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gua guaVar = this.b;
        switch (b) {
            case 0:
                guaVar.a(true);
                return;
            case 1:
                guaVar.a(true);
                return;
            case 2:
                guaVar.a(true);
                return;
            case 3:
                if (!guaVar.I && guaVar.W) {
                    guaVar.c();
                    return;
                }
                return;
            default:
                guaVar.a(true);
                return;
        }
    }
}
