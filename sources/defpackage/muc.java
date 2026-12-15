package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class muc implements n4 {
    public final ouc a;

    public muc(ouc oucVar) {
        this.a = oucVar;
    }

    public final void a() {
        ouc oucVar = this.a;
        if (oucVar.p0 == 17) {
            Intent intent = new Intent(oucVar.b, VoIPService.class);
            intent.putExtra("user_id", oucVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", oucVar.U0);
            intent.putExtra("can_video_call", oucVar.U0);
            intent.putExtra("account", oucVar.a);
            try {
                oucVar.b.startService(intent);
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        } else if (oucVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            oucVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            oucVar.i(new koc(this, (byte) 14));
        }
    }

    public final void b() {
        ouc oucVar = this.a;
        if (oucVar.p0 == 17) {
            oucVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            oucVar.u0.b();
        }
    }
}
