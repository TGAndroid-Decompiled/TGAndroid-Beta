package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hd5 implements RequestDelegate {
    public final byte a;
    public final vwc b;

    public hd5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 3));
                return;
            default:
                cn.g3(new cy2(vwcVar, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
