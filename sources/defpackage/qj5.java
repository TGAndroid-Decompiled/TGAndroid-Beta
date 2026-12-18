package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qj5 implements r18 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public qj5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bg2 bg2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            v18.e().n(this, v18.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (bg2Var = sharedInstance.groupCall) != null && (groupCall = bg2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                rk5.N0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
