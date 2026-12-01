package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sn0 implements RequestDelegate {
    public final byte a;
    public final vhc b;
    public final vhc c;

    public sn0(vhc vhcVar, vhc vhcVar2, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = vhcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new gv6(tL_error, this.b, this.c));
                return;
            default:
                gl.d3(new yc7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
