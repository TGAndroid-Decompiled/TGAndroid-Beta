package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class pf5 implements uv7 {
    public final long a;
    public final LaunchActivity b;
    public final j5 c;

    public pf5(long j, LaunchActivity launchActivity, j5 j5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = j5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ne2 ne2Var;
        a1c a1cVar;
        if (VoIPService.getSharedInstance() != null) {
            yv7.e().n(this, yv7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ne2Var = sharedInstance.groupCall) != null && (a1cVar = ne2Var.b) != null && a1cVar.id == this.a && !this.b.isFinishing()) {
                mg5.O0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
