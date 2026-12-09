package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class ctc implements n4 {
    public final etc a;

    public ctc(etc etcVar) {
        this.a = etcVar;
    }

    public final void a() {
        etc etcVar = this.a;
        if (etcVar.p0 == 17) {
            Intent intent = new Intent(etcVar.b, VoIPService.class);
            intent.putExtra("user_id", etcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", etcVar.U0);
            intent.putExtra("can_video_call", etcVar.U0);
            intent.putExtra("account", etcVar.a);
            try {
                etcVar.b.startService(intent);
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        } else if (etcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            etcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            etcVar.i(new inc(this, (byte) 13));
        }
    }

    public final void b() {
        etc etcVar = this.a;
        if (etcVar.p0 == 17) {
            etcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            etcVar.u0.b();
        }
    }
}
