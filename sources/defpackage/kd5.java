package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kd5 implements RequestDelegate {
    public final byte a;
    public final dyc b;

    public kd5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 2));
                return;
            default:
                cn.g3(new ey2(dycVar, tLObject, tL_error, (byte) 3));
                return;
        }
    }
}
