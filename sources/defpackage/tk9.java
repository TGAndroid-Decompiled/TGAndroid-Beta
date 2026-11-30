package defpackage;
public final class tk9 implements Runnable {
    public final byte a;
    public final em9 b;
    public final int c;

    public tk9(em9 em9Var, int i, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.h4(i);
                return;
            case 1:
                em9Var.g4(i);
                return;
            case 2:
                em9Var.i4(i);
                return;
            default:
                em9Var.scrollBy(0, i);
                return;
        }
    }
}
