package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class tpc implements n4 {
    public final vpc a;

    public tpc(vpc vpcVar) {
        this.a = vpcVar;
    }

    public final void a() {
        vpc vpcVar = this.a;
        if (vpcVar.p0 == 17) {
            Intent intent = new Intent(vpcVar.b, VoIPService.class);
            intent.putExtra("user_id", vpcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", vpcVar.U0);
            intent.putExtra("can_video_call", vpcVar.U0);
            intent.putExtra("account", vpcVar.a);
            try {
                vpcVar.b.startService(intent);
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        } else if (vpcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            vpcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            vpcVar.i(new lpc(this, (byte) 3));
        }
    }

    public final void b() {
        vpc vpcVar = this.a;
        if (vpcVar.p0 == 17) {
            vpcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            vpcVar.u0.b();
        }
    }
}
