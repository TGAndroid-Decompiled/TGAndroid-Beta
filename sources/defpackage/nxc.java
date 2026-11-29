package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nxc implements rfc {
    public final byte a;
    public final rxc b;

    public nxc(rxc rxcVar, byte b) {
        this.a = b;
        this.b = rxcVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                rxcVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!rxcVar.isFinished && (l7Var = rxcVar.O) != null) {
                    if (user == null) {
                        hm.c3(new oxc(rxcVar, (byte) 1));
                        return;
                    }
                    hm.t1(l7Var);
                    rxcVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
