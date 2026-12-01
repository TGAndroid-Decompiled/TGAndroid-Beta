package defpackage;
public final class jyc implements phc {
    public final byte a;
    public final oyc b;

    public jyc(oyc oycVar, byte b) {
        this.a = b;
        this.b = oycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oyc oycVar = this.b;
        switch (b) {
            case 0:
                oycVar.g0((phc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    p31.b0(oycVar).f0(str, false);
                    return;
                }
                h31 I = p31.b0(oycVar).I(2131623990, ue6.M0(2131742831, null), ue6.M0(2131742829, null));
                I.j = 5000;
                I.j();
                oycVar.a.g3.O(true);
                return;
            default:
                oycVar.d0((Boolean) obj);
                return;
        }
    }
}
