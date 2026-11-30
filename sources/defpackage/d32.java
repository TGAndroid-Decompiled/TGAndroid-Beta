package defpackage;
public final class d32 implements Runnable {
    public final byte a;
    public final f32 b;

    public d32(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                if (f32Var.f != null) {
                    f32Var.w = mqb.k(new StringBuilder("+"), f32Var.f.phone, d98.f());
                    f32Var.s = f32Var.f;
                    gl.d3(new d32(f32Var, (byte) 1));
                    return;
                }
                return;
            default:
                f32Var.c.l(f32Var.w, false);
                return;
        }
    }
}
