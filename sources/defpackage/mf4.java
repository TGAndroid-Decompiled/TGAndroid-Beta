package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mf4 implements RequestDelegate {
    public final byte a;
    public final kg4 b;

    public mf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ey3(kg4Var, tLObject, (byte) 28));
                return;
            default:
                kg4Var.getClass();
                gl.d3(new of4(kg4Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
