package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p56 implements RequestDelegate {
    public final byte a;
    public final r56 b;

    public p56(r56 r56Var, byte b) {
        this.a = b;
        this.b = r56Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r56 r56Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new h56(r56Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                cn.g3(new af5(r56Var, tL_error, (byte) 24));
                return;
        }
    }
}
