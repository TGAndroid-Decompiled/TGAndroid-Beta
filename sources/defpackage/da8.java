package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class da8 implements RequestDelegate {
    public final byte a;
    public final jb8 b;

    public da8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                jb8Var.getClass();
                bm.g3(new w38(jb8Var, tL_error, tLObject, (byte) 1));
                return;
            case 1:
                jb8Var.getClass();
                bm.g3(new b08(jb8Var, tL_error, (byte) 15));
                return;
            case 2:
                jb8Var.getClass();
                bm.g3(new z98(jb8Var, (byte) 5));
                return;
            default:
                bm.g3(new b08(jb8Var, tLObject, (byte) 14));
                return;
        }
    }
}
