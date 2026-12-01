package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class og4 implements RequestDelegate {
    public final byte a;
    public final mh4 b;

    public og4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new i14(mh4Var, tLObject, (byte) 27));
                return;
            default:
                mh4Var.getClass();
                gl.d3(new kw2(mh4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
