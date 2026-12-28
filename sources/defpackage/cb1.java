package defpackage;
public final class cb1 implements Runnable {
    public final byte a;
    public final eb1 b;

    public cb1(eb1 eb1Var, byte b) {
        this.a = b;
        this.b = eb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb1 eb1Var = this.b;
        switch (b) {
            case 0:
                eb1Var.x = false;
                eb1Var.c();
                return;
            default:
                eb1Var.a.setVisibility(4);
                return;
        }
    }
}
