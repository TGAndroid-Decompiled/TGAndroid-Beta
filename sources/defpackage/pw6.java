package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pw6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final ug0 d;

    public pw6(ug0 ug0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ug0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ug0 ug0Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new n71((yw6) ug0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                ul.e3(new n71((qh7) ug0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
