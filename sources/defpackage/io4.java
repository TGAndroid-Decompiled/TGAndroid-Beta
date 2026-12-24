package defpackage;
public final class io4 implements Runnable {
    public final byte a;
    public final no4 b;
    public final gr9 c;

    public io4(no4 no4Var, gr9 gr9Var, byte b) {
        this.a = b;
        this.b = no4Var;
        this.c = gr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gr9 gr9Var = this.c;
        no4 no4Var = this.b;
        no4Var.getClass();
        switch (b) {
            case 0:
                bm.h3(new io4(no4Var, gr9Var, (byte) 1), 320L);
                return;
            default:
                gr9Var.a(new zh3(no4Var, (byte) 10));
                return;
        }
    }
}
