package defpackage;
public final class fd8 implements Runnable {
    public final byte a;
    public final hd8 b;
    public final tz c;

    public fd8(hd8 hd8Var, tz tzVar, byte b) {
        this.a = b;
        this.b = hd8Var;
        this.c = tzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tz tzVar = this.c;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.p(tzVar, true);
                return;
            default:
                hd8Var.f.f(new fd8(hd8Var, tzVar, (byte) 0));
                return;
        }
    }
}
