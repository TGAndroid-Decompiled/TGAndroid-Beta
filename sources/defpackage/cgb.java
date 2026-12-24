package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cgb implements RequestDelegate {
    public final byte a;
    public final ygb b;

    public cgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 1));
                return;
            case 1:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 2));
                return;
            case 2:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 3));
                return;
            case 3:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 4));
                return;
            default:
                cn.g3(new dfb(ygbVar, tLObject, (byte) 0));
                return;
        }
    }
}
