package defpackage;
public final class uz4 implements yu3 {
    public final byte a;
    public final xz4 b;

    public uz4(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.b(f / 1000.0f);
                return;
            default:
                xz4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
