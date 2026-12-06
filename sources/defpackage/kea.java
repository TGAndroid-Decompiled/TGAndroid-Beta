package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kea implements RequestDelegate {
    public final String a;
    public final mea b;

    public kea(mea meaVar, String str) {
        this.b = meaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b4a(this, this.a, (byte) 11));
    }
}
