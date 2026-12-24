package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i8d implements cqc {
    public final byte a;
    public final m8d b;

    public i8d(m8d m8dVar, byte b) {
        this.a = b;
        this.b = m8dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        m8d m8dVar = this.b;
        switch (b) {
            case 0:
                m8dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m8dVar.isFinished && (n7Var = m8dVar.O) != null) {
                    if (user == null) {
                        bm.g3(new j8d(m8dVar, (byte) 1));
                        return;
                    }
                    bm.x1(n7Var);
                    m8dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
