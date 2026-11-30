package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class loc implements n4 {
    public final noc a;

    public loc(noc nocVar) {
        this.a = nocVar;
    }

    public final void a() {
        noc nocVar = this.a;
        if (nocVar.p0 == 17) {
            Intent intent = new Intent(nocVar.b, VoIPService.class);
            intent.putExtra("user_id", nocVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", nocVar.U0);
            intent.putExtra("can_video_call", nocVar.U0);
            intent.putExtra("account", nocVar.a);
            try {
                nocVar.b.startService(intent);
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        } else if (nocVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            nocVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            nocVar.i(new y1c(this, (byte) 29));
        }
    }

    public final void b() {
        noc nocVar = this.a;
        if (nocVar.p0 == 17) {
            nocVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            nocVar.u0.b();
        }
    }
}
