package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qf8 implements RequestDelegate {
    public final byte a;
    public final wg8 b;

    public qf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                wg8Var.getClass();
                cn.g3(new m98(wg8Var, tL_error, tLObject, (byte) 1));
                return;
            case 1:
                wg8Var.getClass();
                cn.g3(new t18(wg8Var, tL_error, (byte) 22));
                return;
            case 2:
                wg8Var.getClass();
                cn.g3(new mf8(wg8Var, (byte) 5));
                return;
            default:
                cn.g3(new t18(wg8Var, tLObject, (byte) 21));
                return;
        }
    }
}
