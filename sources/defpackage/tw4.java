package defpackage;
public final class tw4 implements at3 {
    public final byte a;
    public final ww4 b;

    public tw4(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.b(f / 1000.0f);
                return;
            default:
                ww4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
