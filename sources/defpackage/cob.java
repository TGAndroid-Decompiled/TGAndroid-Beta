package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stories_getAllStories;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cob implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public cob(uob uobVar, boolean z, TLMethod_stories_getAllStories tLMethod_stories_getAllStories, boolean z2) {
        this.d = uobVar;
        this.b = z;
        this.e = tLMethod_stories_getAllStories;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                cn.g3(new hb7((uob) obj2, this.b, (TLMethod_stories_getAllStories) obj, tLObject, this.c));
                return;
            default:
                cn.g3(new sn7((TwoStepVerificationActivity) obj2, tL_error, tLObject, this.b, this.c, (Runnable) obj, (byte) 3));
                return;
        }
    }

    public cob(TwoStepVerificationActivity twoStepVerificationActivity, boolean z, boolean z2, Runnable runnable) {
        this.d = twoStepVerificationActivity;
        this.b = z;
        this.c = z2;
        this.e = runnable;
    }
}
