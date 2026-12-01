package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rj6 implements RequestDelegate {
    public final byte a;
    public final ak6 b;
    public final Bundle c;

    public rj6(ak6 ak6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ak6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ak6 ak6Var = this.b;
                if (tLObject != null) {
                    gl.d3(new uv5(ak6Var, this.c, tLObject, (byte) 27));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    gl.d3(new c96(ak6Var, tL_error, (byte) 19));
                    return;
                } else {
                    return;
                }
            default:
                gl.d3(new e95(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
