package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mm6 implements RequestDelegate {
    public final byte a;
    public final vm6 b;
    public final String c;

    public mm6(vm6 vm6Var, String str, byte b) {
        this.a = b;
        this.b = vm6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new om6(vm6Var, tL_error, str, tLObject));
                return;
            default:
                nm.h3(new om6(vm6Var, tL_error, tLObject, str));
                return;
        }
    }
}
