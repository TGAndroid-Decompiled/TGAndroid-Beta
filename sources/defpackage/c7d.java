package defpackage;
public final class c7d implements cqc {
    public final byte a;
    public final h7d b;

    public c7d(h7d h7dVar, byte b) {
        this.a = b;
        this.b = h7dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                h7dVar.h0((cqc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    j41.b0(h7dVar).f0(str, false);
                    return;
                }
                b41 I = j41.b0(h7dVar).I(2131623990, wi6.M0(2131742660, null), wi6.M0(2131742658, null));
                I.j = 5000;
                I.j();
                h7dVar.a.g3.O(true);
                return;
            default:
                h7dVar.e0((Boolean) obj);
                return;
        }
    }
}
