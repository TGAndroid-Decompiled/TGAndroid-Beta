package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hy0 implements RequestDelegate {
    public final byte a;
    public final iy0 b;

    public hy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ny0 ny0Var = iy0Var.d;
                if (tLObject instanceof jzc) {
                    gj7.w1(ny0Var.L).f4((jzc) tLObject, false);
                }
                nm.h3(new mx0(ny0Var, (byte) 16));
                return;
            default:
                nm.h3(new fx0(iy0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
