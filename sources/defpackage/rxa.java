package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rxa implements RequestDelegate {
    public final byte a;
    public final xza b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public rxa(xza xzaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new xxa(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                gl.d3(new xxa(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
