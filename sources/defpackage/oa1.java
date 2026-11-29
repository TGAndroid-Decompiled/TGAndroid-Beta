package defpackage;
public final class oa1 implements Runnable {
    public final byte a;
    public final qa1 b;

    public oa1(qa1 qa1Var, byte b) {
        this.a = b;
        this.b = qa1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qa1 qa1Var = this.b;
        switch (b) {
            case 0:
                qa1Var.x = false;
                qa1Var.c();
                return;
            default:
                qa1Var.a.setVisibility(4);
                return;
        }
    }
}
