package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class rf5 implements ax7 {
    public final long a;
    public final LaunchActivity b;
    public final j5 c;

    public rf5(long j, LaunchActivity launchActivity, j5 j5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = j5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oe2 oe2Var;
        r3c r3cVar;
        if (VoIPService.getSharedInstance() != null) {
            ex7.e().n(this, ex7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (oe2Var = sharedInstance.groupCall) != null && (r3cVar = oe2Var.b) != null && r3cVar.id == this.a && !this.b.isFinishing()) {
                og5.O0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
