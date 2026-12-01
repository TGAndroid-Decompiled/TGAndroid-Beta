package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class npc implements n4 {
    public final ppc a;

    public npc(ppc ppcVar) {
        this.a = ppcVar;
    }

    public final void a() {
        ppc ppcVar = this.a;
        if (ppcVar.p0 == 17) {
            Intent intent = new Intent(ppcVar.b, VoIPService.class);
            intent.putExtra("user_id", ppcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", ppcVar.U0);
            intent.putExtra("can_video_call", ppcVar.U0);
            intent.putExtra("account", ppcVar.a);
            try {
                ppcVar.b.startService(intent);
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        } else if (ppcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            ppcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            ppcVar.i(new gpc(this, (byte) 2));
        }
    }

    public final void b() {
        ppc ppcVar = this.a;
        if (ppcVar.p0 == 17) {
            ppcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            ppcVar.u0.b();
        }
    }
}
