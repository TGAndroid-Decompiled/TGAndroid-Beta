package defpackage;
public final class mo0 implements Runnable {
    public final byte a;
    public final bp0 b;

    public mo0(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                bp0Var.a(null);
                return;
            default:
                bm.f3(new mo0(bp0Var, (byte) 0));
                return;
        }
    }
}
