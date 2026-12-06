package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ko0 implements RequestDelegate {
    public final byte a;
    public final mkc b;
    public final mkc c;

    public ko0(mkc mkcVar, mkc mkcVar2, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = mkcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ul.e3(new rw6(tL_error, this.b, this.c));
                return;
            default:
                ul.e3(new ie7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
