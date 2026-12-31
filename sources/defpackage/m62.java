package defpackage;
public final class m62 implements yjf {
    public final byte a;
    public final i72 b;
    public final int c;

    public m62(i72 i72Var, int i, byte b) {
        this.a = b;
        this.b = i72Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.v0(i, (jm8) obj);
                return;
            default:
                i72Var.v0(i, new om8((String) obj));
                return;
        }
    }
}
