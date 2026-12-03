package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jya implements RequestDelegate {
    public final byte a;
    public final p0b b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public jya(p0b p0bVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new pya(this.b, tLObject, this.c, this.d, tL_error));
                return;
            default:
                ol.d3(new pya(this.b, tL_error, this.c, tLObject, this.d));
                return;
        }
    }
}
