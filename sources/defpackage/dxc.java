package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dxc implements gfc {
    public final byte a;
    public final hxc b;

    public dxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                hxcVar.d0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!hxcVar.isFinished && (l7Var = hxcVar.O) != null) {
                    if (user == null) {
                        gl.d3(new exc(hxcVar, (byte) 1));
                        return;
                    }
                    gl.u1(l7Var);
                    hxcVar.k0(null, user);
                    return;
                }
                return;
        }
    }
}
