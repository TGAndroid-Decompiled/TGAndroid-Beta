package defpackage;
public final class dy4 implements Runnable {
    public final byte a;
    public final fy4 b;

    public dy4(fy4 fy4Var, byte b) {
        this.a = b;
        this.b = fy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fy4 fy4Var = this.b;
        switch (b) {
            case 0:
                fy4Var.E();
                return;
            default:
                yk3 yk3Var = new yk3(nf4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new c54(fy4Var, "https://t.me/giftcode/" + fy4Var.h, (byte) 4);
                fy4Var.e.presentFragment(yk3Var);
                ((gy4) fy4Var).r.dismiss();
                return;
        }
    }
}
