package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class e2b implements RequestDelegate {
    public final byte a;
    public final p4b b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public e2b(p4b p4bVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new m2b(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                bm.f3(new m2b(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
