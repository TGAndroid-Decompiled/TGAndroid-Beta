package defpackage;
public final class nz4 implements Runnable {
    public final byte a;
    public final pz4 b;

    public nz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                pz4Var.E();
                return;
            default:
                xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                xl3Var.E2 = new c64(pz4Var, "https://t.me/giftcode/" + pz4Var.h, (byte) 4);
                pz4Var.e.presentFragment(xl3Var);
                ((qz4) pz4Var).r.dismiss();
                return;
        }
    }
}
