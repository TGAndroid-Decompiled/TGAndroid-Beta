package defpackage;
public final class d62 implements Runnable {
    public final byte a;
    public final l62 b;
    public final kp5 c;

    public d62(l62 l62Var, kp5 kp5Var, byte b) {
        this.a = b;
        this.b = l62Var;
        this.c = kp5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp5 kp5Var = this.c;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ao2) kp5Var).y();
                } catch (Exception unused) {
                }
                bm.f3(new d62(l62Var, kp5Var, (byte) 1));
                return;
            default:
                l62Var.i0(kp5Var);
                return;
        }
    }
}
