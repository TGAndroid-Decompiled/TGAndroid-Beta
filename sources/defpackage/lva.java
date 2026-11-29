package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lva implements RequestDelegate {
    public final byte a;
    public final sxa b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public lva(sxa sxaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hm.c3(new rva(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                hm.c3(new rva(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
