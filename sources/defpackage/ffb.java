package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ffb implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public ffb(xfb xfbVar, boolean z, fde fdeVar, boolean z2) {
        this.d = xfbVar;
        this.b = z;
        this.e = fdeVar;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                nm.h3(new a67((xfb) obj2, this.b, (fde) obj, tLObject, this.c));
                return;
            default:
                nm.h3(new ai7((TwoStepVerificationActivity) obj2, tL_error, tLObject, this.b, this.c, (Runnable) obj, (byte) 3));
                return;
        }
    }

    public ffb(TwoStepVerificationActivity twoStepVerificationActivity, boolean z, boolean z2, Runnable runnable) {
        this.d = twoStepVerificationActivity;
        this.b = z;
        this.c = z2;
        this.e = runnable;
    }
}
