package defpackage;
public final class dr2 extends fr2 {
    public final byte f;
    public final hr2 h;

    public dr2(hr2 hr2Var, byte b) {
        super(hr2Var);
        this.f = b;
        this.h = hr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        hr2 hr2Var = this.h;
        switch (b) {
            case 0:
                return hr2Var.g(i);
            case 1:
                return new gr2(hr2Var, i);
            default:
                return hr2Var.l(i);
        }
    }
}
