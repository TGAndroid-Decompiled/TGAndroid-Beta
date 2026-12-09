package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class im6 implements RequestDelegate {
    public final byte a;
    public final rm6 b;
    public final Bundle c;

    public im6(rm6 rm6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = rm6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                rm6 rm6Var = this.b;
                if (tLObject != null) {
                    bm.f3(new ry5(rm6Var, this.c, tLObject, (byte) 27));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    bm.f3(new g76(rm6Var, tL_error, (byte) 24));
                    return;
                } else {
                    return;
                }
            default:
                bm.f3(new tb5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
