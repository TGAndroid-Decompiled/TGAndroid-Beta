package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n4d implements qmc {
    public final byte a;
    public final r4d b;

    public n4d(r4d r4dVar, byte b) {
        this.a = b;
        this.b = r4dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        r4d r4dVar = this.b;
        switch (b) {
            case 0:
                r4dVar.g0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!r4dVar.isFinished && (n7Var = r4dVar.O) != null) {
                    if (user == null) {
                        bm.f3(new o4d(r4dVar, (byte) 1));
                        return;
                    }
                    bm.w1(n7Var);
                    r4dVar.n0(null, user);
                    return;
                }
                return;
        }
    }
}
