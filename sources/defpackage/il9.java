package defpackage;
public final class il9 implements Runnable {
    public final byte a;
    public final nl9 b;

    public il9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.U0();
                return;
            default:
                nl9Var.g2.O(true);
                nm.i3(new il9(nl9Var, (byte) 0), 150L);
                return;
        }
    }
}
