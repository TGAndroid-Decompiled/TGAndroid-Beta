package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jfd implements yvc {
    public final byte a;
    public final nfd b;

    public jfd(nfd nfdVar, byte b) {
        this.a = b;
        this.b = nfdVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        nfd nfdVar = this.b;
        switch (b) {
            case 0:
                nfdVar.m0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!nfdVar.isFinished && (n7Var = nfdVar.R) != null) {
                    if (user == null) {
                        cm.f3(new kfd(nfdVar, (byte) 1));
                        return;
                    }
                    cm.w1(n7Var);
                    nfdVar.t0(null, user);
                    return;
                }
                return;
        }
    }
}
