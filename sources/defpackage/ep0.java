package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ep0 implements RequestDelegate {
    public final byte a;
    public final ubf b;
    public final ubf c;

    public ep0(ubf ubfVar, ubf ubfVar2, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = ubfVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new qz6(tL_error, this.b, this.c));
                return;
            default:
                nm.h3(new jg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
