package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tt5 implements RequestDelegate {
    public final byte a;
    public final vt5 b;

    public tt5(vt5 vt5Var, byte b) {
        this.a = b;
        this.b = vt5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new lt5(vt5Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new sh5(vt5Var, tL_error, (byte) 11));
                return;
        }
    }
}
