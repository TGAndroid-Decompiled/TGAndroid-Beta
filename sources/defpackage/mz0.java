package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mz0 implements RequestDelegate {
    public final byte a;
    public final nz0 b;

    public mz0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                sz0 sz0Var = nz0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    pq7.v1(sz0Var.L).d4((TLRPC.TL_updates) tLObject, false);
                }
                cn.g3(new ry0(sz0Var, (byte) 16));
                return;
            default:
                cn.g3(new ky0(nz0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
