package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sj6 implements RequestDelegate {
    public final byte a;
    public final bk6 b;
    public final Bundle c;

    public sj6(bk6 bk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bk6 bk6Var = this.b;
                if (tLObject != null) {
                    gl.d3(new vv5(bk6Var, this.c, tLObject, (byte) 27));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    gl.d3(new d96(bk6Var, tL_error, (byte) 19));
                    return;
                } else {
                    return;
                }
            default:
                gl.d3(new f95(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
