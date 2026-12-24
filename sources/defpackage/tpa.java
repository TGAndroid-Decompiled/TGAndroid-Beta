package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tpa implements RequestDelegate {
    public final String a;
    public final vpa b;

    public tpa(vpa vpaVar, String str) {
        this.b = vpaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new aha(this, this.a, (byte) 7));
    }
}
