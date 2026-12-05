package defpackage;
public final class qzc implements uu3 {
    public final byte a;
    public final vzc b;

    public qzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.c.setScaleX(f);
                vzcVar.c.setScaleY(f);
                return;
            default:
                vzcVar.Q = f2;
                return;
        }
    }
}
