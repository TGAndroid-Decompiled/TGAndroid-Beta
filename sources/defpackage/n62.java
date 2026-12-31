package defpackage;
public final class n62 implements Runnable {
    public final byte a;
    public final i72 b;
    public final int c;

    public n62(i72 i72Var, int i, byte b) {
        this.a = b;
        this.b = i72Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.v0(i, null);
                return;
            case 1:
                i72Var.r0(i);
                return;
            default:
                i72Var.v0(i, null);
                return;
        }
    }
}
