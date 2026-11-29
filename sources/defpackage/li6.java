package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class li6 implements RequestDelegate {
    public final byte a;
    public final vi6 b;
    public final Bundle c;

    public li6(vi6 vi6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                vi6 vi6Var = this.b;
                if (tLObject != null) {
                    hm.c3(new gu5(vi6Var, this.c, tLObject, (byte) 28));
                    return;
                } else if (tL_error != null && tL_error.text != null) {
                    hm.c3(new x56(vi6Var, tL_error, (byte) 20));
                    return;
                } else {
                    return;
                }
            default:
                hm.c3(new y75(this.b, tL_error, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
