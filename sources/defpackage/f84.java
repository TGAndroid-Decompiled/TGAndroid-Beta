package defpackage;
public final class f84 implements d79 {
    public final byte a;
    public final zd3 b;

    public f84(zd3 zd3Var, byte b) {
        this.a = b;
        this.b = zd3Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                return new e84((f79) zd3Var.b);
            default:
                en4 en4Var = (en4) zd3Var.b;
                en4Var.getClass();
                vja vjaVar = vja.a;
                return vja.a(en4Var);
        }
    }
}
