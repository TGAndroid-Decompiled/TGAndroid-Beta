package defpackage;
public final class nx0 implements Runnable {
    public final byte a;
    public final uqa b;

    public nx0(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.a(true);
                return;
            case 1:
                uqaVar.a(true);
                return;
            case 2:
                if (!uqaVar.I && uqaVar.W) {
                    uqaVar.c();
                    return;
                }
                return;
            default:
                uqaVar.a(true);
                return;
        }
    }
}
