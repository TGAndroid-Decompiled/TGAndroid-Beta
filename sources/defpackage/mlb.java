package defpackage;
public final class mlb implements loa, d94 {
    public final byte a;
    public final qlb b;

    public mlb(qlb qlbVar, byte b) {
        this.a = b;
        this.b = qlbVar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        qlb qlbVar = this.b;
        switch (b) {
            case 1:
                qlbVar.G0();
                return;
            case 2:
                qlbVar.G0();
                return;
            default:
                qlbVar.X.setAlpha(f);
                return;
        }
    }

    @Override
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int c() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
