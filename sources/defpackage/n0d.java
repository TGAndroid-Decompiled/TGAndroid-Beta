package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n0d implements pic {
    public final byte a;
    public final r0d b;

    public n0d(r0d r0dVar, byte b) {
        this.a = b;
        this.b = r0dVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        r0d r0dVar = this.b;
        switch (b) {
            case 0:
                r0dVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!r0dVar.isFinished && (l7Var = r0dVar.O) != null) {
                    if (user == null) {
                        ol.d3(new o0d(r0dVar, (byte) 1));
                        return;
                    }
                    ol.u1(l7Var);
                    r0dVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
