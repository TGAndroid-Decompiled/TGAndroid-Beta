package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class po0 implements RequestDelegate {
    public final byte a;
    public final glc b;
    public final glc c;

    public po0(glc glcVar, glc glcVar2, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = glcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new wx6(tL_error, this.b, this.c));
                return;
            default:
                bm.f3(new nf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
