package defpackage;
public final class hz4 implements Runnable {
    public final byte a;
    public final jz4 b;

    public hz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.E();
                return;
            default:
                rl3 rl3Var = new rl3(tg4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new y54(jz4Var, "https://t.me/giftcode/" + jz4Var.h, (byte) 4);
                jz4Var.e.presentFragment(rl3Var);
                ((kz4) jz4Var).r.dismiss();
                return;
        }
    }
}
