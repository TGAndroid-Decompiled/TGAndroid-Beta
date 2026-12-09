package defpackage;
public final class rz4 implements Runnable {
    public final byte a;
    public final tz4 b;

    public rz4(tz4 tz4Var, byte b) {
        this.a = b;
        this.b = tz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tz4 tz4Var = this.b;
        switch (b) {
            case 0:
                tz4Var.E();
                return;
            default:
                bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                bm3Var.E2 = new g64(tz4Var, "https://t.me/giftcode/" + tz4Var.h, (byte) 4);
                tz4Var.e.presentFragment(bm3Var);
                ((uz4) tz4Var).r.dismiss();
                return;
        }
    }
}
