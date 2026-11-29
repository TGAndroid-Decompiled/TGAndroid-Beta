package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ca5 implements kp7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public ca5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        be2 be2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            op7.e().n(this, op7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (be2Var = sharedInstance.groupCall) != null && (groupCall = be2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                db5.T0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
