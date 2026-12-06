package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class sc5 implements ut7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public sc5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qe2 qe2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            yt7.e().n(this, yt7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (qe2Var = sharedInstance.groupCall) != null && (groupCall = qe2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                td5.N0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
