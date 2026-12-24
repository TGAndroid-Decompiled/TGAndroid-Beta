package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class if5 implements tw7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public if5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            xw7.e().n(this, xw7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ze2Var = sharedInstance.groupCall) != null && (groupCall = ze2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                jg5.O0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
