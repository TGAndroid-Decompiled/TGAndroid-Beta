package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ho6 implements RequestDelegate {
    public final byte a;
    public final po6 b;
    public final Bundle c;

    public ho6(po6 po6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = po6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                po6 po6Var = this.b;
                if (tLObject != null) {
                    nm.h3(new un6(po6Var, this.c, tLObject, (byte) 3));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    nm.h3(new dn6(po6Var, tL_error, (byte) 5));
                    return;
                } else {
                    return;
                }
            default:
                nm.h3(new me5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
