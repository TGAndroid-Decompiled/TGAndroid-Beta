package defpackage;
public final class uab implements ihe {
    public final byte a;
    public final geb b;

    public uab(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                return gebVar.j();
            default:
                if (!gebVar.L) {
                    return gebVar.U0();
                }
                return null;
        }
    }
}
