package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cjd implements RequestDelegate {
    public final byte a;
    public final Object b;

    public cjd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm.f3(new mad((djd) obj, tLObject, (byte) 22));
                return;
            default:
                cm.f3(new uld(tLObject, (zld) obj, (byte) 3));
                return;
        }
    }
}
