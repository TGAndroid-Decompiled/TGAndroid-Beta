package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nk6 implements RequestDelegate {
    public final byte a;
    public final wk6 b;
    public final Bundle c;

    public nk6(wk6 wk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = wk6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                wk6 wk6Var = this.b;
                if (tLObject != null) {
                    pl.e3(new qw5(wk6Var, this.c, tLObject, (byte) 27));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    pl.e3(new y96(wk6Var, tL_error, (byte) 19));
                    return;
                } else {
                    return;
                }
            default:
                pl.e3(new aa5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
