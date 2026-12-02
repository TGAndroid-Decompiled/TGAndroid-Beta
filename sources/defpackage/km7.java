package defpackage;
public final class km7 implements Runnable {
    public final byte a;
    public final rm7 b;

    public km7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                rm7Var.dismiss();
                return;
            case 1:
                rm7Var.W0(true, false);
                return;
            default:
                rm7Var.W0(true, false);
                return;
        }
    }
}
