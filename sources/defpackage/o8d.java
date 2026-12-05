package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o8d implements RequestDelegate {
    public final byte a;
    public final Object b;

    public o8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new n8d(tLObject, (s8d) obj, (byte) 1));
                return;
            default:
                pl.e3(new cv2((yjc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
