package defpackage;
public final class myc implements shc {
    public final byte a;
    public final ryc b;

    public myc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                rycVar.g0((shc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    p31.b0(rycVar).f0(str, false);
                    return;
                }
                h31 I = p31.b0(rycVar).I(2131623990, ve6.M0(2131742831, null), ve6.M0(2131742829, null));
                I.j = 5000;
                I.j();
                rycVar.a.g3.O(true);
                return;
            default:
                rycVar.d0((Boolean) obj);
                return;
        }
    }
}
