package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dfb implements RequestDelegate {
    public final byte a;
    public final zfb b;

    public dfb(zfb zfbVar, byte b) {
        this.a = b;
        this.b = zfbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 1));
                return;
            case 1:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 2));
                return;
            case 2:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 3));
                return;
            case 3:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 4));
                return;
            default:
                cn.g3(new eeb(zfbVar, tLObject, (byte) 0));
                return;
        }
    }
}
