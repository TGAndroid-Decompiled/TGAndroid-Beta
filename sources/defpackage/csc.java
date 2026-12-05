package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class csc implements n4 {
    public final esc a;

    public csc(esc escVar) {
        this.a = escVar;
    }

    public final void a() {
        esc escVar = this.a;
        if (escVar.p0 == 17) {
            Intent intent = new Intent(escVar.b, VoIPService.class);
            intent.putExtra("user_id", escVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", escVar.U0);
            intent.putExtra("can_video_call", escVar.U0);
            intent.putExtra("account", escVar.a);
            try {
                escVar.b.startService(intent);
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        } else if (escVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            escVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            escVar.i(new nnc(this, (byte) 7));
        }
    }

    public final void b() {
        esc escVar = this.a;
        if (escVar.p0 == 17) {
            escVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            escVar.u0.b();
        }
    }
}
