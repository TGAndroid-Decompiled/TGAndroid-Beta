package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b5d implements cnc {
    public final byte a;
    public final f5d b;

    public b5d(f5d f5dVar, byte b) {
        this.a = b;
        this.b = f5dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        f5d f5dVar = this.b;
        switch (b) {
            case 0:
                f5dVar.g0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!f5dVar.isFinished && (n7Var = f5dVar.O) != null) {
                    if (user == null) {
                        bm.f3(new c5d(f5dVar, (byte) 1));
                        return;
                    }
                    bm.w1(n7Var);
                    f5dVar.n0(null, user);
                    return;
                }
                return;
        }
    }
}
