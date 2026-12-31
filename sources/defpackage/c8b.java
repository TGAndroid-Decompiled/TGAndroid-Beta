package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
public final class c8b implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public c8b(t8b t8bVar, boolean z, gme gmeVar, boolean z2) {
        this.d = t8bVar;
        this.b = z;
        this.e = gmeVar;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                pm.h3(new d27((t8b) obj2, this.b, (gme) obj, tLObject, this.c));
                return;
            default:
                pm.h3(new ge7((TwoStepVerificationActivity) obj2, jxbVar, tLObject, this.b, this.c, (Runnable) obj, (byte) 3));
                return;
        }
    }

    public c8b(TwoStepVerificationActivity twoStepVerificationActivity, boolean z, boolean z2, Runnable runnable) {
        this.d = twoStepVerificationActivity;
        this.b = z;
        this.c = z2;
        this.e = runnable;
    }
}
