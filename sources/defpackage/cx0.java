package defpackage;
public final class cx0 implements Runnable {
    public final byte a;
    public final foa b;

    public cx0(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.a(true);
                return;
            case 1:
                foaVar.a(true);
                return;
            case 2:
                if (!foaVar.I && foaVar.U) {
                    foaVar.c();
                    return;
                }
                return;
            default:
                foaVar.a(true);
                return;
        }
    }
}
