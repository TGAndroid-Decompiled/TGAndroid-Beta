package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class coa implements RequestDelegate {
    public final String a;
    public final eoa b;

    public coa(eoa eoaVar, String str) {
        this.b = eoaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new gka(this, this.a, (byte) 3));
    }
}
