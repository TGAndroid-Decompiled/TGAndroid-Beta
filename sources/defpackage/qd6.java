package defpackage;
public final class qd6 implements Runnable {
    public final byte a;
    public final rd6 b;
    public final vd6 c;

    public qd6(rd6 rd6Var, vd6 vd6Var, byte b) {
        this.a = b;
        this.b = rd6Var;
        this.c = vd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vd6 vd6Var = this.c;
        rd6 rd6Var = this.b;
        switch (b) {
            case 0:
                rd6Var.l(vd6Var, false);
                return;
            default:
                rd6Var.l(vd6Var, false);
                return;
        }
    }
}
