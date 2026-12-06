package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m68 implements RequestDelegate {
    public final byte a;
    public final r78 b;

    public m68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                r78Var.getClass();
                ul.e3(new ci7(r78Var, tL_error, tLObject, (byte) 23));
                return;
            case 1:
                r78Var.getClass();
                ul.e3(new b58(r78Var, tL_error, (byte) 6));
                return;
            case 2:
                r78Var.getClass();
                ul.e3(new i68(r78Var, (byte) 5));
                return;
            default:
                ul.e3(new b58(r78Var, tLObject, (byte) 5));
                return;
        }
    }
}
