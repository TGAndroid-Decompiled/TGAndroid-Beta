package defpackage;
public final class k1d implements Runnable {
    public final byte a;
    public final t7b b;
    public final we3 c;

    public k1d(t7b t7bVar, we3 we3Var, byte b) {
        this.a = b;
        this.b = t7bVar;
        this.c = we3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                t7b t7bVar = this.b;
                we3 we3Var = this.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((m1d) t7bVar.c)).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1015, new hf3(U, we3Var, (byte) 28));
                return;
            default:
                t7b t7bVar2 = this.b;
                we3 we3Var2 = this.c;
                synchronized (we3Var2) {
                }
                String str2 = swc.a;
                yd4 yd4Var = ((sd4) ((m1d) t7bVar2.c)).a;
                lf3 lf3Var2 = yd4Var.s;
                pl R = lf3Var2.R((qc7) lf3Var2.d.e);
                lf3Var2.V(R, 1020, new uq2(R, we3Var2, (byte) 18));
                yd4Var.S = null;
                return;
        }
    }
}
