package defpackage;
public final class i1b implements d94, loa {
    public final byte a;
    public final h3b b;

    public i1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.r1();
                return;
            case 1:
                h3bVar.r1();
                return;
            default:
                h3bVar.X.setAlpha(f);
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
