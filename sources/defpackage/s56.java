package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s56 implements RequestDelegate {
    public final byte a;
    public final u56 b;

    public s56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new k56(u56Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                cn.g3(new ef5(u56Var, tL_error, (byte) 24));
                return;
        }
    }
}
