package defpackage;
public final class j3g implements yjf {
    public final byte a;
    public final m3g b;

    public j3g(m3g m3gVar, byte b) {
        this.a = b;
        this.b = m3gVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m3g m3gVar = this.b;
        switch (b) {
            case 0:
                m3gVar.m0((String) obj);
                return;
            default:
                s8d s8dVar = (s8d) obj;
                if (!m3gVar.isFinished && (n7Var = m3gVar.R) != null) {
                    if (s8dVar == null) {
                        pm.h3(new k3g(m3gVar, (byte) 1));
                        return;
                    }
                    pm.x1(n7Var);
                    m3gVar.t0(s8dVar, null);
                    return;
                }
                return;
        }
    }
}
