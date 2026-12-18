package defpackage;
public final class b08 implements Runnable {
    public final byte a;
    public final e08 b;
    public final cba c;
    public final String d;

    public b08(e08 e08Var, cba cbaVar, String str, byte b) {
        this.a = b;
        this.b = e08Var;
        this.c = cbaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cba cbaVar = this.c;
        e08 e08Var = this.b;
        switch (b) {
            case 0:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131742718, null)).j();
                return;
            case 1:
                e08Var.getClass();
                cbaVar.dismiss();
                cm.g("@".concat(str));
                d51.b0(e08Var.a).i(on6.M0(2131743187, null)).j();
                return;
            case 2:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131752528, null)).j();
                return;
            default:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131745941, null)).j();
                return;
        }
    }
}
