package defpackage;
public final class cq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final kg9 c;

    public cq9(gr9 gr9Var, kg9 kg9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = kg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg9 kg9Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.setItemAnimator(kg9Var);
                return;
            case 1:
                gr9Var.setItemAnimator(kg9Var);
                return;
            default:
                gr9Var.setItemAnimator(kg9Var);
                return;
        }
    }
}
