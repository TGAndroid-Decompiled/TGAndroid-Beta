package defpackage;
public final class f05 implements Runnable {
    public final byte a;
    public final h05 b;

    public f05(h05 h05Var, byte b) {
        this.a = b;
        this.b = h05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h05 h05Var = this.b;
        switch (b) {
            case 0:
                h05Var.E();
                return;
            default:
                nm3 nm3Var = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                nm3Var.E2 = new s64(h05Var, "https://t.me/giftcode/" + h05Var.h, (byte) 5);
                h05Var.e.presentFragment(nm3Var);
                ((i05) h05Var).r.dismiss();
                return;
        }
    }
}
