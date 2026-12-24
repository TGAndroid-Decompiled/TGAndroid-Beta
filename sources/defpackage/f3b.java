package defpackage;
public final class f3b implements upc {
    public final byte a;
    public final o6b b;

    public f3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                return o6bVar.j();
            default:
                if (!o6bVar.I) {
                    return o6bVar.U0();
                }
                return null;
        }
    }
}
