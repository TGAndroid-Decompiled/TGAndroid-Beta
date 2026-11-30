package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f92 implements RequestDelegate {
    public final byte a;
    public final m92 b;

    public f92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qn1(m92Var, tL_error, tLObject));
                return;
            case 1:
                gl.d3(new h92(m92Var, (byte) 1));
                return;
            default:
                m92Var.getClass();
                gl.d3(new h92(m92Var, (byte) 4));
                return;
        }
    }
}
