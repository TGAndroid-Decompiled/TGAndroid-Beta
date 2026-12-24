package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v75 implements RequestDelegate {
    public final byte a;
    public final vpc b;

    public v75(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 2));
                return;
            default:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 3));
                return;
        }
    }
}
