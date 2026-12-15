package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gq6 implements RequestDelegate {
    public final byte a;
    public final vq6 b;

    public gq6(vq6 vq6Var, byte b) {
        this.a = b;
        this.b = vq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new no6(vq6Var, tL_error, (byte) 1));
                return;
            default:
                bm.f3(new fq6(vq6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
