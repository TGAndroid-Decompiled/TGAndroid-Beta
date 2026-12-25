package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class al1 implements RequestDelegate {
    public final byte a;
    public final jl1 b;

    public al1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jl1 jl1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new f31(jl1Var, tLObject, (byte) 29));
                return;
            case 1:
                cn.g3(new f31(jl1Var, tL_error, (byte) 28));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new zk1(jl1Var, (byte) 5));
                    return;
                }
                return;
            default:
                cn.g3(new jy0(jl1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
