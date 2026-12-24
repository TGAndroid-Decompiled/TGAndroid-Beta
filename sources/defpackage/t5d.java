package defpackage;
public final class t5d implements sv3 {
    public final byte a;
    public final y5d b;

    public t5d(y5d y5dVar, byte b) {
        this.a = b;
        this.b = y5dVar;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        y5d y5dVar = this.b;
        switch (b) {
            case 0:
                y5dVar.c.setScaleX(f);
                y5dVar.c.setScaleY(f);
                return;
            default:
                y5dVar.Q = f2;
                return;
        }
    }
}
