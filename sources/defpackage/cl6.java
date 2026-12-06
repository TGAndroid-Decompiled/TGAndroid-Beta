package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cl6 implements RequestDelegate {
    public final byte a;
    public final ll6 b;
    public final Bundle c;

    public cl6(ll6 ll6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ll6 ll6Var = this.b;
                if (tLObject != null) {
                    ul.e3(new dx5(ll6Var, this.c, tLObject, (byte) 28));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    ul.e3(new j86(ll6Var, tL_error, (byte) 21));
                    return;
                } else {
                    return;
                }
            default:
                ul.e3(new oa5(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
