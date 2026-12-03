package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lk6 implements RequestDelegate {
    public final byte a;
    public final uk6 b;
    public final Bundle c;

    public lk6(uk6 uk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = uk6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                uk6 uk6Var = this.b;
                if (tLObject != null) {
                    ol.d3(new ow5(uk6Var, this.c, tLObject, (byte) 27));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    ol.d3(new w96(uk6Var, tL_error, (byte) 19));
                    return;
                } else {
                    return;
                }
            default:
                ol.d3(new y95(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
