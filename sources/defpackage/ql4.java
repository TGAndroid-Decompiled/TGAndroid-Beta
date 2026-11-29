package defpackage;
public final class ql4 implements Runnable {
    public final byte a;
    public final vl4 b;
    public final kk9 c;

    public ql4(vl4 vl4Var, kk9 kk9Var, byte b) {
        this.a = b;
        this.b = vl4Var;
        this.c = kk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.c;
        vl4 vl4Var = this.b;
        vl4Var.getClass();
        switch (b) {
            case 0:
                hm.d3(new ql4(vl4Var, kk9Var, (byte) 1), 320L);
                return;
            default:
                kk9Var.a(new gl3(vl4Var, (byte) 9));
                return;
        }
    }
}
