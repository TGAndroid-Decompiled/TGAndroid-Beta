package defpackage;
public final class sy0 implements Runnable {
    public final byte a;
    public final vta b;

    public sy0(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                vtaVar.a(true);
                return;
            case 1:
                vtaVar.a(true);
                return;
            case 2:
                vtaVar.a(true);
                return;
            case 3:
                if (!vtaVar.L && vtaVar.c0) {
                    vtaVar.e();
                    return;
                }
                return;
            default:
                vtaVar.a(true);
                return;
        }
    }
}
