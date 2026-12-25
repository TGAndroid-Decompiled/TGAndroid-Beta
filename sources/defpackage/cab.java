package defpackage;
public final class cab implements uwc {
    public final byte a;
    public final ndb b;

    public cab(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                return ndbVar.j();
            default:
                if (!ndbVar.L) {
                    return ndbVar.U0();
                }
                return null;
        }
    }
}
