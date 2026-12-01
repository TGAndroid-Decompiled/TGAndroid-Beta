package defpackage;
public final class rmb implements spa, z94 {
    public final byte a;
    public final vmb b;

    public rmb(vmb vmbVar, byte b) {
        this.a = b;
        this.b = vmbVar;
    }

    @Override
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        byte b = this.a;
        vmb vmbVar = this.b;
        switch (b) {
            case 1:
                vmbVar.G0();
                return;
            case 2:
                vmbVar.G0();
                return;
            default:
                vmbVar.X.setAlpha(f);
                return;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
