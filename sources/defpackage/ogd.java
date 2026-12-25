package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ogd implements cxc {
    public final byte a;
    public final tgd b;

    public ogd(tgd tgdVar, byte b) {
        this.a = b;
        this.b = tgdVar;
    }

    @Override
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        tgd tgdVar = this.b;
        switch (b) {
            case 0:
                tgdVar.m0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!tgdVar.isFinished && (n7Var = tgdVar.R) != null) {
                    if (user == null) {
                        cn.g3(new pgd(tgdVar, (byte) 1));
                        return;
                    }
                    cn.x1(n7Var);
                    tgdVar.t0(null, user);
                    return;
                }
                return;
        }
    }
}
