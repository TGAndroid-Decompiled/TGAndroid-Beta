package defpackage;
public final class km4 implements Runnable {
    public final byte a;
    public final pm4 b;
    public final lm9 c;

    public km4(pm4 pm4Var, lm9 lm9Var, byte b) {
        this.a = b;
        this.b = pm4Var;
        this.c = lm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lm9 lm9Var = this.c;
        pm4 pm4Var = this.b;
        pm4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new km4(pm4Var, lm9Var, (byte) 1), 320L);
                return;
            default:
                lm9Var.a(new dl3(pm4Var, (byte) 9));
                return;
        }
    }
}
