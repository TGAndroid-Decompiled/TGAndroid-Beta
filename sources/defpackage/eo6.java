package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eo6 implements RequestDelegate {
    public final byte a;
    public final to6 b;

    public eo6(to6 to6Var, byte b) {
        this.a = b;
        this.b = to6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        to6 to6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new j86(to6Var, tL_error, (byte) 28));
                return;
            default:
                ul.e3(new do6(to6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
