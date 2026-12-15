package defpackage;
public final class h05 implements Runnable {
    public final byte a;
    public final j05 b;

    public h05(j05 j05Var, byte b) {
        this.a = b;
        this.b = j05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j05 j05Var = this.b;
        switch (b) {
            case 0:
                j05Var.E();
                return;
            default:
                om3 om3Var = new om3(io4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new u64(j05Var, "https://t.me/giftcode/" + j05Var.h, (byte) 5);
                j05Var.e.presentFragment(om3Var);
                ((k05) j05Var).r.dismiss();
                return;
        }
    }
}
