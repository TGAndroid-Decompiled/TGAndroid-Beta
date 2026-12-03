package defpackage;
public final class hzc implements pic {
    public final byte a;
    public final mzc b;

    public hzc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                mzcVar.h0((pic) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    b41.b0(mzcVar).f0(str, false);
                    return;
                }
                t31 I = b41.b0(mzcVar).I(2131623990, of6.M0(2131742825, null), of6.M0(2131742823, null));
                I.j = 5000;
                I.j();
                mzcVar.a.g3.O(true);
                return;
            default:
                mzcVar.e0((Boolean) obj);
                return;
        }
    }
}
