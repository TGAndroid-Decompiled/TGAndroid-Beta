package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t2d implements xkc {
    public final byte a;
    public final x2d b;

    public t2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                x2dVar.g0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!x2dVar.isFinished && (n7Var = x2dVar.O) != null) {
                    if (user == null) {
                        am.f3(new u2d(x2dVar, (byte) 1));
                        return;
                    }
                    am.w1(n7Var);
                    x2dVar.n0(null, user);
                    return;
                }
                return;
        }
    }
}
