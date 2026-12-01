package defpackage;
public final class ey4 implements Runnable {
    public final byte a;
    public final gy4 b;

    public ey4(gy4 gy4Var, byte b) {
        this.a = b;
        this.b = gy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gy4 gy4Var = this.b;
        switch (b) {
            case 0:
                gy4Var.E();
                return;
            default:
                yk3 yk3Var = new yk3(of4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new d54(gy4Var, "https://t.me/giftcode/" + gy4Var.h, (byte) 4);
                gy4Var.e.presentFragment(yk3Var);
                ((hy4) gy4Var).r.dismiss();
                return;
        }
    }
}
