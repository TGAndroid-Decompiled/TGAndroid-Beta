package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class ksc implements n4 {
    public final msc a;

    public ksc(msc mscVar) {
        this.a = mscVar;
    }

    public final void a() {
        msc mscVar = this.a;
        if (mscVar.p0 == 17) {
            Intent intent = new Intent(mscVar.b, VoIPService.class);
            intent.putExtra("user_id", mscVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", mscVar.U0);
            intent.putExtra("can_video_call", mscVar.U0);
            intent.putExtra("account", mscVar.a);
            try {
                mscVar.b.startService(intent);
            } catch (Throwable th) {
                if4.g(th, true);
            }
        } else if (mscVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            mscVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            mscVar.i(new unc(this, (byte) 7));
        }
    }

    public final void b() {
        msc mscVar = this.a;
        if (mscVar.p0 == 17) {
            mscVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            mscVar.u0.b();
        }
    }
}
