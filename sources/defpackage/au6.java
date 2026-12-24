package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class au6 implements RequestDelegate {
    public final byte a;
    public final iu6 b;
    public final Bundle c;

    public au6(iu6 iu6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                iu6 iu6Var = this.b;
                if (tLObject != null) {
                    cn.g3(new yt6(iu6Var, this.c, tLObject, (byte) 3));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    cn.g3(new kt6(iu6Var, tL_error, (byte) 3));
                    return;
                } else {
                    return;
                }
            default:
                cn.g3(new xi5(this.b, tL_error, this.c, tLObject, (byte) 17));
                return;
        }
    }
}
