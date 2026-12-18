package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ek1 implements RequestDelegate {
    public final byte a;
    public final mk1 b;

    public ek1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mk1 mk1Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new m21(mk1Var, tLObject, (byte) 28));
                return;
            case 1:
                cm.f3(new m21(mk1Var, tL_error, (byte) 27));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm.f3(new dk1(mk1Var, (byte) 5));
                    return;
                }
                return;
            default:
                cm.f3(new lx0(mk1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
