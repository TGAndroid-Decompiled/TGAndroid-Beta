package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fq0 implements RequestDelegate {
    public final byte a;
    public final cxc b;
    public final cxc c;

    public fq0(cxc cxcVar, cxc cxcVar2, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = cxcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new z47(tL_error, this.b, this.c));
                return;
            default:
                cn.g3(new xl7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
