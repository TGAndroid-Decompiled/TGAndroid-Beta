package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g1f implements qhe {
    public final byte a;
    public final k1f b;

    public g1f(k1f k1fVar, byte b) {
        this.a = b;
        this.b = k1fVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        k1f k1fVar = this.b;
        switch (b) {
            case 0:
                k1fVar.n0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!k1fVar.isFinished && (n7Var = k1fVar.R) != null) {
                    if (user == null) {
                        an.h3(new h1f(k1fVar, (byte) 1));
                        return;
                    }
                    an.x1(n7Var);
                    k1fVar.u0(null, user);
                    return;
                }
                return;
        }
    }
}
