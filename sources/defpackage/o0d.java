package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o0d implements qic {
    public final byte a;
    public final s0d b;

    public o0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                s0dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!s0dVar.isFinished && (l7Var = s0dVar.O) != null) {
                    if (user == null) {
                        ol.d3(new p0d(s0dVar, (byte) 1));
                        return;
                    }
                    ol.u1(l7Var);
                    s0dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
