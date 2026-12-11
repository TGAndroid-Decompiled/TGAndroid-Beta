package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hm6 implements RequestDelegate {
    public final byte a;
    public final qm6 b;
    public final Bundle c;

    public hm6(qm6 qm6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                qm6 qm6Var = this.b;
                if (tLObject != null) {
                    am.f3(new ty5(qm6Var, this.c, tLObject, (byte) 29));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    am.f3(new b76(qm6Var, tL_error, (byte) 25));
                    return;
                } else {
                    return;
                }
            default:
                am.f3(new tb5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
