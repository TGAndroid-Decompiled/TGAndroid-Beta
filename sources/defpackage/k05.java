package defpackage;
public final class k05 implements Runnable {
    public final byte a;
    public final m05 b;

    public k05(m05 m05Var, byte b) {
        this.a = b;
        this.b = m05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                m05Var.E();
                return;
            default:
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new v64(m05Var, "https://t.me/giftcode/" + m05Var.h, (byte) 5);
                m05Var.e.presentFragment(om3Var);
                ((n05) m05Var).r.dismiss();
                return;
        }
    }
}
