package defpackage;
public final class q0b implements Runnable {
    public final byte a;
    public final d3b b;
    public final hw1 c;
    public final long d;

    public q0b(d3b d3bVar, hw1 hw1Var, long j, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = hw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        hw1 hw1Var = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(hw1Var).I(2131624029, jh6.M0(2131749838, null), am.V2(jh6.a0(null, null, 2131749839, d3bVar.o1(), fi3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                e41 I2 = m41.b0(hw1Var).I(2131624029, jh6.M0(2131749838, null), am.V2(jh6.a0(null, null, 2131749839, d3bVar.o1(), fi3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
