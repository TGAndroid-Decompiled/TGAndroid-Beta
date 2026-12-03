package defpackage;
public final class gz4 implements tu3 {
    public final byte a;
    public final jz4 b;

    public gz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.b(f / 1000.0f);
                return;
            default:
                jz4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
