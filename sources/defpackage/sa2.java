package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sa2 implements RequestDelegate {
    public final byte a;
    public final za2 b;

    public sa2(za2 za2Var, byte b) {
        this.a = b;
        this.b = za2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new to1(za2Var, tL_error, tLObject, (byte) 16));
                return;
            case 1:
                ul.e3(new ua2(za2Var, (byte) 1));
                return;
            default:
                za2Var.getClass();
                ul.e3(new ua2(za2Var, (byte) 4));
                return;
        }
    }
}
