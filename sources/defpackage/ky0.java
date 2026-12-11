package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final zta b;

    public ky0(zta ztaVar, byte b) {
        this.a = b;
        this.b = ztaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zta ztaVar = this.b;
        switch (b) {
            case 0:
                ztaVar.a(true);
                return;
            case 1:
                ztaVar.a(true);
                return;
            case 2:
                ztaVar.a(true);
                return;
            case 3:
                if (!ztaVar.I && ztaVar.W) {
                    ztaVar.c();
                    return;
                }
                return;
            default:
                ztaVar.a(true);
                return;
        }
    }
}
