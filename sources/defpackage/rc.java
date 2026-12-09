package defpackage;
public final class rc implements Runnable {
    public final byte a;
    public final sc b;

    public rc(sc scVar, byte b) {
        this.a = b;
        this.b = scVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sc scVar = this.b;
        switch (b) {
            case 0:
                scVar.invalidateSelf();
                return;
            case 1:
            default:
                scVar.a();
                return;
        }
    }
}
