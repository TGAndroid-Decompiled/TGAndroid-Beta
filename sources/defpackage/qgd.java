package defpackage;
public final class qgd implements kyc {
    public final byte a;
    public final wgd b;

    public qgd(wgd wgdVar, byte b) {
        this.a = b;
        this.b = wgdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wgd wgdVar = this.b;
        switch (b) {
            case 0:
                wgdVar.o0((kyc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    d61.b0(wgdVar).f0(str, false);
                    return;
                }
                w51 I = d61.b0(wgdVar).I(2131623990, xo6.M0(2131742629, null), xo6.M0(2131742627, null));
                I.j = 5000;
                I.j();
                wgdVar.a.j3.O(true);
                return;
            default:
                wgdVar.l0((Boolean) obj);
                return;
        }
    }
}
