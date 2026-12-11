package defpackage;
public final class pi4 implements Runnable {
    public final byte a;
    public final si4 b;

    public pi4(si4 si4Var, byte b) {
        this.a = b;
        this.b = si4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si4 si4Var = this.b;
        switch (b) {
            case 0:
                si4Var.d();
                return;
            case 1:
                si4Var.a();
                return;
            default:
                si4Var.b(si4Var.E);
                return;
        }
    }
}
