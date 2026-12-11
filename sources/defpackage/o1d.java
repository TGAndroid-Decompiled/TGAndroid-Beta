package defpackage;
public final class o1d implements xkc {
    public final byte a;
    public final t1d b;

    public o1d(t1d t1dVar, byte b) {
        this.a = b;
        this.b = t1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                t1dVar.i0((xkc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(t1dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(t1dVar).I(2131623990, jh6.M0(2131742758, null), jh6.M0(2131742756, null));
                I.j = 5000;
                I.j();
                t1dVar.a.h3.O(true);
                return;
            default:
                t1dVar.f0((Boolean) obj);
                return;
        }
    }
}
