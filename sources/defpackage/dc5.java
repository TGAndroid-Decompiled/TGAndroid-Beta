package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class dc5 implements as7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public dc5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            es7.e().n(this, es7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (le2Var = sharedInstance.groupCall) != null && (groupCall = le2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                ed5.N0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
