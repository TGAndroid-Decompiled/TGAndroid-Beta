package defpackage;
public final class l2b implements Runnable {
    public final byte a;
    public final v4b b;
    public final yv1 c;
    public final long d;

    public l2b(v4b v4bVar, yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = yv1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yv1 yv1Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                o41 I = v41.b0(yv1Var).I(2131624029, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar.r1(), gj3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                o41 I2 = v41.b0(yv1Var).I(2131624029, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar.r1(), gj3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
