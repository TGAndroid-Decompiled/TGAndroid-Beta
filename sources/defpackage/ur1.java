package defpackage;
public final class ur1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final rx1 c;
    public final boolean d;

    public ur1(int i, rx1 rx1Var, boolean z) {
        this.b = i;
        this.c = rx1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        rx1 rx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                rx1Var.zd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    rx1Var.ua();
                    rx1Var.Tc();
                }
                rt2.f(x51.b0(rx1Var), b2, z);
                return;
        }
    }

    public ur1(rx1 rx1Var, boolean z, int i) {
        this.c = rx1Var;
        this.d = z;
        this.b = i;
    }
}
