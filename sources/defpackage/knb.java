package defpackage;
public final class knb implements iqa, sa4 {
    public final byte a;
    public final onb b;

    public knb(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 1:
                onbVar.H0();
                return;
            case 2:
                onbVar.H0();
                return;
            default:
                onbVar.X.setAlpha(f);
                return;
        }
    }

    @Override
    public final void G(float f, int i) {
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
