package defpackage;
public final class sza implements v7f {
    public final byte a;
    public final c3b b;

    public sza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                return c3bVar.i();
            default:
                if (!c3bVar.L) {
                    return c3bVar.U0();
                }
                return null;
        }
    }
}
