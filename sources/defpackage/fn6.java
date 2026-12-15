package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fn6 implements RequestDelegate {
    public final byte a;
    public final on6 b;
    public final Bundle c;

    public fn6(on6 on6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                on6 on6Var = this.b;
                if (tLObject != null) {
                    bm.f3(new rz5(on6Var, this.c, tLObject, (byte) 29));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    bm.f3(new z76(on6Var, tL_error, (byte) 24));
                    return;
                } else {
                    return;
                }
            default:
                bm.f3(new gb5(this.b, tL_error, this.c, tLObject, (byte) 19));
                return;
        }
    }
}
