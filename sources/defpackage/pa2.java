package defpackage;
public final class pa2 implements Runnable {
    public final byte a;
    public final qa2 b;

    public pa2(qa2 qa2Var, byte b) {
        this.a = b;
        this.b = qa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qa2 qa2Var = this.b;
        switch (b) {
            case 0:
                qa2Var.y.d.Q = false;
                return;
            default:
                qa2Var.y.d.Q = false;
                return;
        }
    }
}
