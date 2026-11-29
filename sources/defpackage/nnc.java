package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class nnc implements n4 {
    public final pnc a;

    public nnc(pnc pncVar) {
        this.a = pncVar;
    }

    public final void a() {
        pnc pncVar = this.a;
        if (pncVar.p0 == 17) {
            Intent intent = new Intent(pncVar.b, VoIPService.class);
            intent.putExtra("user_id", pncVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", pncVar.U0);
            intent.putExtra("can_video_call", pncVar.U0);
            intent.putExtra("account", pncVar.a);
            try {
                pncVar.b.startService(intent);
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        } else if (pncVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            pncVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            pncVar.i(new l0c(this, (byte) 29));
        }
    }

    public final void b() {
        pnc pncVar = this.a;
        if (pncVar.p0 == 17) {
            pncVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            pncVar.u0.b();
        }
    }
}
