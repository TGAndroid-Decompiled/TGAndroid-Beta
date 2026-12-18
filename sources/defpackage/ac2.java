package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ac2 implements RequestDelegate {
    public final byte a;
    public final ic2 b;

    public ac2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new hq1(ic2Var, tL_error, tLObject, (byte) 13));
                return;
            case 1:
                cm.f3(new cc2(ic2Var, (byte) 1));
                return;
            default:
                ic2Var.getClass();
                cm.f3(new cc2(ic2Var, (byte) 4));
                return;
        }
    }
}
