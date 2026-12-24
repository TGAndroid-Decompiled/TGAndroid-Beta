package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qg8 implements RequestDelegate {
    public final byte a;
    public final wh8 b;

    public qg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                wh8Var.getClass();
                cn.g3(new r98(wh8Var, tL_error, tLObject, (byte) 2));
                return;
            case 1:
                wh8Var.getClass();
                cn.g3(new d28(wh8Var, tL_error, (byte) 25));
                return;
            case 2:
                wh8Var.getClass();
                cn.g3(new mg8(wh8Var, (byte) 5));
                return;
            default:
                cn.g3(new d28(wh8Var, tLObject, (byte) 24));
                return;
        }
    }
}
