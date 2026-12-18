package defpackage;
public final class po1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final cba c;
    public final String d;

    public po1(zw1 zw1Var, cba cbaVar, String str, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = cbaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cba cbaVar = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(zw1Var).i(on6.M0(2131745941, null)).j();
                return;
            case 1:
                zw1Var.getClass();
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(zw1Var).i(on6.M0(2131742718, null)).j();
                return;
            case 2:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(zw1Var).i(on6.M0(2131752528, null)).j();
                return;
            default:
                cbaVar.dismiss();
                cm.g("@".concat(str));
                d51.b0(zw1Var).i(on6.M0(2131743187, null)).j();
                return;
        }
    }
}
