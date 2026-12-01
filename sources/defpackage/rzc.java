package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rzc implements shc {
    public final byte a;
    public final vzc b;

    public rzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.e0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!vzcVar.isFinished && (l7Var = vzcVar.O) != null) {
                    if (user == null) {
                        gl.d3(new szc(vzcVar, (byte) 1));
                        return;
                    }
                    gl.u1(l7Var);
                    vzcVar.l0(null, user);
                    return;
                }
                return;
        }
    }
}
