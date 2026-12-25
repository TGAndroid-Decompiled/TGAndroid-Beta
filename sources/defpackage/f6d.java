package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class f6d implements n4 {
    public final h6d a;

    public f6d(h6d h6dVar) {
        this.a = h6dVar;
    }

    public final void a() {
        h6d h6dVar = this.a;
        if (h6dVar.s0 == 17) {
            Intent intent = new Intent(h6dVar.b, VoIPService.class);
            intent.putExtra("user_id", h6dVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", h6dVar.X0);
            intent.putExtra("can_video_call", h6dVar.X0);
            intent.putExtra("account", h6dVar.a);
            try {
                h6dVar.b.startService(intent);
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        } else if (h6dVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            h6dVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            h6dVar.i(new z5d(this, (byte) 1));
        }
    }

    public final void b() {
        h6d h6dVar = this.a;
        if (h6dVar.s0 == 17) {
            h6dVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            h6dVar.x0.b();
        }
    }
}
