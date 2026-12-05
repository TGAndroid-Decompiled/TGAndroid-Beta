package defpackage;
public final class nf6 implements Runnable {
    public final byte a;
    public final yw5 b;
    public final wf6 c;

    public nf6(yw5 yw5Var, wf6 wf6Var, byte b) {
        this.a = b;
        this.b = yw5Var;
        this.c = wf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf6 wf6Var = this.c;
        yw5 yw5Var = this.b;
        switch (b) {
            case 0:
                yw5Var.run();
                wf6Var.a();
                return;
            default:
                yw5Var.run();
                wf6Var.a();
                return;
        }
    }
}
