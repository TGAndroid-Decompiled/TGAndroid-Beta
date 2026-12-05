package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b2d implements fkc {
    public final byte a;
    public final f2d b;

    public b2d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override
    public final void a(Object obj) {
        m7 m7Var;
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!f2dVar.isFinished && (m7Var = f2dVar.O) != null) {
                    if (user == null) {
                        pl.e3(new c2d(f2dVar, (byte) 1));
                        return;
                    }
                    pl.v1(m7Var);
                    f2dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
