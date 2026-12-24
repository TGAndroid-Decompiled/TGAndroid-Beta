package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eia implements RequestDelegate {
    public final String a;
    public final gia b;

    public eia(gia giaVar, String str) {
        this.b = giaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new ay9(this, this.a, (byte) 25));
    }
}
