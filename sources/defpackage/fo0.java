package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fo0 implements RequestDelegate {
    public final byte a;
    public final fkc b;
    public final fkc c;

    public fo0(fkc fkcVar, fkc fkcVar2, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = fkcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new lw6(tL_error, this.b, this.c));
                return;
            default:
                pl.e3(new ed7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
