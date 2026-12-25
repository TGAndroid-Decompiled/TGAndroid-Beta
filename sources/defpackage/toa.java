package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class toa implements RequestDelegate {
    public final String a;
    public final voa b;

    public toa(voa voaVar, String str) {
        this.b = voaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new yka(this, this.a, (byte) 3));
    }
}
