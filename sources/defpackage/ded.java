package defpackage;
public final class ded implements yvc {
    public final byte a;
    public final jed b;

    public ded(jed jedVar, byte b) {
        this.a = b;
        this.b = jedVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jed jedVar = this.b;
        switch (b) {
            case 0:
                jedVar.o0((yvc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    d51.b0(jedVar).f0(str, false);
                    return;
                }
                w41 I = d51.b0(jedVar).I(2131623990, on6.M0(2131742705, null), on6.M0(2131742703, null));
                I.j = 5000;
                I.j();
                jedVar.a.k3.O(true);
                return;
            default:
                jedVar.l0((Boolean) obj);
                return;
        }
    }
}
