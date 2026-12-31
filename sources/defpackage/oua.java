package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
public final class oua implements RequestDelegate {
    public final byte a;
    public final zxa b;
    public final TwoStepVerificationActivity c;
    public final boolean d;

    public oua(zxa zxaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new wua(this.b, jxbVar, this.c, tLObject, this.d));
                return;
            default:
                pm.h3(new wua(this.b, tLObject, this.c, this.d, jxbVar));
                return;
        }
    }
}
