package defpackage;
public final class tn1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final o1a c;
    public final String d;

    public tn1(gw1 gw1Var, o1a o1aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = o1aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        o1a o1aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131746010, null)).j();
                return;
            case 1:
                gw1Var.getClass();
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131742794, null)).j();
                return;
            case 2:
                o1aVar.dismiss();
                ul.g("@".concat(str));
                h41.b0(gw1Var).i(fg6.M0(2131743262, null)).j();
                return;
            default:
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131752527, null)).j();
                return;
        }
    }
}
