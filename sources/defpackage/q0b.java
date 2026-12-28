package defpackage;
public final class q0b implements Runnable {
    public final byte a;
    public final c3b b;
    public final yv1 c;
    public final long d;

    public q0b(c3b c3bVar, yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = yv1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yv1 yv1Var = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                n41 I = u41.b0(yv1Var).I(2131624029, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar.r1(), fj3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                n41 I2 = u41.b0(yv1Var).I(2131624029, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar.r1(), fj3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
