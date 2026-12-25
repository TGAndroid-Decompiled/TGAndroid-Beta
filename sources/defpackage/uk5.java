package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uk5 implements r28 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public uk5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dh2 dh2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            v28.e().n(this, v28.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (dh2Var = sharedInstance.groupCall) != null && (groupCall = dh2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                ul5.O0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
