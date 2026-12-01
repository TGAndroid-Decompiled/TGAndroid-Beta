package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ni1 implements RequestDelegate {
    public final byte a;
    public final ui1 b;

    public ni1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new l31(ui1Var, tLObject, (byte) 26));
                return;
            case 1:
                gl.d3(new l31(ui1Var, tL_error, (byte) 25));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new li1(ui1Var, (byte) 3));
                    return;
                }
                return;
            default:
                gl.d3(new fv0(ui1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
