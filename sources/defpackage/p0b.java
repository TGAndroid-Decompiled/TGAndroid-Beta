package defpackage;
public final class p0b implements ka4, jna {
    public final byte a;
    public final n2b b;

    public p0b(n2b n2bVar, byte b) {
        this.a = b;
        this.b = n2bVar;
    }

    @Override
    public final void G0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        byte b = this.a;
        n2b n2bVar = this.b;
        switch (b) {
            case 0:
                n2bVar.A1();
                return;
            case 1:
                n2bVar.A1();
                return;
            default:
                n2bVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
