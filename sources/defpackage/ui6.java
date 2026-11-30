package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ui6 implements RequestDelegate {
    public final byte a;
    public final dj6 b;
    public final Bundle c;

    public ui6(dj6 dj6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                dj6 dj6Var = this.b;
                if (tLObject != null) {
                    hl.d3(new ou5(dj6Var, this.c, tLObject, (byte) 28));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    hl.d3(new f66(dj6Var, tL_error, (byte) 20));
                    return;
                } else {
                    return;
                }
            default:
                hl.d3(new h85(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
