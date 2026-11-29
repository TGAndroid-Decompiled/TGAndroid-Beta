package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e28 implements RequestDelegate {
    public final byte a;
    public final j38 b;

    public e28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.getClass();
                hm.c3(new kf7(j38Var, tL_error, tLObject, (byte) 17));
                return;
            case 1:
                j38Var.getClass();
                hm.c3(new vn7(j38Var, tL_error, (byte) 23));
                return;
            case 2:
                j38Var.getClass();
                hm.c3(new a28(j38Var, (byte) 5));
                return;
            default:
                hm.c3(new vn7(j38Var, tLObject, (byte) 22));
                return;
        }
    }
}
