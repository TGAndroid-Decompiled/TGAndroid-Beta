package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class la5 implements hq7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public la5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ed2 ed2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            lq7.e().n(this, lq7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ed2Var = sharedInstance.groupCall) != null && (groupCall = ed2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                lb5.T0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
