package defpackage;
public final class d2g implements yjf {
    public final byte a;
    public final j2g b;

    public d2g(j2g j2gVar, byte b) {
        this.a = b;
        this.b = j2gVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j2g j2gVar = this.b;
        switch (b) {
            case 0:
                j2gVar.o0((yjf) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    j41.b0(j2gVar).g0(str, false);
                    return;
                }
                c41 I = j41.b0(j2gVar).I(2131623990, rf6.M0(2131742595, null), rf6.M0(2131742593, null));
                I.j = 5000;
                I.j();
                j2gVar.a.j3.O(true);
                return;
            default:
                j2gVar.l0((Boolean) obj);
                return;
        }
    }
}
