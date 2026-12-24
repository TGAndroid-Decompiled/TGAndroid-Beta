package defpackage;
public final class cbb implements cyc {
    public final byte a;
    public final meb b;

    public cbb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                return mebVar.j();
            default:
                if (!mebVar.L) {
                    return mebVar.U0();
                }
                return null;
        }
    }
}
