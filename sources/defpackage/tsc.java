package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class tsc implements n4 {
    public final vsc a;

    public tsc(vsc vscVar) {
        this.a = vscVar;
    }

    public final void a() {
        vsc vscVar = this.a;
        if (vscVar.p0 == 17) {
            Intent intent = new Intent(vscVar.b, VoIPService.class);
            intent.putExtra("user_id", vscVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", vscVar.U0);
            intent.putExtra("can_video_call", vscVar.U0);
            intent.putExtra("account", vscVar.a);
            try {
                vscVar.b.startService(intent);
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        } else if (vscVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            vscVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            vscVar.i(new jnc(this, (byte) 11));
        }
    }

    public final void b() {
        vsc vscVar = this.a;
        if (vscVar.p0 == 17) {
            vscVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            vscVar.u0.b();
        }
    }
}
