package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class h95 implements ap7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public h95(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd2 dd2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            ep7.e().n(this, ep7.v2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (dd2Var = sharedInstance.groupCall) != null && (groupCall = dd2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                ha5.T0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
