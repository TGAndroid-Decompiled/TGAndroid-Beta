package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class uuc implements n4 {
    public final wuc a;

    public uuc(wuc wucVar) {
        this.a = wucVar;
    }

    public final void a() {
        wuc wucVar = this.a;
        if (wucVar.p0 == 17) {
            Intent intent = new Intent(wucVar.b, VoIPService.class);
            intent.putExtra("user_id", wucVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", wucVar.U0);
            intent.putExtra("can_video_call", wucVar.U0);
            intent.putExtra("account", wucVar.a);
            try {
                wucVar.b.startService(intent);
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        } else if (wucVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            wucVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            wucVar.i(new roc(this, (byte) 14));
        }
    }

    public final void b() {
        wuc wucVar = this.a;
        if (wucVar.p0 == 17) {
            wucVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            wucVar.u0.b();
        }
    }
}
