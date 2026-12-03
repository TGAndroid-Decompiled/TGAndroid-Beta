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
                    c41.b0(nzcVar).f0(str, false);
                    return;
                }
                u31 I = c41.b0(nzcVar).I(2131623990, qf6.M0(2131742822, null), qf6.M0(2131742820, null));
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
