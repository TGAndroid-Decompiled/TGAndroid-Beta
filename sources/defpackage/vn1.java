package defpackage;
public final class vn1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final a2a c;
    public final String d;

    public vn1(hw1 hw1Var, a2a a2aVar, String str, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = a2aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        a2a a2aVar = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131745993, null)).j();
                return;
            case 1:
                hw1Var.getClass();
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131742771, null)).j();
                return;
            case 2:
                a2aVar.dismiss();
                am.g("@".concat(str));
                m41.b0(hw1Var).i(jh6.M0(2131743239, null)).j();
                return;
            default:
                a2aVar.dismiss();
                am.g(str);
                m41.b0(hw1Var).i(jh6.M0(2131752528, null)).j();
                return;
        }
    }
}
