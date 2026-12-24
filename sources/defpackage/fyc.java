package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class fyc implements n4 {
    public final hyc a;

    public fyc(hyc hycVar) {
        this.a = hycVar;
    }

    public final void a() {
        hyc hycVar = this.a;
        if (hycVar.p0 == 17) {
            Intent intent = new Intent(hycVar.b, VoIPService.class);
            intent.putExtra("user_id", hycVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", hycVar.U0);
            intent.putExtra("can_video_call", hycVar.U0);
            intent.putExtra("account", hycVar.a);
            try {
                hycVar.b.startService(intent);
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        } else if (hycVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            hycVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            hycVar.i(new hsc(this, (byte) 14));
        }
    }

    public final void b() {
        hyc hycVar = this.a;
        if (hycVar.p0 == 17) {
            hycVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            hycVar.u0.b();
        }
    }
}
