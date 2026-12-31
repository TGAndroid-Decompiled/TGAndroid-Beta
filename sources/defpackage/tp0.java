package defpackage;
public final class tp0 implements yjf {
    public final byte a;
    public final zp0 b;

    public tp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                zp0Var.Y = (vh1) obj;
                return;
            default:
                pm.h3(new e20(zp0Var, (osd) obj, (byte) 17));
                return;
        }
    }
}
