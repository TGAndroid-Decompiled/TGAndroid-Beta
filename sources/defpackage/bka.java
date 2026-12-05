package defpackage;
public final class bka implements Runnable {
    public final byte a;
    public final fla b;

    public bka(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                flaVar.r2 = true;
                st4 st4Var = flaVar.p2;
                st4Var.r.setText("");
                pl.G3(st4Var.r);
                return;
            default:
                cl6 cl6Var = new cl6((byte) 24);
                if (flaVar.d) {
                    st4 st4Var2 = flaVar.p2;
                    if (st4Var2 != null) {
                        pl.v1(st4Var2.r);
                    }
                    pl.f3(cl6Var, 300L);
                    return;
                }
                cl6Var.run();
                return;
        }
    }
}
