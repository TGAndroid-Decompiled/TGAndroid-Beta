package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class p7d implements n4 {
    public final r7d a;

    public p7d(r7d r7dVar) {
        this.a = r7dVar;
    }

    public final void a() {
        r7d r7dVar = this.a;
        if (r7dVar.s0 == 17) {
            Intent intent = new Intent(r7dVar.b, VoIPService.class);
            intent.putExtra("user_id", r7dVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", r7dVar.X0);
            intent.putExtra("can_video_call", r7dVar.X0);
            intent.putExtra("account", r7dVar.a);
            try {
                r7dVar.b.startService(intent);
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        } else if (r7dVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            r7dVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            r7dVar.i(new bpc(this, (byte) 28));
        }
    }

    public final void b() {
        r7d r7dVar = this.a;
        if (r7dVar.s0 == 17) {
            r7dVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            r7dVar.x0.b();
        }
    }
}
