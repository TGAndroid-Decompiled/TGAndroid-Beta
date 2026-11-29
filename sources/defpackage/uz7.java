package defpackage;
public final class uz7 implements Runnable {
    public final byte a;
    public final wz7 b;
    public final ry c;

    public uz7(wz7 wz7Var, ry ryVar, byte b) {
        this.a = b;
        this.b = wz7Var;
        this.c = ryVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ry ryVar = this.c;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.p(ryVar, true);
                return;
            default:
                wz7Var.f.f(new uz7(wz7Var, ryVar, (byte) 0));
                return;
        }
    }
}
