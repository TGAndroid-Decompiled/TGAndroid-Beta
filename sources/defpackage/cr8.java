package defpackage;
public final class cr8 implements Runnable {
    public final byte a;
    public final er8 b;

    public cr8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
                jl3Var.H2 = new ga8(er8Var, "https://t.me/giftcode/" + er8Var.L2, (byte) 14);
                er8Var.q1.presentFragment(jl3Var);
                er8Var.dismiss();
                return;
            default:
                sq8 sq8Var = new sq8(er8Var.q1, zhf.w0, null, null, null, er8Var.K0);
                sq8Var.D2 = true;
                sq8Var.E2 = true;
                sq8Var.W1 = true;
                er8Var.q1.showDialog(sq8Var);
                return;
        }
    }
}
