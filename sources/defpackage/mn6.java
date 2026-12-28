package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mn6 implements RequestDelegate {
    public final byte a;
    public final un6 b;
    public final Bundle c;

    public mn6(un6 un6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = un6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                un6 un6Var = this.b;
                if (tLObject != null) {
                    nm.h3(new in6(un6Var, this.c, tLObject, (byte) 2));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    nm.h3(new vm6(un6Var, tL_error, (byte) 3));
                    return;
                } else {
                    return;
                }
            default:
                nm.h3(new ke5(this.b, tL_error, this.c, tLObject, (byte) 17));
                return;
        }
    }
}
