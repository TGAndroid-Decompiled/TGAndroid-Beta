package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nxa implements RequestDelegate {
    public final byte a;
    public final tza b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public nxa(tza tzaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new txa(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                gl.d3(new txa(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
