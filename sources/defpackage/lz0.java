package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lz0 implements RequestDelegate {
    public final byte a;
    public final mz0 b;

    public lz0(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                rz0 rz0Var = mz0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    cq7.w1(rz0Var.L).e4((TLRPC.TL_updates) tLObject, false);
                }
                cn.g3(new qy0(rz0Var, (byte) 16));
                return;
            default:
                cn.g3(new jy0(mz0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
