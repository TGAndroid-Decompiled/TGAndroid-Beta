package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class cnc implements n4 {
    public final enc a;

    public cnc(enc encVar) {
        this.a = encVar;
    }

    public final void a() {
        enc encVar = this.a;
        if (encVar.p0 == 17) {
            Intent intent = new Intent(encVar.b, VoIPService.class);
            intent.putExtra("user_id", encVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", encVar.U0);
            intent.putExtra("can_video_call", encVar.U0);
            intent.putExtra("account", encVar.a);
            try {
                encVar.b.startService(intent);
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        } else if (encVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            encVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            encVar.i(new l1c(this, (byte) 27));
        }
    }

    public final void b() {
        enc encVar = this.a;
        if (encVar.p0 == 17) {
            encVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            encVar.u0.b();
        }
    }
}
