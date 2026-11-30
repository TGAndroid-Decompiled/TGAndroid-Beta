package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mwa implements RequestDelegate {
    public final byte a;
    public final sya b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public mwa(sya syaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hl.d3(new swa(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                hl.d3(new swa(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
