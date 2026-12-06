package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i2d implements mkc {
    public final byte a;
    public final m2d b;

    public i2d(m2d m2dVar, byte b) {
        this.a = b;
        this.b = m2dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m2d m2dVar = this.b;
        switch (b) {
            case 0:
                m2dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m2dVar.isFinished && (n7Var = m2dVar.O) != null) {
                    if (user == null) {
                        ul.e3(new j2d(m2dVar, (byte) 1));
                        return;
                    }
                    ul.v1(n7Var);
                    m2dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
