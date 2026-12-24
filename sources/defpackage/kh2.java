package defpackage;
public final class kh2 implements Runnable {
    public final byte a;
    public final ji2 b;

    public kh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 0:
                ji2Var.v0();
                return;
            default:
                ji2Var.getMessagesController().g3(0, ji2Var.N, true);
                return;
        }
    }
}
