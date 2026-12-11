package defpackage;
public final class h0d implements av3 {
    public final byte a;
    public final m0d b;

    public h0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        m0d m0dVar = this.b;
        switch (b) {
            case 0:
                m0dVar.c.setScaleX(f);
                m0dVar.c.setScaleY(f);
                return;
            default:
                m0dVar.Q = f2;
                return;
        }
    }
}
