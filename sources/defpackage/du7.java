package defpackage;
public final class du7 implements Runnable {
    public final byte a;
    public final gu7 b;
    public final q2a c;
    public final String d;

    public du7(gu7 gu7Var, q2a q2aVar, String str, byte b) {
        this.a = b;
        this.b = gu7Var;
        this.c = q2aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        q2a q2aVar = this.c;
        gu7 gu7Var = this.b;
        switch (b) {
            case 0:
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(gu7Var.a).i(ki6.M0(2131742645, null)).j();
                return;
            case 1:
                gu7Var.getClass();
                q2aVar.dismiss();
                nm.g("@".concat(str));
                u41.b0(gu7Var.a).i(ki6.M0(2131743114, null)).j();
                return;
            case 2:
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(gu7Var.a).i(ki6.M0(2131752496, null)).j();
                return;
            default:
                q2aVar.dismiss();
                nm.g(str);
                u41.b0(gu7Var.a).i(ki6.M0(2131745899, null)).j();
                return;
        }
    }
}
