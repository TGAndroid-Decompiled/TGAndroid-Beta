package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e48 implements RequestDelegate {
    public final byte a;
    public final j58 b;

    public e48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                j58Var.getClass();
                gl.d3(new zg7(j58Var, tL_error, tLObject, (byte) 21));
                return;
            case 1:
                j58Var.getClass();
                gl.d3(new cp7(j58Var, tL_error, (byte) 26));
                return;
            case 2:
                j58Var.getClass();
                gl.d3(new a48(j58Var, (byte) 5));
                return;
            default:
                gl.d3(new cp7(j58Var, tLObject, (byte) 25));
                return;
        }
    }
}
