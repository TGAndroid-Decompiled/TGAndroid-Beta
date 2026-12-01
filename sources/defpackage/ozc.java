package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ozc implements phc {
    public final byte a;
    public final szc b;

    public ozc(szc szcVar, byte b) {
        this.a = b;
        this.b = szcVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        szc szcVar = this.b;
        switch (b) {
            case 0:
                szcVar.e0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!szcVar.isFinished && (l7Var = szcVar.O) != null) {
                    if (user == null) {
                        gl.d3(new pzc(szcVar, (byte) 1));
                        return;
                    }
                    gl.u1(l7Var);
                    szcVar.l0(null, user);
                    return;
                }
                return;
        }
    }
}
