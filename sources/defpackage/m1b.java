package defpackage;
public final class m1b implements mbf {
    public final byte a;
    public final v4b b;

    public m1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                return v4bVar.i();
            default:
                if (!v4bVar.L) {
                    return v4bVar.U0();
                }
                return null;
        }
    }
}
