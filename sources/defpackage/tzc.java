package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tzc implements vhc {
    public final byte a;
    public final xzc b;

    public tzc(xzc xzcVar, byte b) {
        this.a = b;
        this.b = xzcVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        xzc xzcVar = this.b;
        switch (b) {
            case 0:
                xzcVar.f0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!xzcVar.isFinished && (l7Var = xzcVar.O) != null) {
                    if (user == null) {
                        gl.d3(new uzc(xzcVar, (byte) 1));
                        return;
                    }
                    gl.u1(l7Var);
                    xzcVar.m0(null, user);
                    return;
                }
                return;
        }
    }
}
