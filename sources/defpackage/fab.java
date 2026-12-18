package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fab implements RequestDelegate {
    public final byte a;
    public final pcb b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public fab(pcb pcbVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new iab(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                cm.f3(new iab(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
