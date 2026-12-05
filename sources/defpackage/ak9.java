package defpackage;
public final class ak9 implements Runnable {
    public final byte a;
    public final dk9 b;

    public ak9(dk9 dk9Var, byte b) {
        this.a = b;
        this.b = dk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                dk9Var.T0();
                return;
            default:
                dk9Var.Z1.O(true);
                pl.f3(new ak9(dk9Var, (byte) 0), 150L);
                return;
        }
    }
}
