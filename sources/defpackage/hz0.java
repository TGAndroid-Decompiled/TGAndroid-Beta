package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hz0 implements RequestDelegate {
    public final byte a;
    public final iz0 b;

    public hz0(iz0 iz0Var, byte b) {
        this.a = b;
        this.b = iz0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iz0 iz0Var = this.b;
        switch (b) {
            case 0:
                nz0 nz0Var = iz0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    kq7.w1(nz0Var.L).f4((TLRPC.TL_updates) tLObject, false);
                }
                an.h3(new my0(nz0Var, (byte) 16));
                return;
            default:
                an.h3(new fy0(iz0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
