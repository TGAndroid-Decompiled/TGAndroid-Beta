package defpackage;
public final class by0 implements Runnable {
    public final byte a;
    public final ooa b;

    public by0(ooa ooaVar, byte b) {
        this.a = b;
        this.b = ooaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ooa ooaVar = this.b;
        switch (b) {
            case 0:
                ooaVar.a(true);
                return;
            case 1:
                ooaVar.a(true);
                return;
            case 2:
                if (!ooaVar.I && ooaVar.U) {
                    ooaVar.c();
                    return;
                }
                return;
            default:
                ooaVar.a(true);
                return;
        }
    }
}
