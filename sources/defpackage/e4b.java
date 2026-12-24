package defpackage;
public final class e4b implements Runnable {
    public final byte a;
    public final o6b b;
    public final zv1 c;
    public final long d;

    public e4b(o6b o6bVar, zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = zv1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zv1 zv1Var = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                b41 I = j41.b0(zv1Var).I(2131624029, wi6.M0(2131749797, null), bm.W2(wi6.a0(null, null, 2131749798, o6bVar.r1(), qi3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                b41 I2 = j41.b0(zv1Var).I(2131624029, wi6.M0(2131749797, null), bm.W2(wi6.a0(null, null, 2131749798, o6bVar.r1(), qi3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}
