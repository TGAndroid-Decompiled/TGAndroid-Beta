package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class jb5 implements jr7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public jb5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            nr7.e().n(this, nr7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (yd2Var = sharedInstance.groupCall) != null && (groupCall = yd2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                jc5.N0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
