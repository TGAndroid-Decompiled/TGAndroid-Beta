package defpackage;
public final class e1d implements mkc {
    public final byte a;
    public final j1d b;

    public e1d(j1d j1dVar, byte b) {
        this.a = b;
        this.b = j1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j1d j1dVar = this.b;
        switch (b) {
            case 0:
                j1dVar.h0((mkc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    h41.b0(j1dVar).f0(str, false);
                    return;
                }
                z31 I = h41.b0(j1dVar).I(2131623990, fg6.M0(2131742781, null), fg6.M0(2131742779, null));
                I.j = 5000;
                I.j();
                j1dVar.a.h3.O(true);
                return;
            default:
                j1dVar.e0((Boolean) obj);
                return;
        }
    }
}
