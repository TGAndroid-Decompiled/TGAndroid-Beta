package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class qpc implements n4 {
    public final spc a;

    public qpc(spc spcVar) {
        this.a = spcVar;
    }

    public final void a() {
        spc spcVar = this.a;
        if (spcVar.p0 == 17) {
            Intent intent = new Intent(spcVar.b, VoIPService.class);
            intent.putExtra("user_id", spcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", spcVar.U0);
            intent.putExtra("can_video_call", spcVar.U0);
            intent.putExtra("account", spcVar.a);
            try {
                spcVar.b.startService(intent);
            } catch (Throwable th) {
                ae4.g(th, true);
            }
        } else if (spcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            spcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            spcVar.i(new kpc(this, (byte) 1));
        }
    }

    public final void b() {
        spc spcVar = this.a;
        if (spcVar.p0 == 17) {
            spcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            spcVar.u0.b();
        }
    }
}
