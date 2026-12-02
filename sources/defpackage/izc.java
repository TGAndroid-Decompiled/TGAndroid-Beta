package defpackage;
public final class izc implements qic {
    public final byte a;
    public final nzc b;

    public izc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.h0((qic) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    b41.b0(nzcVar).f0(str, false);
                    return;
                }
                t31 I = b41.b0(nzcVar).I(2131623990, pf6.M0(2131742825, null), pf6.M0(2131742823, null));
                I.j = 5000;
                I.j();
                nzcVar.a.g3.O(true);
                return;
            default:
                nzcVar.e0((Boolean) obj);
                return;
        }
    }
}
