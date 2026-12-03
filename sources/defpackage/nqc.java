package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class nqc implements n4 {
    public final pqc a;

    public nqc(pqc pqcVar) {
        this.a = pqcVar;
    }

    public final void a() {
        pqc pqcVar = this.a;
        if (pqcVar.p0 == 17) {
            Intent intent = new Intent(pqcVar.b, VoIPService.class);
            intent.putExtra("user_id", pqcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", pqcVar.U0);
            intent.putExtra("can_video_call", pqcVar.U0);
            intent.putExtra("account", pqcVar.a);
            try {
                pqcVar.b.startService(intent);
            } catch (Throwable th) {
                ue4.g(th, true);
            }
        } else if (pqcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            pqcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            pqcVar.i(new hqc(this, (byte) 1));
        }
    }

    public final void b() {
        pqc pqcVar = this.a;
        if (pqcVar.p0 == 17) {
            pqcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            pqcVar.u0.b();
        }
    }
}
