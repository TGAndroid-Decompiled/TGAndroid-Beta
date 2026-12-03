package defpackage;
public final class qe7 implements Runnable {
    public final byte a;
    public final mv2 b;
    public final int c;

    public qe7(mv2 mv2Var, int i, byte b) {
        this.a = b;
        this.b = mv2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mv2 mv2Var = this.b;
        switch (b) {
            case 0:
                mv2Var.accept(Integer.valueOf(i));
                return;
            default:
                mv2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
