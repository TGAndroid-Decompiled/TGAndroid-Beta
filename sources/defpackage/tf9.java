package defpackage;
public final class tf9 implements Runnable {
    public final byte a;
    public final wf9 b;

    public tf9(wf9 wf9Var, byte b) {
        this.a = b;
        this.b = wf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf9 wf9Var = this.b;
        switch (b) {
            case 0:
                wf9Var.Z0();
                return;
            default:
                wf9Var.d2.O(true);
                gl.e3(new tf9(wf9Var, (byte) 0), 150L);
                return;
        }
    }
}
