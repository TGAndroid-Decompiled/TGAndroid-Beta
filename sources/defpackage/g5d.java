package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class g5d implements n4 {
    public final i5d a;

    public g5d(i5d i5dVar) {
        this.a = i5dVar;
    }

    public final void a() {
        i5d i5dVar = this.a;
        if (i5dVar.s0 == 17) {
            Intent intent = new Intent(i5dVar.b, VoIPService.class);
            intent.putExtra("user_id", i5dVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", i5dVar.X0);
            intent.putExtra("can_video_call", i5dVar.X0);
            intent.putExtra("account", i5dVar.a);
            try {
                i5dVar.b.startService(intent);
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        } else if (i5dVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            i5dVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            i5dVar.i(new noc(this, (byte) 26));
        }
    }

    public final void b() {
        i5d i5dVar = this.a;
        if (i5dVar.s0 == 17) {
            i5dVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            i5dVar.x0.b();
        }
    }
}
