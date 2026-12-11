package defpackage;
public final class pz4 implements Runnable {
    public final byte a;
    public final rz4 b;

    public pz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.E();
                return;
            default:
                am3 am3Var = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
                am3Var.E2 = new e64(rz4Var, "https://t.me/giftcode/" + rz4Var.h, (byte) 4);
                rz4Var.e.presentFragment(am3Var);
                ((sz4) rz4Var).r.dismiss();
                return;
        }
    }
}
