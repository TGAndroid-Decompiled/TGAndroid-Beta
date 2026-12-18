package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ns6 implements RequestDelegate {
    public final byte a;
    public final ys6 b;
    public final Bundle c;

    public ns6(ys6 ys6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ys6 ys6Var = this.b;
                if (tLObject != null) {
                    cm.f3(new qs6(ys6Var, this.c, tLObject, (byte) 0));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    cm.f3(new ps6(ys6Var, tL_error, (byte) 1));
                    return;
                } else {
                    return;
                }
            default:
                cm.f3(new yf5(this.b, tL_error, this.c, tLObject, (byte) 19));
                return;
        }
    }
}
