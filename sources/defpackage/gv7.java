package defpackage;
public final class gv7 implements Runnable {
    public final byte a;
    public final ov7 b;
    public final l4a c;
    public final String d;

    public gv7(ov7 ov7Var, l4a l4aVar, String str, byte b) {
        this.a = b;
        this.b = ov7Var;
        this.c = l4aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        l4a l4aVar = this.c;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
                l4aVar.dismiss();
                nm.g(str);
                ov7Var.c().i(fj6.M0(2131752496, null)).j();
                return;
            case 1:
                l4aVar.dismiss();
                nm.g(str);
                ov7Var.c().i(fj6.M0(2131745866, null)).j();
                return;
            case 2:
                l4aVar.dismiss();
                nm.g(str);
                ov7Var.c().i(fj6.M0(2131742610, null)).j();
                return;
            default:
                ov7Var.getClass();
                l4aVar.dismiss();
                nm.g("@".concat(str));
                ov7Var.c().i(fj6.M0(2131743080, null)).j();
                return;
        }
    }
}
