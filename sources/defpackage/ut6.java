package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ut6 implements RequestDelegate {
    public final byte a;
    public final cu6 b;
    public final Bundle c;

    public ut6(cu6 cu6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = cu6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cu6 cu6Var = this.b;
                if (tLObject != null) {
                    an.h3(new rt6(cu6Var, this.c, tLObject, (byte) 3));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    an.h3(new dt6(cu6Var, tL_error, (byte) 3));
                    return;
                } else {
                    return;
                }
            default:
                an.h3(new oi5(this.b, tL_error, this.c, tLObject, (byte) 17));
                return;
        }
    }
}
