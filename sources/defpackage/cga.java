package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cga implements RequestDelegate {
    public final String a;
    public final ega b;

    public cga(ega egaVar, String str) {
        this.b = egaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ty9(this, this.a, (byte) 19));
    }
}
